## Approche
Faire deux recherches dans la DB vectorielle :
- une avec la question "raw" de l'utilisateur
- une avec la question reformulée par le LLM, pour la standardiser et la préciser

On fusionne ensuite les deux listes de résultats avec un RRF : un passage qui ressort dans les deux recherches remonte en tête.

## Pourquoi
En testant mon RAG, je me suis rendu compte que quand le client parle d'un produit, la recherche ramène la fiche produit, même quand la réponse est dans les CGV.
Le sujet de la question (la perceuse) prend le dessus sur ce que le client demande vraiment (produit défectueux, garantie...).

Exemple d'une question dont la réponse est dans la fiche produit, bien traitée :
Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
Top résultats OK :
1. 0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
2. 0.481  fiche-perceuse-visseuse-pv18 > Batteries et charge
3. 0.572  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
4. 0.591  fiche-perceuse-visseuse-pv18 > Contenu du coffret
5. 0.608  fiche-perceuse-visseuse-pv18 > Consignes de sécurité

Exemple d'une question dont la réponse est dans les CGV :
Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
Attendu : cgv > Article 8 – Produit défectueux (seulement 9e)
Top résultats dans les choux :
1. 0.644  fiche-perceuse-visseuse-pv18 > Présentation
2. 0.655  fiche-perceuse-visseuse-pv18 > Contenu du coffret
3. 0.663  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
4. 0.680  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
5. 0.684  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation

La recherche voit "perceuse" et ressort toute la doc de la perceuse. Elle ne voit pas que le client parle d'un produit défectueux.
L'idée, c'est que le LLM reformule avec les mots des CGV ("produit défectueux à la livraison") pour aller chercher le bon article.
On garde quand même la question d'origine, au cas où le LLM reformulerait mal.

## Retour d'expérience : le prompt de reformulation
J'ai testé plusieurs prompts sur les 10 questions de l'éval, avec qwen3:8b (temperature 0, seed 42, sans mode réflexion).
Chaque reformulation a une note /10, donnée à l'œil :
- elle garde le sens et les faits (produit, durées, montants) ;
- elle utilise les mots des documents ;
- elle n'invente rien et ne répond pas à la question.

C'est une note de reformulation, pas de recherche. Seule l'éval avec le RRF dira si la recherche s'améliore vraiment.

Je montre les 5 mêmes questions pour chaque prompt. La moyenne est calculée sur les 10.

### Prompt 1 : mon premier essai, pire que la question d'origine (moyenne 4,6/10) !!!
```
Tu reformules des questions de clients pour une recherche dans des CGV ou dans une fiche produit.
Je souhaite que tu reformules la question du client. Utilise des termes simples.
Explicite si l'objet est défectueux ou fonctionnel.
Ne réponds pas à la question.
Renvoie uniquement la question reformulée.
```

| | Question | Reformulation | Note |
|---|---|---|---|
| q01 | On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ? | La veste n'est pas défectueuse, mais elle ne nous sert pas. Pouvez-vous nous rembourser ? | 2 |
| q03 | La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ? | La perceuse que j'ai reçue hier ne fonctionne pas du tout. Que faites-vous ? | 3 |
| q05 | Notre perceuse a lâché après 8 mois d'utilisation, on est couverts ? | Notre perceuse a eu un dysfonctionnement après 8 mois d'utilisation, sommes-nous couverts ? | 4 |
| q07 | Comment on met la perceuse en marche arrière pour desserrer une vis ? | Comment débrancher la perceuse pour desserrer une vis ? | 0 |
| q10 | On peut régler en trois fois sans frais ? | Est-ce que le paiement peut être effectué en trois fois sans frais ? | 7 |

Ce prompt fait pire que de ne rien faire :
- "Termes simples", c'est l'inverse de ce qu'il faut. La recherche a besoin des mots des CGV, pas de mots simples. q03 passe de "ne démarre pas" à "ne fonctionne pas" : toujours pas de "produit défectueux", donc la recherche reste collée à la fiche perceuse.
- "Explicite si l'objet est défectueux" était taillé pour q03, et ça casse q01. Le LLM écrit "la veste n'est pas défectueuse", et le mot "défectueuse" attire l'article sur les produits défectueux alors qu'on cherche la rétractation. Un embedding ne comprend pas la négation.
- q07 change complètement de sens : "marche arrière" devient "débrancher".

### Prompt 2 : on donne le vocabulaire des documents (moyenne 7,3/10)
```
Tu prépares la question d'un client pour une recherche dans la documentation d'un site e-commerce : les conditions générales de vente (CGV) et les fiches produits.

Réécris la question avec le vocabulaire de ces documents. Nomme la situation du client par le terme qu'emploierait un service client ou un juriste, par exemple : produit défectueux, panne, droit de rétractation, remboursement, retour, échange de taille, garantie commerciale, garantie légale, frais de livraison, moyens de paiement, utilisation du produit.

Règles :
- Garde tous les faits de la question : le produit, les durées, les dates, les montants, les tailles.
- N'ajoute aucun fait absent de la question. N'écris jamais ce que la situation n'est pas.
- Ne réponds pas à la question.
- Renvoie une seule phrase : la question réécrite, sans guillemets ni explication.
```

