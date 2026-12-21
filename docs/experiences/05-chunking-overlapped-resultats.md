# Découpage à taille fixe avec chevauchement

Suite de [04-chunking-fixe-resultats.md](04-chunking-fixe-resultats.md).

## Le chevauchement

Chaque passage reprend la fin du précédent, pour qu'une règle coupée en deux reste entière dans au moins un passage. La reprise fait **au plus** N % de la taille et commence toujours au début d'un mot.

Exemple avec une taille de 7 et un chevauchement de 3, sur `aaa bbb ccc ddd` :

```
sans : [aaa bbb] [ccc ddd]
avec : [aaa bbb] [bbb ccc] [ccc ddd]
```

Il n'y a pas de reprise quand aucun mot entier ne commence dans la zone, ou quand elle ne ferait que répéter le passage précédent.

## En bref

### Simple (baseline) : total Recall@5 sur 92

| Taille | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 72 | 73 | 73 | 75 |
| 100 | 78 | 74 | 77 | 78 |
| 200 | 76 | 77 | 80 | 77 |
| 500 | 78 | 81 | 78 | 80 |

### Multiquery : total Recall@5 sur 92

| Taille | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 74 | 78 | 76 | 79 |
| 100 | 80 | 82 | 78 | 81 |
| 200 | 78 | 79 | 81 | 82 |
| 500 | 82 | 83 | 83 | 84 |

### Hybride : total Recall@5 sur 92

| Taille | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 71 | 75 | 76 | 72 |
| 100 | 74 | 72 | 72 | 77 |
| 200 | 74 | 74 | 78 | 74 |
| 500 | 76 | 77 | 79 | 78 |

Le découpage par sections fait 83 (simple), 83 (multiquery) et 79 (hybride).

### Effet par rapport à 0 %, sur les 12 combinaisons taille × recherche

| Chevauchement | Écart moyen (questions sur 92) | En hausse | Stables | En baisse |
|---|---|---|---|---|
| 5 % | +1,0 | 9 | 1 | 2 |
| 10 % | +1,5 | 8 | 1 | 3 |
| 20 % | +2,0 | 10 | 2 | 0 |

## Résultats détaillés

### Simple (baseline)

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Simple (baseline) | Fixe 50, 0 % (0 car.) | 32/46 | 0,544 | 0,04 s | 40/46 | 0,730 | 0,03 s | **72/92** | **0,637** | **0,04 s** |
| Simple (baseline) | Fixe 50, 5 % (3 car.) | 34/46 | 0,559 | 0,05 s | 39/46 | 0,723 | 0,05 s | **73/92** | **0,641** | **0,05 s** |
| Simple (baseline) | Fixe 50, 10 % (5 car.) | 35/46 | 0,590 | 0,05 s | 38/46 | 0,772 | 0,05 s | **73/92** | **0,681** | **0,05 s** |
| Simple (baseline) | Fixe 50, 20 % (10 car.) | 35/46 | 0,578 | 0,05 s | 40/46 | 0,723 | 0,05 s | **75/92** | **0,650** | **0,05 s** |
| Simple (baseline) | Fixe 100, 0 % (0 car.) | 36/46 | 0,649 | 0,05 s | 42/46 | 0,769 | 0,03 s | **78/92** | **0,709** | **0,04 s** |
| Simple (baseline) | Fixe 100, 5 % (5 car.) | 34/46 | 0,632 | 0,04 s | 40/46 | 0,731 | 0,03 s | **74/92** | **0,682** | **0,03 s** |
| Simple (baseline) | Fixe 100, 10 % (10 car.) | 36/46 | 0,626 | 0,04 s | 41/46 | 0,746 | 0,03 s | **77/92** | **0,686** | **0,03 s** |
| Simple (baseline) | Fixe 100, 20 % (20 car.) | 35/46 | 0,688 | 0,05 s | 43/46 | 0,770 | 0,03 s | **78/92** | **0,729** | **0,04 s** |
| Simple (baseline) | Fixe 200, 0 % (0 car.) | 35/46 | 0,630 | 0,04 s | 41/46 | 0,669 | 0,03 s | **76/92** | **0,649** | **0,03 s** |
| Simple (baseline) | Fixe 200, 5 % (10 car.) | 36/46 | 0,600 | 0,03 s | 41/46 | 0,724 | 0,03 s | **77/92** | **0,662** | **0,03 s** |
| Simple (baseline) | Fixe 200, 10 % (20 car.) | 37/46 | 0,620 | 0,03 s | 43/46 | 0,771 | 0,03 s | **80/92** | **0,696** | **0,03 s** |
| Simple (baseline) | Fixe 200, 20 % (40 car.) | 36/46 | 0,627 | 0,03 s | 41/46 | 0,751 | 0,04 s | **77/92** | **0,689** | **0,03 s** |
| Simple (baseline) | Fixe 500, 0 % (0 car.) | 36/46 | 0,627 | 0,04 s | 42/46 | 0,765 | 0,03 s | **78/92** | **0,696** | **0,03 s** |
| Simple (baseline) | Fixe 500, 5 % (25 car.) | 37/46 | 0,611 | 0,05 s | 44/46 | 0,749 | 0,05 s | **81/92** | **0,680** | **0,05 s** |
| Simple (baseline) | Fixe 500, 10 % (50 car.) | 35/46 | 0,652 | 0,04 s | 43/46 | 0,784 | 0,04 s | **78/92** | **0,718** | **0,04 s** |
| Simple (baseline) | Fixe 500, 20 % (100 car.) | 37/46 | 0,648 | 0,04 s | 43/46 | 0,772 | 0,04 s | **80/92** | **0,710** | **0,04 s** |
| Simple (baseline) | Complet (sections) | 39/46 | 0,734 | 0,03 s | 44/46 | 0,776 | 0,02 s | **83/92** | **0,755** | **0,03 s** |

