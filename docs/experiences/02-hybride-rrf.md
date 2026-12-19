# Expérience 2 : la recherche hybride, par le sens et par les mots

**En bref** : j'ai ajouté une recherche par mots-clés à côté de la recherche vectorielle. Sur les questions de réglage, c'est moins bien : 35/46 au lieu de 39. Sur des questions nouvelles, c'est aussi bien : 44/46, avec la bonne réponse classée plus haut. Et c'est presque gratuit : 0,04 s par recherche, sans LLM.

## L'idée : deux libraires

Imagine une librairie avec deux libraires. Tu leur poses la même question.

- **Le premier comprend le sens.** Tu lui dis "ma perceuse a lâché", il pense panne et garantie. Mais il est flou sur les références : pour lui, une PV-18 et une PV-18 Pro, c'est presque pareil. C'est la recherche vectorielle.
- **Le deuxième ne comprend rien, mais il connaît chaque mot de chaque livre.** Tu lui dis "norme veste", il sort les pages où ces mots sont écrits. Par contre, si tu dis "marche arrière" et que la fiche dit "inverseur", il passe à côté. C'est la recherche par mots-clés.

Chacun revient avec sa pile de livres, le meilleur sur le dessus. Ensuite ils se parlent : un livre bien placé dans les deux piles passe en premier. Cette discussion, c'est le RRF, le même que dans l'[expérience 1](01-reformulation-rrf.md).

Comme ils ne se trompent pas sur les mêmes questions, l'un devrait rattraper l'autre. C'est le pari de la recherche hybride.

## Comment ça marche

```
HybridPipeline (profil hybrid-rrf)
  ├─ recherche par le sens   → 20 passages (pgvector)
  ├─ recherche par les mots  → 20 passages (PostgreSQL)
  └─ RRF                     → les meilleurs des deux listes
```

Pas besoin d'un autre outil : PostgreSQL sait chercher des mots dans du texte (*full-text search*).
- Il simplifie les mots : "garantie" et "garanties" deviennent `garant`. Il enlève aussi les mots vides comme "la" ou "du".
- Par défaut, il veut **tous** les mots de la question dans le passage. Avec "La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?", il ne trouve rien. J'ai donc remplacé les ET par des OU.
- `ts_rank` donne une note à chaque passage, et on garde les 20 meilleurs.

## Premier essai : 33/46, la douche froide

| Profil | Recall@5 | MRR |
|---|---|---|
| `baseline` (recherche simple) | 39/46 | 0,734 |
| `hybrid-rrf`, premier essai | **33/46** | 0,592 |

2 questions gagnées, 8 perdues. Exemple avec q24 :

Q : la veste hapi wear pro ele respecte quel norme ?

Attendu : fiche-veste-softshell-hv > Caractéristiques

Ce que trouve la recherche par mots :

| Rang | Passage | Mots trouvés |
|---|---|---|
| 1 | veste Hapi Wear Pro > Présentation | hapi, pro, veste, wear |
| 2 | veste basic > Présentation | hapi, veste, wear |
| 3 | batteries 18 V > Compatibilité | hapi, pro |
| 21 | **veste Hapi Wear Pro > Caractéristiques** | norme |

Le tableau des caractéristiques ne redit pas le nom de la veste : il est dans le titre de la fiche. Et ma requête ne lisait que le contenu du passage. La recherche vectorielle, elle, reçoit le titre et les sous-titres depuis le début. Mes deux libraires ne lisaient pas la même page.

Détail complet : [rapport de ce run](../../backend/results/archived/2026-12-18_17-19-09.md).

## Deuxième essai : avec le titre et les sous-titres, 35/46

| | Question | Premier essai | Avec le titre |
|---|---|---|---|
| q24 | la veste hapi wear pro ele respecte quel norme ? | 9 | **1** |
| q29 | la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ? | 12 | **1** |
| q32 | le prix de la veste hapi wear pro | 9 | **2** |
| q47 | Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ? | 9 | **3** |
| q21 | jai recu le colis tout abimé hier, je fai quoi ?? | 4 | **7** |
| q42 | On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ? | 2 | **14** |

4 questions récupérées, 2 perdues. Les questions sur une fiche produit vont mieux, mais on reste derrière la recherche simple.

## Ce qui coince encore

### Le nom du produit prend toute la place
Sur q42, le client parle de **livraison**. Mais toutes les sections de la veste marquent maintenant des points grâce au titre de la fiche :

