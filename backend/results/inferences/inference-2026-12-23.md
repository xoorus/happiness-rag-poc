# Mesures d'inférence, 2026-12-23

PC Windows, AMD RX 7700 XT (12 Go), Ollama 0.40.25, `qwen3:8b` (Q4_K_M), `temperature=0`,
`seed=42`, contexte 8192, 5 passages par brouillon. Une seule passe par recherche.
Protocole : [ADR-003](../../../docs/adr/003-mesure-inference.md).

## Jeu de réglage (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 39/46 | 35/46 | 41/46 |
| Brouillon, moyenne | 2,77 s | 2,75 s | 3,32 s |
| Appel de brouillon, p95 | 4,1 s | 4,0 s | 4,1 s |
| Appel de reformulation, moyenne | | | 0,57 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,61 s |
| Génération du brouillon, tokens/s | 35,4 | 35,1 | 35,3 |
| Tokens de prompt par question | ~890 | ~915 | ~885 + 300 |
| Tokens générés par question | ~79 | ~77 | ~79 + 21 |
| GPU (calcul), médiane | 85 % | 84 % | 83 % |
| CPU, moyenne | 11 % | 11 % | 11 % |
| Bon passage cité | 39/46 | 35/46 | 40/46 |

## Jeu gardé de côté (50 questions)

| | `baseline` | `hybrid-rrf` | `multiquery-rrf` |
|---|---|---|---|
| Recall@5 | 44/46 | 44/46 | 42/46 |
| MRR | 0,776 | 0,824 | 0,753 |
| Brouillon, moyenne | 3,17 s | 3,13 s | 3,80 s |
| Appel de brouillon, p95 | 5,4 s | 5,3 s | 5,0 s |
| Appel de reformulation, moyenne | | | 0,71 s |
| Recherche (reformulation comprise) | 0,02 s | 0,04 s | 0,74 s |
| Génération du brouillon, tokens/s | 35,3 | 34,9 | 35,1 |
| Tokens de prompt par question | ~885 | ~910 | ~890 + 310 |
| Tokens générés par question | ~93 | ~91 | ~92 + 27 |
| GPU (calcul), médiane | 85 % | 84 % | 85 % |
| CPU, moyenne | 10 % | 11 % | 10 % |
| Bon passage cité | 42/46 | 41/46 | 41/46 |

## Commun aux séries

- Toutes les réponses se terminent par `stop` : aucune coupée.
- Au repos : CPU 6 à 7 %, GPU calcul ~0 %.
- Mémoire vidéo utilisée par tout le PC : 7,8 Go avec les modèles chargés, 2,2 Go sans.
- Processus `llama-server` : 51 à 63 % d'un cœur pendant les séries.
- Environ 45 % des tokens de prompt des brouillons viennent du cache.

## Ce qu'on peut en dire

- La recherche choisie ne change pas la vitesse de génération.
- `multiquery-rrf` coûte environ 0,6 s de plus par brouillon (+20 %) et environ un tiers
  de tokens en plus, pour un Recall@5 total égal à `baseline` (83/92).
- `hybrid-rrf` totalise 79/92.

## Limites

- Une seule passe : pas de mesure de la variation d'une série à l'autre.
- Le même jour, la génération a été mesurée à ~11 tokens/s, sans explication.
- 4 relevés GPU aberrants (valeurs négatives) dans deux séries : d'où la médiane.
- Les valeurs de Prometheus sont extrapolées (`increase()`) et le p95 est approché.

## Retrouver les courbes dans Grafana

`http://localhost:3000/d/rag-inference?from=1798043382000&to=1798044563000`
