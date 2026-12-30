#!/usr/bin/env bash
# Serveur vLLM des séries de charge : poids 16 bits, écoute locale seulement.
exec 2>&1
export HSA_OVERRIDE_GFX_VERSION=11.0.1 # carte annoncée gfx1102 sous WSL (rocm-systems 14877)
source "$HOME/vllm-venv/bin/activate"

vllm serve "$HOME/models/qwen3-4b-instruct-2507/hf" \
    --served-model-name qwen3-4b-instruct \
    --gpu-memory-utilization 0.85 \
    --max-model-len 8192 \
    --max-num-seqs 32 \
    --disable-extensible-kv-cache \
    --host 127.0.0.1 --port 8000 | tee "$HOME/vllm-series.log"