### Multiquery

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Multiquery | Fixe 50, 0 % (0 car.) | 34/46 | 0,608 | 0,40 s | 40/46 | 0,694 | 0,47 s | **74/92** | **0,651** | **0,43 s** |
| Multiquery | Fixe 50, 5 % (3 car.) | 38/46 | 0,601 | 0,38 s | 40/46 | 0,694 | 0,47 s | **78/92** | **0,648** | **0,43 s** |
| Multiquery | Fixe 50, 10 % (5 car.) | 35/46 | 0,631 | 0,39 s | 41/46 | 0,755 | 0,48 s | **76/92** | **0,693** | **0,43 s** |
| Multiquery | Fixe 50, 20 % (10 car.) | 39/46 | 0,620 | 0,38 s | 40/46 | 0,680 | 0,48 s | **79/92** | **0,650** | **0,43 s** |
| Multiquery | Fixe 100, 0 % (0 car.) | 39/46 | 0,686 | 0,39 s | 41/46 | 0,754 | 0,46 s | **80/92** | **0,720** | **0,43 s** |
| Multiquery | Fixe 100, 5 % (5 car.) | 40/46 | 0,682 | 0,39 s | 42/46 | 0,715 | 0,47 s | **82/92** | **0,699** | **0,43 s** |
| Multiquery | Fixe 100, 10 % (10 car.) | 39/46 | 0,658 | 0,39 s | 39/46 | 0,742 | 0,46 s | **78/92** | **0,700** | **0,43 s** |
| Multiquery | Fixe 100, 20 % (20 car.) | 39/46 | 0,703 | 0,39 s | 42/46 | 0,744 | 0,46 s | **81/92** | **0,723** | **0,43 s** |
| Multiquery | Fixe 200, 0 % (0 car.) | 38/46 | 0,697 | 0,38 s | 40/46 | 0,642 | 0,46 s | **78/92** | **0,669** | **0,43 s** |
| Multiquery | Fixe 200, 5 % (10 car.) | 39/46 | 0,636 | 0,39 s | 40/46 | 0,702 | 0,46 s | **79/92** | **0,669** | **0,42 s** |
| Multiquery | Fixe 200, 10 % (20 car.) | 39/46 | 0,702 | 0,37 s | 42/46 | 0,765 | 0,47 s | **81/92** | **0,734** | **0,43 s** |
| Multiquery | Fixe 200, 20 % (40 car.) | 40/46 | 0,646 | 0,39 s | 42/46 | 0,752 | 0,48 s | **82/92** | **0,699** | **0,42 s** |
| Multiquery | Fixe 500, 0 % (0 car.) | 41/46 | 0,676 | 0,39 s | 41/46 | 0,712 | 0,47 s | **82/92** | **0,694** | **0,43 s** |
| Multiquery | Fixe 500, 5 % (25 car.) | 40/46 | 0,655 | 0,40 s | 43/46 | 0,690 | 0,48 s | **83/92** | **0,673** | **0,44 s** |
| Multiquery | Fixe 500, 10 % (50 car.) | 40/46 | 0,675 | 0,40 s | 43/46 | 0,741 | 0,48 s | **83/92** | **0,708** | **0,44 s** |
| Multiquery | Fixe 500, 20 % (100 car.) | 40/46 | 0,691 | 0,40 s | 44/46 | 0,718 | 0,48 s | **84/92** | **0,704** | **0,44 s** |
| Multiquery | Complet (sections) | 41/46 | 0,760 | 0,41 s | 42/46 | 0,737 | 0,48 s | **83/92** | **0,748** | **0,45 s** |