| | Reformulation | Note |
|---|---|---|
| q01 | Droit de rétractation après un mois depuis la réception du produit. | 7 |
| q03 | Produit défectueux livré hier ne démarre pas du tout, quelles sont les modalités de retour et de remboursement ? | 6 |
| q05 | Produit défectueux après 8 mois d'utilisation, est-ce que la garantie commerciale couvre ce défaut ? | 4 |
| q07 | Utilisation du produit : comment activer la fonction marche arrière sur une perceuse pour desserrer une vis ? | 9 |
| q10 | Moyens de paiement permettant un règlement en trois fois sans frais ? | 9 |

Gros progrès : les questions parlent enfin le langage des CGV. Mais deux défauts :
- Il perd le nom du produit : "perceuse" disparaît de q03 et "veste" de q01.
- Sur q05, il choisit "garantie commerciale" alors que la bonne réponse est la garantie légale. Choisir la garantie, c'est déjà répondre.

### Prompt 3 : "cite-les tous" (moyenne 7,2/10)
Même prompt, avec en plus : "Si plusieurs de ces termes peuvent s'appliquer, cite-les tous au lieu d'en choisir un."

| | Reformulation | Note |
|---|---|---|
| q01 | Droit de rétractation, remboursement, retour, utilisation du produit. | 4 |
| q03 | Produit défectueux, garantie légale, remboursement, retour, non fonctionnement, livraison hier, perceuse. | 4 |
| q05 | Produit défectueux, garantie commerciale, garantie légale, remboursement, retour, durée de 8 mois, utilisation du produit, perceuse | 4 |
| q07 | Utilisation du produit : comment activer la fonction marche arrière de la perceuse pour desserrer une vis ? | 9 |
| q10 | Paiement en trois fois sans frais ? | 9 |

Fausse bonne idée : il ne choisit plus, mais il crache des listes de 7 ou 8 mots-clés. Une liste comme ça noie le vecteur : il ressemble à tout et à rien.

### Prompt 4 : deux termes max, une vraie question (moyenne 7,6/10), retenu
```
Tu prépares la question d'un client pour une recherche dans la documentation d'un site e-commerce : les conditions générales de vente (CGV) et les fiches produits.

Réécris la question avec le vocabulaire de ces documents. Nomme la situation du client par le terme qu'emploierait un service client ou un juriste, par exemple : produit défectueux, panne, droit de rétractation, remboursement, retour, échange de taille, garantie commerciale, garantie légale, frais de livraison, moyens de paiement, utilisation du produit.
Si deux de ces termes peuvent s'appliquer, cite les deux plutôt que d'en choisir un. Jamais plus de deux.

Règles :
- Garde tous les faits de la question : le nom du produit, les durées, les dates, les montants, les tailles.
- N'ajoute aucun fait absent de la question. N'écris jamais ce que la situation n'est pas.
- Ne réponds pas à la question.
- Écris une vraie question en une phrase, pas une liste de mots-clés. Renvoie-la seule, sans guillemets ni explication.
```

| | Reformulation | Note |
|---|---|---|
| q01 | Droit de rétractation sur une veste achetée il y a un mois ? | 9 |
| q03 | Produit défectueux : que faire en cas de non fonctionnement de la perceuse livrée hier ? | 9 |
| q05 | Garantie légale ou garantie commerciale sur une perceuse qui a lâché après 8 mois d'utilisation ? | 9 |
| q07 | Comment activer la fonction de marche arrière sur la perceuse pour desserrer une vis ? | 9 |
| q10 | Moyens de paiement et remboursement. | 3 |

Les 3 questions ratées par la recherche (q01, q03, q05) sont maintenant bien reformulées, et q07 garde son sens.
Il reste deux ratés :
- q10 perd le "trois fois sans frais" et invente un "remboursement".
- q08 ("je peux acheter en tant que particulier ?") ajoute des sujets que le client n'a pas évoqués : rétractation, moyens de paiement.

Je n'ai pas cherché à les corriger : chaque règle ajoutée faisait reculer une autre question. C'est justement pour ces cas qu'on garde la recherche avec la question d'origine.

### Prompt 5 : résumer la demande en un titre (moyenne 6,2/10)
```
Tu dois traiter des demandes client. Trouve un titre pour résumer la demande du client présentée. Sois généraliste. Exemple : Le produit xxx ne fonctionne pas, Le produit xxx est cassé, Le vêtement xxx est trop petit, le client veut une info sur le produit xxx
Renvoie uniquement le titre, sans « Titre : » ni mise en forme.
```
La dernière ligne a été ajoutée après un premier essai. Sans elle, Qwen renvoyait `Titre : **…**`, et ce bruit serait parti dans l'embedding.

