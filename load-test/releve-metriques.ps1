# Relit dans Prometheus les metriques de chaque palier note dans fenetres.csv (voir run-series-engines.ps1).
$ErrorActionPreference = "Stop"
$results = Join-Path $PSScriptRoot "..\backend\results\charge\k6\moteurs"

function Get-Value([string] $query, [long] $endMs) {
    $uri = "http://127.0.0.1:9090/api/v1/query?time=$([math]::Floor($endMs / 1000))&query=$([uri]::EscapeDataString($query))"
    $result = (Invoke-RestMethod $uri).data.result
    if ($result.Count -eq 0) { return $null }
    [double]::Parse($result[0].value[1], [Globalization.CultureInfo]::InvariantCulture)
}

$rows = Get-Content (Join-Path $results "fenetres.csv") | ForEach-Object {
    $engine, $users, $start, $end = $_ -split ','
    $seconds = [int][math]::Floor(([long]$end - [long]$start) / 1000)
    $range = "[${seconds}s:2s]"
    # Le moteur de la carte le plus occupe a chaque instant (calcul ou 3D selon le programme)
    $gpu = "clamp_max(100 * max(sum by (engtype) (rate(windows_gpu_engine_time_seconds_total[10s]))), 100)"
    [pscustomobject]@{
        moteur          = $engine
        utilisateurs    = [int]$users
        gpu_median_pct  = [math]::Round((Get-Value "quantile_over_time(0.5, ($gpu)$range)" $end))
        vram_max_go     = [math]::Round((Get-Value "max_over_time(sum(windows_gpu_adapter_memory_dedicated_bytes)$range)" $end) / 1e9, 1)
        temp_max_c      = [math]::Round((Get-Value "max_over_time(max(windows_gpu_temperature_celsius)$range)" $end))
        cpu_moyen_pct   = [math]::Round((Get-Value "100 * (1 - avg(rate(windows_cpu_time_seconds_total{mode=`"idle`"}[${seconds}s])))" $end))
        ram_max_go      = [math]::Round((Get-Value "max_over_time((sum(windows_memory_physical_total_bytes) - sum(windows_memory_available_bytes))$range)" $end) / 1e9, 1)
        sortie_tok_s    = [math]::Round((Get-Value "sum(increase(llm_tokens_total{kind=`"output`"}[${seconds}s])) / $seconds" $end))
        entree_tok_s    = [math]::Round((Get-Value "sum(increase(llm_tokens_total{kind=`"prompt`"}[${seconds}s])) / $seconds" $end))
        cache_kv_max_pct = if ($engine -eq "vllm") { [math]::Round(100 * (Get-Value "max_over_time(vllm:kv_cache_usage_perc[${seconds}s])" $end)) } else { $null }
    }
}
$rows | Export-Csv -NoTypeInformation -Encoding UTF8 (Join-Path $results "metriques.csv")
$rows | Format-Table -AutoSize | Out-String -Width 200
