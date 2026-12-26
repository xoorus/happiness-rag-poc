# Trois petits modèles sur 100 questions, 2026-12-26

PC Windows, AMD RX 7700 XT (12 Go), Ollama, `temperature=0`, `seed=42`, contexte 8192,
5 passages par brouillon, une seule passe. Deux recherches : `baseline` et
`multiquery-rrf` (reformulation). 100 questions : 50 de réglage et 50 gardées de côté.
Critères des brouillons : [ADR-004](../../docs/adr/004-validation-des-brouillons.md).

## Coût (50 questions de réglage / 50 gardées), recherche `baseline`

| | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| Brouillon, moyenne | 1,16 / 1,29 s | 1,01 / 1,14 s | 1,19 / 1,29 s |
| Appel de brouillon, p95 | 1,8 / 2,1 s | 1,6 / 1,9 s | 1,7 / 1,8 s |
| Génération, tokens/s | 106 / 105 | 117 / 116 | 98 / 98 |
| Tokens générés par brouillon | 95 / 109 | 94 / 109 | 80 / 89 |
| Mémoire du modèle (GPU) | 3,87 Go | 3,45 Go | 3,03 Go |
| Mémoire vidéo totale, max | 7,0 Go | 7,5 Go | 7,2 Go |
| GPU calcul, médiane | 80 / 81 % | 75 / 76 % | 75 / 76 % |
| CPU total, moyenne | 17 / 15 % | 16 / 16 % | 26 / 25 % |
| `llama-server`, % d'un cœur | 125 / 113 | 130 / 121 | 149 / 135 |

## Reformulation (`multiquery-rrf`)

| | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| Appel de reformulation, moyenne | 0,34 / 0,43 s | 0,61 / 0,65 s | 0,65 / 0,69 s |
| Tokens générés | 28 / 37 | 65 / 69 | 47 / 50 |
| Recherche complète | 0,38 / 0,47 s | 0,65 / 0,69 s | 0,69 / 0,73 s |
| Brouillon de bout en bout | 1,47 / 1,76 s | 1,67 / 1,82 s | 1,90 / 2,03 s |
| Questions où un nombre est ajouté (sur 100) | 0 | 23 | 16 |

## Recherche (92 questions ayant une réponse)

