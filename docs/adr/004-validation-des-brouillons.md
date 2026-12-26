# ADR-004 : Valider les brouillons sur trois critères

- **Date** : 2026-12-26
- **Statut** : Accepté, implémenté

## Contexte

Le Recall@5 note la recherche : le bon passage est-il parmi les 5 premiers ? Il
ne dit rien de l'email que le LLM écrit ensuite. En `baseline`, les trois modèles
reçoivent les mêmes passages et ont donc le même Recall@5, alors que leurs
brouillons diffèrent.

Deux erreurs observées en relisant des brouillons :

- **garantie de 6 mois au lieu de 3** pour une batterie : la règle générale des
  CGV appliquée à la place de celle de la fiche produit. Le chiffre n'était pas
  inventé ;
- **« frais de renvoi inclus »** dans les 5 € d'un échange de taille, alors qu'ils
  sont à la charge du client : une invention sans aucun chiffre.

## Décision

Trois critères, qui répondent à des questions différentes.

| Critère | Question | Comparé à | Où |
|---|---|---|---|
| `NEED_HUMAN_REVIEW` | Ce chiffre vient-il de quelque part ? | passages retrouvés et message du client | backend, sur tout brouillon |
| `must` | La réponse attendue est-elle là ? | valeurs écrites par question | évaluation seulement |
| `must_not` | Une réponse fausse est-elle là ? | valeurs écrites par question | évaluation seulement |

```mermaid
flowchart LR
    Q[Question] --> R[Recherche]
    R --> P[5 passages]
    P --> L[LLM]
    L --> B[Brouillon]
    P -.-> M1[Recall@5]
    B --> N[NEED_HUMAN_REVIEW]
    P --> N
    Q --> N
    B --> V[must et must_not]
    C[Corrigé : questions.yaml] --> V
    C --> M1
```

### `NEED_HUMAN_REVIEW`

Un montant, un délai ou un nombre du brouillon qui n'est ni dans les passages ni
dans la question déclenche l'alerte. L'unité compte : « 10 jours » n'est pas
justifié par « Article 10 ».

Trois autres signaux sont relevés sans demander de relecture : chiffre absent du
passage cité, chiffre avec unité sans citation, citation d'un passage inexistant.

Métriques : `rag.draft.review` et `rag.draft.warnings`, par modèle et recherche.

### `must` et `must_not`

Chaque question vaut 1 ou 0 pour chacun des deux critères, et on additionne.
`must` vaut 1 si **toutes** ses valeurs sont présentes ; `must_not` vaut 1 si
**aucune** ne l'est. « | » sépare les écritures acceptées.

## Pourquoi

- **Du code plutôt qu'un LLM juge** : gratuit, instantané, rejouable à
  l'identique. Un juge local se trompe aussi et devrait lui-même être évalué.
- **Deux familles de critères** : l'alerte fonctionne sur une vraie question,
  sans corrigé ; `must` et `must_not` voient la mauvaise règle, mais seulement sur
  le jeu de test.

## Premiers résultats

50 questions de `questions.yaml`, recherche `baseline`, une seule passe.

| | `qwen3:4b-instruct` | `ministral-3:3b` | `gemma3:4b` |
|---|---|---|---|
| `must` réussi | 41/50 | 42/50 | 30/50 |
| `must_not` réussi | 47/50 | 49/50 | 49/50 |
| `NEED_HUMAN_REVIEW` | 0/50 | 0/50 | 0/50 |

Aucun modèle n'a sorti de chiffre absent de la recherche. Les échecs viennent de
réponses manquantes, évasives ou appliquant la mauvaise règle.

## Limites

- **Les valeurs ont été ajustées après avoir lu des brouillons** de ces trois
  modèles (formulations justes mais non prévues, négations). Ces résultats sont
  donc optimistes et ce jeu ne peut plus juger à l'aveugle.
- La comparaison de texte ne comprend pas le sens : une formulation imprévue ou
  une négation peut fausser un résultat. Un échec est un brouillon à relire.
- Un brouillon évasif passe facilement `must_not` : les deux critères se lisent
  ensemble.
- Un brouillon peut contenir la bonne valeur et se tromper ailleurs.
- L'alerte ne voit ni une invention sans chiffre, ni un chiffre présent dans les
  passages mais mal appliqué.
- Le prompt a été mis au point avec `qwen3:8b`, qui n'est pas dans la comparaison.

## Jeu gardé de côté

Les valeurs de `questions-test.yaml` ont été écrites le 2026-12-26 à partir de la
documentation et des faits attendus, sans lire de brouillon de ce jeu. Elles ne
doivent pas être retouchées après les résultats : c'est le juge intact. Seuls des
totaux en sont publiés.
