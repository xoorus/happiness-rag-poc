# Sections avec taille maximale et chevauchement

Suite de [06-chunking-section-with-max-size.md](06-chunking-section-with-max-size.md).

## Le principe

On reprend « section + taille max », et on ajoute le chevauchement de la taille fixe entre les morceaux d'une même section. Le chevauchement est exprimé en part de la taille maximale (5, 10 et 20 %). Il ne traverse jamais une limite de section.

Exemple avec N = 7 et un chevauchement de 3, sur deux sections `## A` (`aaa bbb ccc`) et `## B` (`ddd`) :

```
sans chevauchement : [A : aaa bbb] [A : ccc]     [B : ddd]
avec chevauchement : [A : aaa bbb] [A : bbb ccc] [B : ddd]
```

## En bref

### Simple (baseline) : total Recall@5 sur 92

| Taille max | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 80 | 78 | 78 | 77 |
| 100 | 80 | 78 | 78 | 77 |
| 200 | 84 | 83 | 81 | 82 |
| 500 | 83 | 83 | 83 | 83 |

Découpage par sections sans limite : **83**.

### Multiquery : total Recall@5 sur 92

| Taille max | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 83 | 83 | 83 | 82 |
| 100 | 83 | 83 | 83 | 84 |
| 200 | 83 | 83 | 85 | 84 |
| 500 | 83 | 83 | 83 | 83 |

Découpage par sections sans limite : **83**.

### Hybride : total Recall@5 sur 92

| Taille max | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 75 | 74 | 75 | 74 |
| 100 | 76 | 77 | 75 | 76 |
| 200 | 78 | 77 | 77 | 78 |
| 500 | 80 | 80 | 80 | 80 |

Découpage par sections sans limite : **79**.

### Écart avec 0 % de chevauchement, sur les 12 combinaisons taille × recherche

| Chevauchement | Écart moyen (questions sur 92) | En hausse | Égal | En baisse |
|---|---|---|---|---|
| 5 % | -0,5 | 1 | 6 | 5 |
| 10 % | -0,6 | 1 | 6 | 5 |
| 20 % | -0,7 | 2 | 5 | 5 |

## Résultats détaillés

### Simple (baseline)

| Taille max | Chevauchement | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| 50 | 0 % | 37/46 | 0,667 | 0,04 s | 43/46 | 0,743 | 0,05 s | **80/92** | **0,705** | **0,05 s** |
| 50 | 5 % | 35/46 | 0,677 | 0,04 s | 43/46 | 0,746 | 0,04 s | **78/92** | **0,712** | **0,04 s** |
| 50 | 10 % | 35/46 | 0,660 | 0,03 s | 43/46 | 0,750 | 0,03 s | **78/92** | **0,705** | **0,03 s** |
| 50 | 20 % | 36/46 | 0,665 | 0,05 s | 41/46 | 0,740 | 0,04 s | **77/92** | **0,702** | **0,04 s** |
| 100 | 0 % | 38/46 | 0,701 | 0,05 s | 42/46 | 0,780 | 0,04 s | **80/92** | **0,740** | **0,04 s** |
| 100 | 5 % | 37/46 | 0,687 | 0,04 s | 41/46 | 0,774 | 0,04 s | **78/92** | **0,730** | **0,04 s** |
| 100 | 10 % | 37/46 | 0,720 | 0,04 s | 41/46 | 0,769 | 0,04 s | **78/92** | **0,745** | **0,04 s** |
| 100 | 20 % | 38/46 | 0,717 | 0,04 s | 39/46 | 0,752 | 0,04 s | **77/92** | **0,734** | **0,04 s** |
| 200 | 0 % | 39/46 | 0,740 | 0,04 s | 45/46 | 0,773 | 0,03 s | **84/92** | **0,756** | **0,04 s** |
| 200 | 5 % | 38/46 | 0,737 | 0,04 s | 45/46 | 0,770 | 0,04 s | **83/92** | **0,754** | **0,04 s** |
| 200 | 10 % | 37/46 | 0,754 | 0,04 s | 44/46 | 0,770 | 0,04 s | **81/92** | **0,762** | **0,04 s** |
| 200 | 20 % | 38/46 | 0,767 | 0,04 s | 44/46 | 0,770 | 0,03 s | **82/92** | **0,768** | **0,04 s** |
| 500 | 0 % | 39/46 | 0,734 | 0,03 s | 44/46 | 0,774 | 0,02 s | **83/92** | **0,754** | **0,02 s** |
| 500 | 5 % | 39/46 | 0,734 | 0,02 s | 44/46 | 0,774 | 0,02 s | **83/92** | **0,754** | **0,02 s** |
| 500 | 10 % | 39/46 | 0,734 | 0,02 s | 44/46 | 0,774 | 0,02 s | **83/92** | **0,754** | **0,02 s** |
| 500 | 20 % | 39/46 | 0,734 | 0,02 s | 44/46 | 0,774 | 0,02 s | **83/92** | **0,754** | **0,02 s** |