| Rang | Passage | Mots trouvés |
|---|---|---|
| 1 | veste Hapi Wear Pro > Présentation | hapi, pro, veste, wear |
| 2 | veste Hapi Wear Pro > Guide des tailles | hapi, pro, veste, wear |
| 22 | **CGV > Article 6 – Livraison** | livraison, 3 |
| 64 | **FAQ > Combien coûte la livraison ?** | livraison |

C'est le même problème que dans l'expérience 1 : le sujet de la question écrase ce que le client demande.

Pour `ts_rank`, tous les mots se valent. "Hapi" est dans 145 passages sur 184, il ne devrait presque rien peser. J'ai donc testé à part l'idée classique des moteurs de recherche (l'IDF) : plus un mot est rare, plus il compte. Ça ne suffit pas, l'article sur la livraison reste 24e :
- Le mot le plus rare de la question, c'est "prend", qui ne dit rien de la demande.
- "wear", "pro" et "veste" pèsent ensemble trois fois plus que "livraison".

Rare ne veut pas dire important.

### Deux avis moyens battent un très bon avis
Dans le RRF, chaque libraire a une voix.

| | Par le sens | Par les mots | Score RRF |
|---|---|---|---|
| Passage A | 1er | absent | 1/61 = 0,016 |
| Passage B | 10e | 10e | 1/70 + 1/70 = **0,029** |

Le passage B gagne alors qu'il est moyen partout. Cinq questions que la recherche simple réussit sortent du top 5 à cause de cette fusion :

| | Question | Recherche simple | Hybride |
|---|---|---|---|
| q02 | La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ? | 3 | 7 |
| q07 | Comment on met la PV-18 en marche arrière pour desserrer une vis ? | 1 | 11 |
| q21 | jai recu le colis tout abimé hier, je fai quoi ?? | 1 | 7 |
| q26 | la pv18 a combien de vitese ? | 5 | 11 |
| q44 | Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ? | 1 | 11 |

Dans l'autre sens, une seule question rentre dans le top 5 : q50, l'échange d'une ponceuse contre une visseuse (10e → 2e).

### "pv18" et "PV-18" ne se trouvent pas
Les clients écrivent "pv18", les fiches "PV-18". Pour PostgreSQL, ce sont deux mots différents. Je comptais sur les mots-clés pour ne plus confondre la PV-18 et la PV-18 Pro : c'est raté. Sur "garantie batterie pv18", la fiche de la Pro reste 1re et la bonne passe de 2e à 4e.

## Résultats

| | Recherche simple | Reformulation + RRF | Hybride + RRF |
|---|---|---|---|
| Réglage, Recall@5 | 39/46 | **41/46** | 35/46 |
| Réglage, MRR | 0,734 | **0,751** | 0,679 |
| Jeu de côté, Recall@5 | **44/46** | 42/46 | **44/46** |
| Jeu de côté, MRR | 0,776 | 0,737 | **0,824** |
| Latence médiane (réglage) | 0,02 s | 1,05 s | 0,04 s |

Les deux jeux ne racontent pas la même histoire. Sur les questions nouvelles, l'hybride trouve autant de réponses que la recherche simple, et il les classe plus haut.

### Pourquoi cet écart ? Je ne sais pas
J'avais une explication toute trouvée : le jeu de côté porte surtout sur les fiches produits, donc les mots exacts y aident plus. Je l'ai vérifiée en séparant les questions de réglage selon l'endroit où se trouve la réponse :

| Réponse attendue dans | Recherche simple | Reformulation + RRF | Hybride + RRF |
|---|---|---|---|
| les règles (CGV, FAQ, guides) | 21/28 | **23/28** | 19/28 |
| les fiches produits | **16/16** | **16/16** | 14/16 |

(Les 2 questions qui manquent acceptent une réponse dans les deux, et tout le monde les réussit.)

L'explication ne tient pas : l'hybride est derrière la recherche simple dans les deux cas, même sur les fiches produits. Son bon score sur le jeu de côté est peut-être de la chance, ou vient d'autre chose. Je ne peux pas aller voir quelles questions font la différence : regarder le détail du jeu de côté, ce serait commencer à régler pour lui.

## Ce que j'en retiens
- Ajouter une recherche n'améliore pas forcément le résultat. Un deuxième avis peut faire perdre le bon.
- Les deux recherches doivent lire la même chose. L'oubli du titre m'a coûté 2 questions, et aucun test ne l'a vu : seule l'éval l'a montré.
- Une explication qui sonne bien n'est pas une preuve. La mienne n'a pas survécu à un simple tri des questions.

## La suite
Donner moins de poids à la recherche par mots dans le RRF, pour garder son aide sans qu'elle fasse perdre les bonnes réponses. Ce sera un profil à part, pour pouvoir comparer avec celui-ci.
