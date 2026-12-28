# Une serie : les deux recherches aux paliers 1, 2, 4 et 5 utilisateurs.
# -Parallel nomme les fichiers : il doit correspondre au OLLAMA_NUM_PARALLEL avec lequel Ollama tourne.
# Lancer depuis une invite PowerShell (avec -File, la liste "1,2" serait lue comme le nombre 12) :
#   powershell -ExecutionPolicy Bypass -Command "& .\load-test\run-series.ps1 -Parallel 1"
param(
    [Parameter(Mandatory)] [int] $Parallel,
    [string[]] $Profiles = @("baseline", "multiquery-rrf"),
    [int[]] $Users = @(1, 2, 4, 5),
    [string] $K6 = "$HOME\Downloads\k6-2.4.0\k6-v2.4.0-windows-amd64\k6.exe",
    [string] $Model = "qwen3:4b-instruct"
)
$ErrorActionPreference = "Stop"
$results = Join-Path $PSScriptRoot "..\backend\results\charge\k6"
New-Item -ItemType Directory -Force $results | Out-Null

foreach ($search in $Profiles) {
    foreach ($count in $Users) {
        # Meme etat de depart a chaque palier : modele decharge, donc cache du prompt vide
        ollama stop $Model
        Start-Sleep -Seconds 5
        $out = Join-Path $results "$search-parallel$Parallel-users$count.json"
        $start = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
        & $K6 run --quiet --no-usage-report -e "VUS=$count" -e "PROFILE=$search" -e "OUT=$out" (Join-Path $PSScriptRoot "drafts.js")
        if ($LASTEXITCODE -ne 0) { throw "k6 a echoue ($LASTEXITCODE)" }
        $end = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
        "Grafana : http://127.0.0.1:3000/d/rag-inference?from=$start&to=$end"
        ollama ps
    }
}