### Multiquery

| Taille max | Chevauchement | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| 50 | 0 % | 41/46 | 0,747 | 0,40 s | 42/46 | 0,731 | 0,55 s | **83/92** | **0,739** | **0,47 s** |
| 50 | 5 % | 40/46 | 0,703 | 3,39 s | 43/46 | 0,734 | 4,26 s | **83/92** | **0,719** | **3,86 s** |
| 50 | 10 % | 40/46 | 0,704 | 3,94 s | 43/46 | 0,729 | 0,90 s | **83/92** | **0,716** | **3,73 s** |
| 50 | 20 % | 41/46 | 0,727 | 0,38 s | 41/46 | 0,751 | 0,47 s | **82/92** | **0,739** | **0,43 s** |
| 100 | 0 % | 41/46 | 0,743 | 0,39 s | 42/46 | 0,762 | 0,48 s | **83/92** | **0,753** | **0,42 s** |
| 100 | 5 % | 42/46 | 0,736 | 0,39 s | 41/46 | 0,773 | 0,47 s | **83/92** | **0,754** | **0,43 s** |
| 100 | 10 % | 41/46 | 0,748 | 0,39 s | 42/46 | 0,772 | 0,47 s | **83/92** | **0,760** | **0,43 s** |
| 100 | 20 % | 42/46 | 0,793 | 0,39 s | 42/46 | 0,762 | 0,47 s | **84/92** | **0,778** | **0,43 s** |
| 200 | 0 % | 40/46 | 0,769 | 0,39 s | 43/46 | 0,757 | 0,46 s | **83/92** | **0,763** | **0,42 s** |
| 200 | 5 % | 41/46 | 0,761 | 0,39 s | 42/46 | 0,755 | 0,48 s | **83/92** | **0,758** | **0,43 s** |
| 200 | 10 % | 42/46 | 0,801 | 0,39 s | 43/46 | 0,752 | 0,47 s | **85/92** | **0,777** | **0,42 s** |
| 200 | 20 % | 41/46 | 0,807 | 0,39 s | 43/46 | 0,764 | 0,48 s | **84/92** | **0,786** | **0,42 s** |
| 500 | 0 % | 41/46 | 0,759 | 0,39 s | 42/46 | 0,740 | 0,47 s | **83/92** | **0,750** | **0,41 s** |
| 500 | 5 % | 41/46 | 0,759 | 0,38 s | 42/46 | 0,736 | 0,46 s | **83/92** | **0,748** | **0,42 s** |
| 500 | 10 % | 41/46 | 0,748 | 0,37 s | 42/46 | 0,736 | 0,47 s | **83/92** | **0,742** | **0,42 s** |
| 500 | 20 % | 41/46 | 0,748 | 0,39 s | 42/46 | 0,736 | 0,48 s | **83/92** | **0,742** | **0,45 s** |

### Hybride