| | Question | Reformulation | Note |
|---|---|---|---|
| q01 | On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ? | Demande de remboursement pour une veste non utilisée | 6 |
| q03 | La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ? | La perceuse ne démarre pas | 4 |
| q04 | La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ? | Problème de batterie sur le PV-18 | 4 |
| q05 | Notre perceuse a lâché après 8 mois d'utilisation, on est couverts ? | Perceuse défectueuse après 8 mois d'utilisation | 5 |
| q07 | Comment on met la perceuse en marche arrière pour desserrer une vis ? | Utilisation de la perceuse en marche arrière pour desserrer une vis | 9 |
| q10 | On peut régler en trois fois sans frais ? | Paiement en trois fois sans frais | 8 |

Ce qui marche :
- C'est court et propre, et il n'invente rien : q07 et q10 sont très bien, et q08 n'ajoute plus de sujets.
- Le format titre est une bonne intuition, parce que les passages sont indexés avec leur titre (`title: cgv > Article 8 – Produit défectueux | text: …`). Une requête qui ressemble à un titre peut donc s'en rapprocher.

Ce qui ne marche pas : le titre résume ce qui est arrivé, pas ce que le client demande. Or c'est la demande qui mène au bon article des CGV.
- Sur q04, "c'est garanti ?" disparaît : il ne reste que "problème de batterie", qui renvoie vers la doc technique.
- Sur q05, "on est couverts ?" disparaît aussi : il reste "défectueuse", mais plus "garantie".
- Sur q03, "ne démarre pas" reste tel quel : il n'y a ni "produit défectueux" ni "livrée hier", alors que c'est la livraison récente qui pointe vers l'article 8.

"Sois généraliste" pousse dans ce sens : le LLM enlève les détails, et la question du client part avec.

Piste, pas encore testée : garder le format titre, mais en deux parties, la situation puis la demande, avec les mots des CGV. Par exemple : "Perceuse défectueuse après 8 mois : garantie légale ou commerciale".

### Ce que j'en retiens
- Le prompt doit donner au LLM le vocabulaire des documents, pas lui demander de simplifier.
- Ne pas écrire le prompt pour faire passer une question précise de l'éval. Ça casse les autres, et ça ne marchera pas sur les vraies questions des clients.
- Chaque règle du prompt 4 vient d'un raté observé sur un essai précédent.
- Une reformulation doit garder ce que le client demande (garantie, remboursement...), pas seulement ce qui lui est arrivé : c'est la demande qui mène au bon article.
- Temps de reformulation : 0,7 à 2,2 s par question une fois le modèle chargé, 6 s au premier appel (chargement de qwen3 en mémoire).

## Résultats
Avant : Recall@5 = 5/8 (62 %), ratées q01, q03, q05
Après (prompt 4 + RRF, 20 candidats par recherche) : Recall@5 = 7/8 (87 %), ratée q05

| | Avant | Après | |
|---|---|---|---|
| q01 rétractation veste | rang 7 | rang 4 | récupérée |
| q02 échange de taille | rang 2 | rang 1 | |
| q03 perceuse qui ne démarre pas | rang 9 | rang 1 | récupérée |
| q04 garantie batterie | rang 1 | rang 1 | |
| q05 garantie légale | rang 15 | rang 7 | mieux, mais toujours hors top 5 |
| q06 frais de port | rang 1 | rang 1 | |
| q07 marche arrière | rang 1 | rang 1 | |
| q08 achat en tant que particulier | rang 1 | rang 3 | recule, mais reste dans le top 5 |

Ce qu'on voit :
- La question qui nous a lancés sur cette piste (q03) passe de 9e à 1re : la reformulation "produit défectueux" va chercher l'article 8.
- q08 recule parce que la reformulation y ajoute "rétractation et moyens de paiement", des sujets que le client n'a pas évoqués. La recherche avec la question d'origine le garde quand même dans le top 5 : c'est le filet de sécurité qui joue son rôle.
- q05 remonte de 15e à 7e, mais pas assez. Pour trouver la garantie légale, il faut comprendre que 8 mois, c'est au-delà des 6 mois de la garantie commerciale. C'est un raisonnement, pas une question de vocabulaire, et la reformulation seule ne suffit pas.

Lire le rapport d'éval : la liste est maintenant triée par score RRF, plus par distance. Un passage peut avoir la meilleure distance et un score plus bas, s'il n'est bien classé que dans une des deux recherches. Exemple sur q01 : l'article 7.1 a la meilleure distance (0.440) mais seulement le 4e score.

Coût : un appel à qwen3 par recherche, soit 0,7 à 2,2 s de plus une fois le modèle chargé.

Détail complet : `backend/results/actual.md`.