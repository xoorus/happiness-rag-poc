# Référence avant charge, 2026-12-27, `qwen3:4b-instruct`

PC Windows, AMD RX 7700 XT (12 Go), Ollama 0.40.26, `temperature=0`, `seed=42`, contexte 8192,
recherche `baseline`, 5 passages. Une demande à la fois, les 50 questions de réglage, deux passes.
Backend lancé par `gradlew bootRun`. Chrome, IntelliJ et Docker ouverts, Grafana arrêté.

| | Passe 1 | Passe 2 |
|---|---|---|
| Débit (brouillons/min) | 49,1 | 51,7 |
| Temps vu par le client, moyenne | 1 223 ms | 1 161 ms |
| p50 | 1 170 ms | 1 128 ms |
| p95 | 1 797 ms | 1 750 ms |
| Maximum | 2 516 ms | 2 196 ms |
| Recherche (embedding + pgvector) | 22 ms | 20 ms |
| Appel au LLM | 1 183 ms | 1 123 ms |
| dont chargement | 6 ms | 6 ms |
| dont lecture du prompt | 186 ms | 135 ms |
| dont génération | 920 ms | 908 ms |
| dont reste (non détaillé par Ollama) | 72 ms | 74 ms |
| Tokens de prompt (dont en cache) | 884 (390) | 884 (538) |
| Tokens générés | 95 | 95 |
| Tokens générés par seconde | 103,1 | 104,1 |

- Premier appel, modèle non chargé : 13,0 s.
- Mémoire vidéo selon Ollama : 3,87 Go (LLM) et 0,67 Go (embedding).
- GPU et mémoire vidéo totale non relevés : windows_exporter n'était pas lancé.
- La passe 2 lit le prompt plus vite : davantage de tokens sont déjà en cache.

## Avec reformulation (`multiquery-rrf`), 100 questions

Même machine et mêmes réglages. Outil d'évaluation en `--totals-only`, une passe par jeu,
modèle déchargé avant chaque jeu.

| Qualité | Réglage | Gardé de côté | Total |
|---|---|---|---|
| Recall@5 | 41/46 | 40/46 | 81/92 |
| MRR | 0,780 | 0,717 | 0,749 |
| Bon passage cité | 40/46 | 38/46 | 78/92 |
| Citations présentes et valides | 44/46 | 46/46 | 90/92 |
| Annonce une vérification | 4/4 | 4/4 | 8/8 |
| `must` réussi | 44/50 | 34/50 | 78/100 |
| `must_not` réussi | 47/50 | 49/50 | 96/100 |
| `NEED_HUMAN_REVIEW` | 1/50 | 2/50 | 3/100 |

| Temps | Réglage | Gardé de côté |
|---|---|---|
| Brouillon, moyenne | 1 559 ms | 1 780 ms |
| p50 (approché) | ~1 490 ms | ~1 680 ms |
| p95 (approché) | ~2 570 ms | ~3 040 ms |
| Recherche, reformulation comprise | 380 ms | 459 ms |
| Appel de reformulation | 341 ms | 419 ms |
| Appel de brouillon | 1 173 ms | 1 318 ms |
| Tokens reformulation (prompt / générés) | 294 / 28 | 303 / 36 |
| Tokens brouillon (prompt / générés) | 879 / 96 | 881 / 111 |

Les percentiles viennent des histogrammes du backend. Jeu de réglage : temps relevés sur
49 brouillons sur 50 (le premier est passé avant le relevé).
