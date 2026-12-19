# Journal des expériences

Chaque fiche raconte une approche testée sur la recherche : pourquoi je l'ai essayée, ce qui a marché, ce qui a raté, et les chiffres. Toutes les approches répondent aux mêmes questions ([`questions.yaml`](../../happiness-rag-eval/data/questions.yaml)), donc les scores se comparent directement.

Sur les questions de réglage :

| # | Approche | Profil | Recall@5 | MRR | Latence médiane |
|---|---|---|---|---|---|
| 0 | Recherche vectorielle simple (référence) | `baseline` | 39/46 (84 %) | 0,734 | 0,02 s |
| 1 | [Reformulation par le LLM + RRF](01-reformulation-rrf.md) | `multiquery-rrf` | 41/46 (89 %) | 0,751 | 1,00 s |
| 2 | [Hybride : sens + mots-clés, avec RRF](02-hybride-rrf.md) | `hybrid-rrf` | 35/46 (76 %) | 0,679 | 0,04 s |

Sur les questions gardées de côté, jamais utilisées pour régler (18 décembre 2026) :

| # | Approche | Recall@5 | MRR | Latence médiane |
|---|---|---|---|---|
| 0 | Recherche vectorielle simple (référence) | 44/46 (95 %) | 0,776 | 0,03 s |
| 1 | Reformulation par le LLM + RRF | 42/46 (91 %) | 0,737 | 1,38 s |
| 2 | Hybride : sens + mots-clés, avec RRF | 44/46 (95 %) | 0,824 | 0,06 s |

- **Recall@5** : le nombre de questions où la réponse est dans les 5 premiers résultats. Si la réponse demande plusieurs passages, il les faut tous.
- **MRR** : la moyenne de 1/rang. Il voit si la réponse est 1re ou 5e, ce que le Recall@5 ne voit pas.
- Dans chaque jeu, 4 questions sur 50 n'ont pas de réponse dans les documents et ne comptent pas dans les scores.

Les mesures sont faites sur un Mac M4 Pro, modèles en local.

## Pourquoi j'ai agrandi la base de documents

Au début, l'index faisait 35 passages (3 documents). Un top 5 en ramenait déjà 1 sur 7 : trop facile. Je suis passé à 20 documents et 184 passages, avec des fiches qui se ressemblent exprès : trois perceuses-visseuses, deux softshells, deux ponceuses, et une FAQ qui redit les CGV avec d'autres mots.

| Base | `baseline` | `multiquery-rrf` |
|---|---|---|
| 3 documents, 35 passages | 38/46 | 42/46 |
| 20 documents, 184 passages | 39/46 | 41/46 |

Les deux lignes ne se comparent pas directement : 15 questions nomment maintenant le produit, et une question peut avoir plusieurs bonnes réponses (CGV ou FAQ). Par contre, on peut comparer les deux colonnes d'une même ligne.

Ce qu'on voit :
- **L'avantage du RRF fond** : 2 questions de mieux au lieu de 4, toujours pour environ 1 s de plus. Sur 46 questions, un écart de 2 peut être de la chance.
- **La recherche confond la PV-18 et la PV-18 Pro.** Sur "garantie batterie pv18", c'est la fiche de la Pro qui sort 1re, avec ces deux profils (et l'hybride ne corrige pas ça). La bonne fiche est 2e, donc l'éval dit que c'est réussi, mais un LLM pourrait répondre 6 mois au lieu de 3.

## Deux jeux de questions

- **Pour régler** : [`questions.yaml`](../../happiness-rag-eval/data/questions.yaml), 50 questions. Les 10 premières m'ont servi à choisir le prompt, donc leur score est un peu flatteur.
- **Pour le score final** : [`questions-test.yaml`](../../happiness-rag-eval/data/questions-test.yaml), 50 autres questions, jamais utilisées pour régler quoi que ce soit. Je ne regarde que les totaux, pas les questions ratées, et je ne le lance qu'une fois par nouvelle approche.

## Ce que le jeu gardé de côté m'a appris

Sur les questions de réglage, la reformulation + RRF gagne de 2 questions. Sur les questions nouvelles, elle **perd** de 2 questions. En additionnant les deux jeux, c'est une égalité parfaite avec la recherche simple : 83/92 chacune, pour environ 1 s de plus par recherche.

Je ne peux donc pas dire que la reformulation améliore ma recherche. Sans le jeu de côté, j'aurais conclu l'inverse.

Même leçon avec l'hybride, mais à l'envers. Sur les questions de réglage, il perd 4 questions. Sur les questions nouvelles, il fait jeu égal avec la recherche simple, avec le meilleur MRR des trois (0,824). Au total, il fait 79/92 : moins bien, mais loin de l'échec que montrait le premier jeu tout seul. Je ne sais pas expliquer cet écart entre les deux jeux : [ma première explication n'a pas tenu](02-hybride-rrf.md#pourquoi-cet-écart--je-ne-sais-pas).

À ne pas surinterpréter :
- 2 questions d'écart sur 46, ça peut être de la chance, dans un sens comme dans l'autre.
- Les deux jeux ne posent pas le même genre de questions. Le jeu de réglage tourne beaucoup autour des CGV, là où la reformulation aide. Le jeu de côté porte surtout sur les fiches produits, que la recherche simple trouve déjà bien. C'est une hypothèse, pas une preuve.
- Avec 44/46, la recherche simple est presque au maximum sur le jeu de côté : il reste peu de place pour voir si une autre approche fait mieux. Le MRR sera plus parlant.

Limite à garder en tête : les documents sont fictifs et écrits avec une IA, comme une bonne partie des questions. Les questions de vrais clients seraient sûrement plus dures.