| Taille max | Chevauchement | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| 50 | 0 % | 35/46 | 0,654 | 0,07 s | 40/46 | 0,789 | 0,08 s | **75/92** | **0,721** | **0,08 s** |
| 50 | 5 % | 34/46 | 0,614 | 0,08 s | 40/46 | 0,793 | 0,09 s | **74/92** | **0,704** | **0,08 s** |
| 50 | 10 % | 35/46 | 0,625 | 0,07 s | 40/46 | 0,776 | 0,08 s | **75/92** | **0,700** | **0,08 s** |
| 50 | 20 % | 35/46 | 0,694 | 0,08 s | 39/46 | 0,734 | 0,08 s | **74/92** | **0,714** | **0,08 s** |
| 100 | 0 % | 36/46 | 0,666 | 0,06 s | 40/46 | 0,783 | 0,06 s | **76/92** | **0,724** | **0,06 s** |
| 100 | 5 % | 36/46 | 0,671 | 0,06 s | 41/46 | 0,781 | 0,07 s | **77/92** | **0,726** | **0,06 s** |
| 100 | 10 % | 35/46 | 0,688 | 0,06 s | 40/46 | 0,756 | 0,07 s | **75/92** | **0,722** | **0,06 s** |
| 100 | 20 % | 35/46 | 0,684 | 0,06 s | 41/46 | 0,773 | 0,07 s | **76/92** | **0,729** | **0,07 s** |
| 200 | 0 % | 35/46 | 0,684 | 0,06 s | 43/46 | 0,822 | 0,06 s | **78/92** | **0,753** | **0,06 s** |
| 200 | 5 % | 35/46 | 0,673 | 0,06 s | 42/46 | 0,811 | 0,06 s | **77/92** | **0,742** | **0,06 s** |
| 200 | 10 % | 35/46 | 0,671 | 0,05 s | 42/46 | 0,791 | 0,06 s | **77/92** | **0,731** | **0,06 s** |
| 200 | 20 % | 36/46 | 0,684 | 0,06 s | 42/46 | 0,789 | 0,06 s | **78/92** | **0,736** | **0,06 s** |
| 500 | 0 % | 36/46 | 0,683 | 0,05 s | 44/46 | 0,824 | 0,05 s | **80/92** | **0,753** | **0,05 s** |
| 500 | 5 % | 36/46 | 0,697 | 0,04 s | 44/46 | 0,824 | 0,05 s | **80/92** | **0,760** | **0,04 s** |
| 500 | 10 % | 36/46 | 0,697 | 0,04 s | 44/46 | 0,824 | 0,05 s | **80/92** | **0,760** | **0,04 s** |
| 500 | 20 % | 36/46 | 0,697 | 0,05 s | 44/46 | 0,824 | 0,05 s | **80/92** | **0,760** | **0,05 s** |

### Nombre de passages

| Taille max | 0 % | 5 % | 10 % | 20 % |
|---|---|---|---|---|
| 50 | 903 | 927 | 941 | 1029 |
| 100 | 489 | 495 | 501 | 533 |
| 200 | 279 | 280 | 281 | 282 |
| 500 | 186 | 186 | 186 | 186 |

## Ce qu'on en retient

- **Le chevauchement n'apporte rien aux sections** : en moyenne, l'écart avec 0 % est légèrement négatif aux trois niveaux. La recherche simple est la plus touchée, surtout à 50 et 100 caractères.
- **À 500 caractères, rien ne change** : presque aucune section n'est assez longue pour être coupée (186 passages), donc il n'y a presque rien à faire chevaucher.
- **Le meilleur essai est 85/92** (200 caractères, 10 %, multiquery), contre 83/92 pour les sections sans limite. Sur 92 questions, deux questions d'écart ne permettent pas de conclure.
- **Le contrôle tient** : à 0 %, on retrouve à l'identique les totaux Recall@5 de la mesure précédente.

## Limites de la mesure

- Mêmes limites que la mesure précédente : notation par titre de section, documents courts et bien structurés.
- Le jeu de test a servi à comparer 99 combinaisons : retenir la meilleure d'après ces chiffres reviendrait à la choisir sur l'examen.
- **Conditions** : PC (RX 7700), 20 résultats demandés par recherche, `embeddinggemma:300m`, `qwen3:8b`. Copie de l'application et base à part.
