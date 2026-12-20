# Découpage à taille fixe contre découpage par sections

## Le découpage à taille fixe

On coupe le texte tous les N caractères au plus, sans regarder sa structure. Si la coupe tombe au milieu d'un mot, on recule au dernier espace (un mot plus long que N est coupé net). Les lignes de titre (`#`, `##`) sont retirées du texte.

Exemple avec N = 10 : `Livraison sous 5 jours.` devient `Livraison` | `sous 5` | `jours.`

Il n'y a pas encore de chevauchement (*overlap*) : un passage ne reprend rien du précédent.

On le compare au découpage **complet**, celui de l'application : un passage par section Markdown, avec le fil des titres ajouté au moment de la vectorisation.

## Ce qu'on attendait

Au départ, on pense que la taille fixe va mieux marcher, mais que la taille choisie va beaucoup influencer le résultat :

- **trop petit, c'est le chaos** : il y a tellement de passages que la recherche n'arrive pas à trouver les bons ;
- **trop gros**, on se rapproche petit à petit du résultat du découpage complet.

## Résultats

- **Recall@5** : nombre de questions dont les passages attendus sont dans les 5 premiers résultats.
- **MRR** (*Mean Reciprocal Rank*) : moyenne de 1 / rang du bon passage. Plus c'est proche de 1, mieux il est classé.
- **Réglage** et **test** : les deux jeux de 50 questions, dont 46 ont une réponse dans les documents. Le **total** porte sur les 92.

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Simple (baseline) | Fixe 50 | 32/46 | 0,544 | 0,04 s | 40/46 | 0,730 | 0,03 s | **72/92** | **0,637** | **0,03 s** |
| Simple (baseline) | Fixe 100 | 36/46 | 0,649 | 0,02 s | 42/46 | 0,769 | 0,02 s | **78/92** | **0,709** | **0,02 s** |
| Simple (baseline) | Fixe 200 | 35/46 | 0,630 | 0,03 s | 41/46 | 0,669 | 0,02 s | **76/92** | **0,649** | **0,03 s** |
| Simple (baseline) | Fixe 500 | 36/46 | 0,627 | 0,04 s | 42/46 | 0,765 | 0,03 s | **78/92** | **0,696** | **0,03 s** |
| Simple (baseline) | Complet (sections) | 39/46 | 0,734 | 0,03 s | 44/46 | 0,776 | 0,02 s | **83/92** | **0,755** | **0,03 s** |

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Multiquery | Fixe 50 | 34/46 | 0,608 | 0,39 s | 40/46 | 0,694 | 0,47 s | **74/92** | **0,651** | **0,43 s** |
| Multiquery | Fixe 100 | 39/46 | 0,686 | 0,39 s | 41/46 | 0,754 | 0,46 s | **80/92** | **0,720** | **0,43 s** |
| Multiquery | Fixe 200 | 38/46 | 0,697 | 0,39 s | 40/46 | 0,642 | 0,47 s | **78/92** | **0,669** | **0,43 s** |
| Multiquery | Fixe 500 | 41/46 | 0,676 | 0,41 s | 41/46 | 0,712 | 0,48 s | **82/92** | **0,694** | **0,45 s** |
| Multiquery | Complet (sections) | 41/46 | 0,760 | 0,41 s | 42/46 | 0,737 | 0,48 s | **83/92** | **0,748** | **0,45 s** |

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Hybride | Fixe 50 | 32/46 | 0,570 | 0,06 s | 39/46 | 0,736 | 0,07 s | **71/92** | **0,653** | **0,07 s** |
| Hybride | Fixe 100 | 34/46 | 0,563 | 0,06 s | 40/46 | 0,708 | 0,05 s | **74/92** | **0,635** | **0,05 s** |
| Hybride | Fixe 200 | 32/46 | 0,592 | 0,04 s | 42/46 | 0,670 | 0,05 s | **74/92** | **0,631** | **0,05 s** |
| Hybride | Fixe 500 | 33/46 | 0,544 | 0,04 s | 43/46 | 0,761 | 0,05 s | **76/92** | **0,652** | **0,05 s** |
| Hybride | Complet (sections) | 35/46 | 0,679 | 0,04 s | 44/46 | 0,824 | 0,05 s | **79/92** | **0,751** | **0,05 s** |

| Découpage | Fixe 50 | Fixe 100 | Fixe 200 | Fixe 500 | Complet |
|---|---|---|---|---|---|
| Nombre de passages | 841 | 416 | 210 | 89 | 184 |

## Ce qu'on en retient

- **L'attente principale n'est pas confirmée** : aucune taille fixe ne dépasse le découpage complet au total. Le meilleur essai, 500 caractères avec multiquery, fait 82/92 contre 83/92.
- **Trop petit fait bien le plus mal** : à 50 caractères, on tombe entre 71 et 74 sur 92.
- **« Plus gros se rapproche du complet » ne se voit qu'en partie** : c'est net en multiquery (74 à 50, 82 à 500), pas en recherche simple (78 à 100 comme à 500). Et au-delà d'une certaine taille, un passage fixe dépasse une section : on irait alors vers « un document entier = un passage », qui n'a pas été mesuré.
- **La progression n'est pas régulière** : en recherche simple, 100 caractères (78) fait mieux que 200 (76), et 500 fait comme 100 (78). Sur 92 questions, un écart d'une ou deux questions ne permet pas de conclure.
- **L'hybride profite moins à la taille fixe** : de 100 à 500 caractères, il reste derrière la recherche simple au total.
- **La latence dépend de la recherche, pas du découpage** : la multiquery coûte environ 0,4 à 0,5 s, parce qu'elle appelle le LLM.

## Limites de la mesure

- **Notation des passages à taille fixe** : ils n'ont pas de titre de section. Un passage compte pour une section s'il en contient au moins la moitié, ou si au moins la moitié du passage vient d'elle. Une autre règle donnerait d'autres chiffres.
- **Les gros passages sont avantagés** : 5 passages de 500 caractères apportent beaucoup plus de texte que 5 sections (longueur médiane d'environ 190 caractères).
- **« Trop de passages »** n'est qu'une explication possible pour les 50 caractères : un passage aussi court dit aussi trop peu pour être reconnu. La mesure ne sépare pas les deux.
- **Documents courts et bien structurés** : le résultat pourrait changer sur des documents longs ou mal découpés.
- **Le jeu de test a servi à comparer 15 combinaisons** : il n'est plus un examen neutre pour en choisir une.
- **Conditions** : PC (RX 7700), 20 résultats demandés par recherche, `embeddinggemma:300m`, `qwen3:8b`. Mesure faite sur une copie de l'application et une base à part.
