# Trois modèles, 2026-12-25

Même protocole : PC Windows, RX 7700 XT, 100 questions × 3 recherches, une seule passe.
La série `qwen3:8b` date du 23. Fiches détaillées : [8b](inference-2026-12-23.md),
[4b-instruct](inference-2026-12-25-qwen3-4b-instruct.md),
[ministral](inference-2026-12-25-ministral-3-3b.md).

Vitesse et ressources : recherche `baseline`, jeu de réglage / jeu gardé de côté.

| | `qwen3:8b` | `qwen3:4b-instruct` | `ministral-3:3b` |
|---|---|---|---|
| Brouillon, moyenne | 2,77 / 3,17 s | 1,17 / 1,29 s | 1,03 / 1,15 s |
| Génération, tokens/s | 35 / 35 | 106 / 105 | 116 / 116 |
| Tokens générés par brouillon | ~79 / ~93 | ~95 / ~108 | ~95 / ~110 |
| Mémoire du modèle | 6,3 Go | 3,9 Go | 3,45 Go |
| GPU calcul, médiane | 85 / 85 % | 79 / 81 % | 74 / 75 % |
| CPU total, moyenne | 11 / 10 % | 17 / 16 % | 18 / 16 % |

Qualité, sur 92 questions (les deux jeux) :

| | `qwen3:8b` | `qwen3:4b-instruct` | `ministral-3:3b` |
|---|---|---|---|
| Recall@5 `multiquery-rrf` | 83 | 80 | 81 |
| Bon passage cité, `baseline` | 81 | 78 | 75 |
| Bon passage cité, `hybrid-rrf` | 76 | 77 | 72 |
| Bon passage cité, `multiquery-rrf` | 81 | 76 | 73 |
| Citations présentes et valides, `baseline` | 90 | 88 | 87 |

Format de l'email respecté : 100 % pour les deux Qwen (brouillons `baseline`), 2 sur 100
pour Ministral, qui écrit en Markdown.

## Relecture de 4 brouillons (`baseline`, q01 à q04)

- q02 : `ministral-3:3b` invente « frais de renvoi inclus » (ils sont à la charge du client)
  et un délai de 15 jours pour confirmer la disponibilité.
- q04 : les deux petits modèles répondent 3 mois (juste), le `8b` 6 mois (faux).

Quatre brouillons ne permettent pas de classer les modèles.

## Limites

- La variation d'une série à l'autre n'a pas été mesurée.
- Les trois modèles ne diffèrent pas que par la taille.
