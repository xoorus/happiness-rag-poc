# `qwen3:8b` contre `qwen3:4b-instruct`, 2026-12-25

Même protocole que la [référence du 23](inferences/inference-2026-12-23.md) : PC Windows, RX 7700 XT,
100 questions × 3 recherches, `temperature=0`, `seed=42`. La série `4b-instruct` date du 25,
celle du `8b` du 23. Une seule passe chacune.

Valeurs : jeu de réglage / jeu gardé de côté.

| `baseline` | `qwen3:8b` | `qwen3:4b-instruct` |
|---|---|---|
| Brouillon, moyenne | 2,77 s / 3,17 s | 1,17 s / 1,29 s |
| Génération, tokens/s | 35 / 35 | 106 / 105 |
| Tokens générés par brouillon | ~79 / ~93 | ~95 / ~108 |
| Mémoire du modèle | 6,3 Go | 3,9 Go |
| GPU calcul, médiane | 85 % / 85 % | 79 % / 81 % |
| CPU total, moyenne | 11 % / 10 % | 17 % / 16 % |
| `llama-server`, % d'un cœur | 62 / 51 | 130 / 110 |

`hybrid-rrf` se comporte comme `baseline`. `multiquery-rrf` : 3,32 / 3,80 s avec le `8b`,
1,50 / 1,75 s avec le `4b-instruct`.

## Qualité, sur 92 questions (les deux jeux)

| | `qwen3:8b` | `qwen3:4b-instruct` |
|---|---|---|
| Recall@5 `multiquery-rrf` | 83 (41 + 42) | 80 (41 + 39) |
| Bon passage cité, `baseline` | 81 | 78 |
| Bon passage cité, `hybrid-rrf` | 76 | 77 |
| Bon passage cité, `multiquery-rrf` | 81 | 76 |
| Citations présentes et valides, `baseline` | 90 | 88 |

Le Recall@5 de `baseline` (83) et `hybrid-rrf` (79) est identique : ces recherches
n'utilisent pas le LLM.

## Relecture de 4 brouillons (`baseline`, q01 à q04)

- q04 : le `4b-instruct` répond 3 mois (juste), le `8b` 6 mois (faux).
- q02 : le `4b-instruct` est plus complet (délai de 15 jours).
- q01 et q02 : le `4b-instruct` ajoute « Ce point sera vérifié » sans dire lequel. La règle
  « annonce une vérification » ne voit pas ce défaut.

Quatre brouillons ne permettent pas de conclure sur la qualité.

## `qwen3:4b` écarté

Avec `think=false`, `qwen3:4b` a quand même raisonné, en anglais, dans le texte de la
réponse : ~1 860 tokens et 18,9 s par brouillon (`baseline`, réglage). Série arrêtée.

## Limites

- Deux choses changent peut-être à la fois : la taille, et la version du modèle
  (la variante `instruct` n'est probablement pas issue de la même publication que le
  `8b`, à vérifier).
- La variation d'une série à l'autre n'a pas été mesurée.
- Quelques relevés GPU aberrants : d'où la médiane.