### Hybride

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Hybride | Fixe 50, 0 % (0 car.) | 32/46 | 0,570 | 0,07 s | 39/46 | 0,736 | 0,07 s | **71/92** | **0,653** | **0,07 s** |
| Hybride | Fixe 50, 5 % (3 car.) | 33/46 | 0,570 | 0,07 s | 42/46 | 0,753 | 0,07 s | **75/92** | **0,662** | **0,07 s** |
| Hybride | Fixe 50, 10 % (5 car.) | 35/46 | 0,556 | 0,07 s | 41/46 | 0,738 | 0,08 s | **76/92** | **0,647** | **0,07 s** |
| Hybride | Fixe 50, 20 % (10 car.) | 32/46 | 0,624 | 0,07 s | 40/46 | 0,761 | 0,08 s | **72/92** | **0,692** | **0,08 s** |
| Hybride | Fixe 100, 0 % (0 car.) | 34/46 | 0,563 | 0,06 s | 40/46 | 0,708 | 0,06 s | **74/92** | **0,635** | **0,06 s** |
| Hybride | Fixe 100, 5 % (5 car.) | 32/46 | 0,498 | 0,06 s | 40/46 | 0,741 | 0,06 s | **72/92** | **0,620** | **0,06 s** |
| Hybride | Fixe 100, 10 % (10 car.) | 33/46 | 0,621 | 0,06 s | 39/46 | 0,771 | 0,06 s | **72/92** | **0,696** | **0,06 s** |
| Hybride | Fixe 100, 20 % (20 car.) | 36/46 | 0,598 | 0,06 s | 41/46 | 0,773 | 0,06 s | **77/92** | **0,686** | **0,06 s** |
| Hybride | Fixe 200, 0 % (0 car.) | 32/46 | 0,592 | 0,05 s | 42/46 | 0,670 | 0,05 s | **74/92** | **0,631** | **0,05 s** |
| Hybride | Fixe 200, 5 % (10 car.) | 35/46 | 0,557 | 0,05 s | 39/46 | 0,676 | 0,05 s | **74/92** | **0,616** | **0,05 s** |
| Hybride | Fixe 200, 10 % (20 car.) | 36/46 | 0,601 | 0,05 s | 42/46 | 0,776 | 0,06 s | **78/92** | **0,688** | **0,05 s** |
| Hybride | Fixe 200, 20 % (40 car.) | 33/46 | 0,564 | 0,06 s | 41/46 | 0,772 | 0,06 s | **74/92** | **0,668** | **0,06 s** |
| Hybride | Fixe 500, 0 % (0 car.) | 33/46 | 0,544 | 0,05 s | 43/46 | 0,761 | 0,06 s | **76/92** | **0,652** | **0,05 s** |
| Hybride | Fixe 500, 5 % (25 car.) | 33/46 | 0,527 | 0,05 s | 44/46 | 0,730 | 0,06 s | **77/92** | **0,629** | **0,06 s** |
| Hybride | Fixe 500, 10 % (50 car.) | 35/46 | 0,600 | 0,06 s | 44/46 | 0,769 | 0,06 s | **79/92** | **0,684** | **0,06 s** |
| Hybride | Fixe 500, 20 % (100 car.) | 35/46 | 0,588 | 0,06 s | 43/46 | 0,806 | 0,06 s | **78/92** | **0,697** | **0,06 s** |
| Hybride | Complet (sections) | 35/46 | 0,679 | 0,04 s | 44/46 | 0,824 | 0,05 s | **79/92** | **0,751** | **0,05 s** |

### Nombre de passages

| Taille | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 841 | 866 | 885 | 995 |
| 100 | 416 | 425 | 446 | 499 |
| 200 | 210 | 217 | 229 | 257 |
| 500 | 89 | 93 | 96 | 105 |

## Ce qu'on en retient

- **Le chevauchement aide un peu, et surtout à 20 %** : aucune des 12 combinaisons ne baisse, pour environ 2 questions gagnées en moyenne sur 92.
- **À 5 % et 10 %, c'est irrégulier** : à 100 caractères, plusieurs combinaisons font moins bien qu'à 0 %.
- **Le gain reste dans le bruit** : à 50 caractères, 5 % ne reprend que 3 caractères et ajoute 25 passages, mais la multiquery gagne 4 questions. Un écart de 1 à 4 questions peut donc venir d'un simple déplacement des coupes.
- **Le meilleur essai dépasse les sections d'une seule question** : 500 caractères, 20 %, multiquery fait 84/92 contre 83/92. C'est trop peu pour dire qu'il est meilleur.
- **Le prix** : à 20 %, il y a environ 20 % de passages en plus à vectoriser.

## Limites de la mesure

- Les mêmes que dans la mesure sans chevauchement : la règle de notation des passages sans titre est un choix, et les gros passages apportent plus de texte dans les 5 premiers.
- **Doublons** : deux passages voisins partagent du texte et peuvent occuper deux des 5 places. La mesure ne les compte pas.
- **Le jeu de test a maintenant servi à comparer plus de 50 combinaisons** : retenir la meilleure d'après ces chiffres reviendrait à la choisir sur l'examen.
- **Conditions** : PC (RX 7700), 20 résultats demandés par recherche, `embeddinggemma:300m`, `qwen3:8b`. Copie de l'application et base à part. Les lignes à 0 % redonnent exactement les chiffres de la première mesure.
