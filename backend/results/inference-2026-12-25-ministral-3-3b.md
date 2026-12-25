# Mesures d'inférence, 2026-12-25, `ministral-3:3b`

PC Windows, AMD RX 7700 XT (12 Go), Ollama 0.40.25, `ministral-3:3b` (3,8 milliards de
paramètres, Q4_K_M), `temperature=0`, `seed=42`, contexte 8192, 5 passages par brouillon.
Une seule passe par recherche. Protocole : [ADR-003](../../docs/adr/003-mesure-inference.md).

## Jeu de réglage (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 39/46 | 35/46 | 41/46 |
| MRR | 0,734 | 0,679 | 0,768 |
| Brouillon, moyenne | 1,03 s | 1,03 s | 1,71 s |
| Appel de brouillon, p95 | 1,6 s | 1,6 s | 1,7 s |
| Appel de reformulation, moyenne | | | 0,62 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,66 s |
| Génération du brouillon, tokens/s | 116 | 116 | 115 |
| Tokens de prompt par question | ~815 | ~835 | ~830 + 265 |
| Tokens générés par question | ~95 | ~94 | ~100 + 66 |
| GPU (calcul), médiane | 74 % | 74 % | 73 % |
| CPU, moyenne | 18 % | 16 % | 18 % |
| `llama-server`, % d'un cœur | 132 | 133 | 107 |
| Format de l'email respecté | 1/50 | 0/50 | 1/50 |
| Bon passage cité | 35/46 | 33/46 | 38/46 |

## Jeu gardé de côté (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 44/46 | 44/46 | 40/46 |
| MRR | 0,776 | 0,824 | 0,718 |
| Brouillon, moyenne | 1,15 s | 1,13 s | 1,76 s |
| Appel de brouillon, p95 | 1,7 s | 1,7 s | 1,6 s |
| Appel de reformulation, moyenne | | | 0,65 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,69 s |
| Génération du brouillon, tokens/s | 116 | 116 | 116 |
| Tokens de prompt par question | ~805 | ~830 | ~820 + 275 |
| Tokens générés par question | ~110 | ~106 | ~104 + 70 |
| GPU (calcul), médiane | 75 % | 74 % | 74 % |
| CPU, moyenne | 16 % | 16 % | 15 % |
| `llama-server`, % d'un cœur | 124 | 123 | 105 |
| Format de l'email respecté | 1/50 | 1/50 | 0/50 |
| Bon passage cité | 40/46 | 39/46 | 35/46 |

## Commun aux séries

- Toutes les réponses se terminent par `stop` : aucune coupée.
- Mémoire du modèle : 3,45 Go, entièrement sur le GPU.
- Le format échoue surtout parce que l'email commence par `**Objet :**` (Markdown).

## Limites

- Une seule passe : pas de mesure de la variation d'une série à l'autre.
- 4 relevés GPU aberrants (valeurs négatives) : d'où la médiane.
- Les valeurs de Prometheus sont extrapolées (`increase()`) et le p95 est approché.

## Retrouver les courbes dans Grafana

`http://localhost:3000/d/rag-inference?from=1798221147000&to=1798221744000`
