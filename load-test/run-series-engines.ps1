# Ollama contre vLLM : recherche baseline aux paliers 1, 2, 5, 10 et 20 utilisateurs, 100 questions par palier.
# Prerequis : Ollama lance avec OLLAMA_NUM_PARALLEL=4, et le backend lance pour le moteur mesure
#   ollama : --ollama.chat-model=qwen3:4b-instruct
#   vllm   : --llm.engine=vllm  (le script demarre et arrete lui-meme vLLM : le port 8000 doit etre libre)
# Lancer depuis la racine du projet :
#   powershell -ExecutionPolicy Bypass -Command "& .\load-test\run-series-engines.ps1 -Engine vllm"
param(
    [Parameter(Mandatory)] [ValidateSet("ollama", "vllm")] [string] $Engine,
    [int[]] $Users = @(1, 2, 5, 10, 20),
    [string] $K6 = "$HOME\Downloads\k6-2.4.0\k6-v2.4.0-windows-amd64\k6.exe",
    [string] $Distro = "Ubuntu-24.04"
)
$ErrorActionPreference = "Stop"
$ollamaModel = "qwen3:4b-instruct"
$model = if ($Engine -eq "ollama") { $ollamaModel } else { "qwen3-4b-instruct" }
$results = Join-Path $PSScriptRoot "..\backend\results\charge\k6\moteurs"
New-Item -ItemType Directory -Force $results | Out-Null

function Test-Port([int] $port) {
    [bool](Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue)
}

function Start-Vllm {
    $script = (Join-Path $PSScriptRoot "serve-vllm.sh") -replace '\\', '/'
    $wslScript = wsl -d $Distro --exec wslpath -a $script
    $server = Start-Process wsl -ArgumentList "-d", $Distro, "--exec", "bash", "`"$wslScript`"" -WindowStyle Hidden -PassThru
    for ($i = 0; $i -lt 100; $i++) {
        Start-Sleep -Seconds 3
        if ($server.HasExited) { throw "vLLM s'est arrete au demarrage (voir ~/vllm-series.log)" }
        if ((curl.exe -s -o NUL -w "%{http_code}" --max-time 2 http://127.0.0.1:8000/health) -eq "200") { return }
    }
    throw "vLLM n'est pas pret apres 5 minutes"
}

function Stop-Vllm {
    wsl -d $Distro --exec pkill -TERM -f "bin/vllm serve"
    for ($i = 0; $i -lt 40; $i++) {
        Start-Sleep -Seconds 3
        wsl -d $Distro --exec pgrep -f "bin/vllm serve|VLLM::" | Out-Null
        if ($LASTEXITCODE -ne 0 -and -not (Test-Port 8000)) { return }
    }
    throw "vLLM ne s'arrete pas"
}

if (-not (Test-Port 8080)) { throw "Backend absent sur le port 8080" }
if ($Engine -eq "vllm") {
    if (Test-Port 8000) { throw "Le port 8000 est deja pris : arreter ce serveur d'abord" }
    # Le LLM d'Ollama ne doit pas occuper la carte pendant les series vLLM
    ollama stop $ollamaModel
}

foreach ($count in $Users) {
    # Meme etat de depart a chaque palier : modele decharge ou serveur redemarre, donc cache vide
    if ($Engine -eq "ollama") {
        ollama stop $ollamaModel
        Start-Sleep -Seconds 5
    } else {
        # vLLM mesure la memoire libre au demarrage : le modele d'embedding doit etre decharge a ce moment-la.
        # Il se recharge au brouillon de controle, dans la part laissee libre
        ollama stop embeddinggemma:300m
        Start-Sleep -Seconds 5
        Start-Vllm
    }
    try {
        # Le backend est-il bien branche sur le moteur annonce ?
        $body = '{"question":"Bonjour, quels sont vos horaires ?"}'
        Invoke-RestMethod -Method Post -Uri http://127.0.0.1:8080/api/drafts -ContentType "application/json" -Body $body -TimeoutSec 300 | Out-Null
        $metrics = curl.exe -s http://127.0.0.1:8080/api/actuator/prometheus
        if (-not ($metrics | Select-String -SimpleMatch "model=`"$model`"")) { throw "Le backend n'utilise pas $Engine ($model)" }

        $out = Join-Path $results "$Engine-users$count.json"
        $start = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
        & $K6 run --quiet --no-usage-report -e "VUS=$count" -e "PROFILE=baseline" -e "OUT=$out" (Join-Path $PSScriptRoot "drafts.js")
        if ($LASTEXITCODE -ne 0) { throw "k6 a echoue ($LASTEXITCODE)" }
        $end = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
        "Grafana : http://127.0.0.1:3000/d/rag-inference?from=$start&to=$end"
        # Fenetre du palier, pour relire ensuite les metriques dans Prometheus
        "$Engine,$count,$start,$end" | Add-Content (Join-Path $results "fenetres.csv")

        if ($Engine -eq "ollama") {
            ollama ps
        } else {
            # Le serveur est neuf a chaque palier : le compteur est celui du palier
            curl.exe -s http://127.0.0.1:8000/metrics | Select-String '^vllm:num_preemptions_total' | ForEach-Object { "preemptions : " + ($_.Line -split ' ')[-1] }
        }
    } finally {
        if ($Engine -eq "vllm") { Stop-Vllm }
    }
}