| Recall@5 | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| `baseline` (le LLM n'intervient pas) | 83 | 83 | 83 |
| `multiquery-rrf` | 81 (41 + 40) | 78 (38 + 40) | 83 (42 + 41) |

## Brouillons (100 questions)

| `baseline` | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| `must` réussi | 76 (41 + 35) | 71 (42 + 29) | 53 (28 + 25) |
| `must_not` réussi | 95 | 97 | 97 |
| `NEED_HUMAN_REVIEW` | 2 | 2 | 1 |
| Bon passage cité (sur 92) | 77 | 77 | 60 |
| Citations présentes et valides (sur 92) | 86 | 87 | 75 |

| `multiquery-rrf` | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| `must` réussi | 79 (44 + 35) | 62 (35 + 27) | 54 (32 + 22) |
| `must_not` réussi | 96 | 96 | 98 |
| `NEED_HUMAN_REVIEW` | 4 | 5 | 1 |
| Bon passage cité (sur 92) | 77 | 74 | 60 |
| Citations présentes et valides (sur 92) | 89 | 85 | 77 |

## Deux alertes relues (jeu de réglage)

- **Vraie alerte**, `qwen3:4b-instruct`, q21 : « 3 jours ouvrés » alors que la règle dit
  « 3 jours ». Le délai annoncé au client est allongé.
- **Fausse alerte**, `ministral-3:3b`, q30 : « 50 % » alors que le passage dit « à moitié ».

## Limites

- **Les tableaux ci-dessus viennent de la première passe** (voir la deuxième en fin de page).
  Le Recall@5 `multiquery-rrf` du 2026-12-25 donnait 80 pour Qwen et 81 pour Ministral,
  contre 81 et 78 ici. La cause de cet écart n'est pas identifiée.
- **Les scores `must` du jeu de réglage sont flattés** : ses valeurs ont été élargies
  après lecture de brouillons. Le jeu gardé de côté, jamais relu, est le juge.
- Le code compare du texte : une réponse juste formulée autrement compte comme un échec.
- Le prompt a été mis au point avec `qwen3:8b`, absent de la comparaison.
- Valeurs Prometheus extrapolées (`increase()`), p95 approché, 4 relevés GPU aberrants
  écartés (médiane).

## Données

- Résumé et courbes : [metrics-2026-12-26/](metrics-2026-12-26/).
- Brouillons et Recall détaillé du jeu de réglage : `drafts-*-2026-12-26.md`, `recall-*-2026-12-26.md`.
- Copie de Prometheus, hors de Git : `monitoring/snapshots/2026-12-26`.
- Grafana : [Qwen](http://localhost:3000/d/rag-inference?from=1798298760000&to=1798299233000),
  [Ministral](http://localhost:3000/d/rag-inference?from=1798299310000&to=1798299782000),
  [Gemma](http://localhost:3000/d/rag-inference?from=1798299886000&to=1798300398000).

## Ajout : un modèle plus gros, `ministral-3:8b` (8,9 milliards de paramètres)

Même série, lancée le même jour après les trois petits modèles (raisonnement coupé).
Valeurs : réglage / gardé, ou total sur 100. À comparer à `ministral-3:3b`.

| | `ministral-3:3b` | `ministral-3:8b` |
|---|---|---|
| Brouillon `baseline`, moyenne | 1,01 / 1,14 s | 1,81 / 1,99 s |
| Brouillon `multiquery-rrf`, moyenne | 1,67 / 1,82 s | 3,02 / 3,36 s |
| Génération, tokens/s | 117 / 116 | 63 / 62 |
| Mémoire du modèle (GPU) | 3,45 Go | 6,55 Go |
| Mémoire vidéo totale, max | 7,5 Go | 10,6 Go |
| GPU calcul, médiane, `baseline` | 75 / 76 % | 83 / 83 % |
| CPU total, `baseline` | 16 / 16 % | 14 / 19 % |
| Recall@5 `multiquery-rrf` (sur 92) | 78 | 87 (42 + 45) |
| Reformulations avec nombre ajouté (sur 100) | 23 | 7 |
| `must` réussi, `baseline` | 71 (42 + 29) | 71 (39 + 32) |
| `must` réussi, `multiquery-rrf` | 62 (35 + 27) | 74 (41 + 33) |
| `must_not` réussi, `baseline` / `multiquery-rrf` | 97 / 96 | 99 / 98 |
| `NEED_HUMAN_REVIEW`, `baseline` / `multiquery-rrf` | 2 / 5 | 3 / 2 |
| Bon passage cité (sur 92), `baseline` / `multiquery-rrf` | 77 / 74 | 81 / 84 |

Données : [metrics-2026-12-26/ministral-3-8b/](metrics-2026-12-26/ministral-3-8b/),
`drafts-ministral-3-8b-2026-12-26.md`, `recall-ministral-3-8b-2026-12-26.md`.
Copie de Prometheus des quatre séries : `monitoring/snapshots/2026-12-26-avec-8b`.
[Grafana](http://localhost:3000/d/rag-inference?from=1798301873000&to=1798302585000).

## Deuxième passe et moyenne

Les quatre modèles ont été relancés le même jour, dans le même ordre.

- **Qualité : aucune différence.** Brouillons identiques mot pour mot, mêmes `must`,
  `must_not`, `NEED_HUMAN_REVIEW`, format, citations, Recall@5 et nombres ajoutés par la
  reformulation. La moyenne est donc égale à la première passe.
- **Durées : 0,03 s d’écart au plus** sur la moyenne d'un brouillon. Tokens/s : 2 % au plus.
- **CPU : c'est la mesure la moins stable**, jusqu'à 8 points d'écart (l'activité du PC
  en dépend).

Deux passes identiques montrent que la mesure est reproductible ce jour-là, pas que les
écarts entre modèles se retrouveraient sur d'autres questions.

Moyennes par série : [resume-moyenne-2-passes.csv](metrics-2026-12-26/resume-moyenne-2-passes.csv).
Détail de la passe : [metrics-2026-12-26/passe2/](metrics-2026-12-26/passe2/), `*-passe2.md`.
Copie de Prometheus, hors de Git : `monitoring/snapshots/2026-12-26-deux-passes`.
