# Journal des expériences

Chaque fiche raconte une approche testée sur la recherche : pourquoi je l'ai essayée, ce qui a marché, ce qui a raté, et les chiffres. Toutes les approches répondent aux mêmes questions ([`questions.yaml`](../../happiness-rag-eval/data/questions.yaml)), donc les scores se comparent directement.

| # | Approche | Profil | Recall@5 | MRR | Latence médiane |
|---|---|---|---|---|---|
| 0 | Recherche vectorielle simple (référence) | `baseline` | 38/46 (82 %) | 0,764 | 0,02 s |
| 1 | [Reformulation par le LLM + RRF](01-reformulation-rrf.md) | `multiquery-rrf` | 42/46 (91 %) | 0,804 | 1,16 s |

- **Recall@5** : le nombre de questions où le bon passage est dans les 5 premiers résultats.
- **MRR** : la moyenne de 1/rang. Il voit si le bon passage est 1er ou 5e, ce que le Recall@5 ne voit pas.
- 4 questions sur 50 n'ont pas de réponse dans les documents et ne comptent pas dans les scores.

Les mesures sont faites sur un Mac M4 Pro, modèles en local.
