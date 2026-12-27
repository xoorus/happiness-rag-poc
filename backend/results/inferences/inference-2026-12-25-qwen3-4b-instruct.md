# Mesures d'inférence, 2026-12-25, `qwen3:4b-instruct`

PC Windows, AMD RX 7700 XT (12 Go), Ollama 0.40.25, `qwen3:4b-instruct` (Q4_K_M),
`temperature=0`, `seed=42`, contexte 8192, 5 passages par brouillon. Une seule passe par
recherche. Protocole : [ADR-003](../../../docs/adr/003-mesure-inference.md).

## Jeu de réglage (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 39/46 | 35/46 | 41/46 |
| MRR | 0,734 | 0,679 | 0,780 |
| Brouillon, moyenne | 1,17 s | 1,14 s | 1,50 s |
| Appel de brouillon, p95 | 1,9 s | 1,7 s | 1,8 s |
| Appel de reformulation, moyenne | | | 0,34 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,38 s |
| Génération du brouillon, tokens/s | 105,8 | 105,6 | 105,6 |
| Tokens de prompt par question | ~885 | ~905 | ~880 + 295 |
| Tokens générés par question | ~95 | ~89 | ~95 + 28 |
| GPU (calcul), médiane | 79 % | 79 % | 77 % |
| CPU, moyenne | 17 % | 17 % | 15 % |
| `llama-server`, % d'un cœur | 130 | 123 | 108 |
| Bon passage cité | 37/46 | 34/46 | 39/46 |

## Jeu gardé de côté (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 44/46 | 44/46 | 39/46 |
| MRR | 0,776 | 0,824 | 0,709 |
| Brouillon, moyenne | 1,29 s | 1,27 s | 1,75 s |
| Appel de brouillon, p95 | 2,0 s | 1,9 s | 2,0 s |
| Appel de reformulation, moyenne | | | 0,43 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,47 s |
| Génération du brouillon, tokens/s | 104,9 | 104,7 | 105,3 |
| Tokens de prompt par question | ~875 | ~900 | ~880 + 305 |
| Tokens générés par question | ~108 | ~104 | ~112 + 38 |
| GPU (calcul), médiane | 81 % | 78 % | 78 % |
| CPU, moyenne | 16 % | 19 % | 14 % |
| `llama-server`, % d'un cœur | 110 | 114 | 102 |
| Bon passage cité | 41/46 | 43/46 | 37/46 |

## Commun aux séries

- Toutes les réponses se terminent par `stop` : aucune coupée.
- Au repos : CPU 8 à 9 %, GPU calcul ~1 %.
- Mémoire du modèle : 3,9 Go, entièrement sur le GPU. Mémoire vidéo utilisée par tout le PC
  pendant les séries : 6,5 Go.
- 45 à 55 % des tokens de prompt des brouillons viennent du cache.

## Limites

- Une seule passe : pas de mesure de la variation d'une série à l'autre.
- 4 relevés GPU aberrants (valeurs négatives) dans la série `multiquery-rrf` de réglage.
- Les valeurs de Prometheus sont extrapolées (`increase()`) et le p95 est approché.

## Retrouver les courbes dans Grafana

`http://localhost:3000/d/rag-inference?from=1798220125000&to=1798220736000`
