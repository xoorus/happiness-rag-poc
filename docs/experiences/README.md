# Journal des expériences

Chaque fiche raconte une approche testée sur la recherche : pourquoi je l'ai essayée, ce qui a marché, ce qui a raté, et les chiffres. Toutes les approches répondent aux mêmes questions ([`questions.yaml`](../../happiness-rag-eval/data/questions.yaml)), donc les scores se comparent directement.

| # | Approche | Profil | Recall@5 | MRR | Latence médiane |
|---|---|---|---|---|---|
| 0 | Recherche vectorielle simple (référence) | `baseline` | 39/46 (84 %) | 0,734 | 0,02 s |
| 1 | [Reformulation par le LLM + RRF](01-reformulation-rrf.md) | `multiquery-rrf` | 41/46 (89 %) | 0,751 | 1,00 s |

- **Recall@5** : le nombre de questions où la réponse est dans les 5 premiers résultats. Si la réponse demande plusieurs passages, il les faut tous.
- **MRR** : la moyenne de 1/rang. Il voit si la réponse est 1re ou 5e, ce que le Recall@5 ne voit pas.
- 4 questions sur 50 n'ont pas de réponse dans les documents et ne comptent pas dans les scores.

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
- **La recherche confond la PV-18 et la PV-18 Pro.** Sur "garantie batterie pv18", c'est la fiche de la Pro qui sort 1re, avec les deux profils. La bonne fiche est 2e, donc l'éval dit que c'est réussi, mais un LLM pourrait répondre 6 mois au lieu de 3.

## Deux jeux de questions

- **Pour régler** : [`questions.yaml`](../../happiness-rag-eval/data/questions.yaml), 50 questions. Les 10 premières m'ont servi à choisir le prompt, donc leur score est un peu flatteur.
- **Pour le score final** : [`questions-test.yaml`](../../happiness-rag-eval/data/questions-test.yaml), 50 autres questions, jamais utilisées pour régler quoi que ce soit. Elles n'ont pas encore été lancées.

Limite à garder en tête : les documents sont fictifs et écrits avec une IA, comme une bonne partie des questions. Les questions de vrais clients seraient sûrement plus dures.
