# Sections avec taille maximale

Suite de [05-chunking-overlapped-resultats.md](05-chunking-overlapped-resultats.md).

## Le principe

On garde le découpage par sections, avec leurs titres, mais une section plus longue que N caractères est coupée en plusieurs passages, comme dans la taille fixe (au dernier espace, sans chevauchement). Une section qui tient dans N reste un seul passage. Chaque morceau garde les titres de sa section, et un passage ne mélange jamais deux sections.

Exemple avec N = 7, sur deux sections `## A` (`aaa bbb ccc`) et `## B` (`ddd`) :

```
fixe              : [aaa bbb] [ccc ddd]
section + max 7   : [A : aaa bbb] [A : ccc] [B : ddd]
```

## En bref

### Simple (baseline) : total Recall@5 sur 92

| Taille | Fixe | Fixe + 20 % | Section + taille max |
|---|---|---|---|
| 50 | 72 | 75 | **80** |
| 100 | 78 | 78 | **80** |
| 200 | 76 | 77 | **84** |
| 500 | 78 | 80 | **83** |

Découpage par sections sans limite : **83**.

### Multiquery : total Recall@5 sur 92

| Taille | Fixe | Fixe + 20 % | Section + taille max |
|---|---|---|---|
| 50 | 74 | 79 | **83** |
| 100 | 80 | 81 | **83** |
| 200 | 78 | 82 | **83** |
| 500 | 82 | 84 | **83** |

Découpage par sections sans limite : **83**.

### Hybride : total Recall@5 sur 92

| Taille | Fixe | Fixe + 20 % | Section + taille max |
|---|---|---|---|
| 50 | 71 | 72 | **75** |
| 100 | 74 | 77 | **76** |
| 200 | 74 | 74 | **78** |
| 500 | 76 | 78 | **80** |

Découpage par sections sans limite : **79**.

### Écart du total Recall@5 entre « section + taille max » et les autres découpages, sur les 12 combinaisons taille × recherche

| Comparé à | Écart moyen (questions sur 92) | En hausse | Égal | En baisse |
|---|---|---|---|---|
| Fixe sans chevauchement | +4,6 | 12 | 0 | 0 |
| Fixe avec 20 % | +2,6 | 10 | 0 | 2 |
| Sections sans limite | -1,0 | 2 | 5 | 5 |

## Résultats détaillés

### Simple (baseline)

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Simple (baseline) | Section, max 50 | 37/46 | 0,667 | 0,03 s | 43/46 | 0,743 | 0,04 s | **80/92** | **0,705** | **0,04 s** |
| Simple (baseline) | Section, max 100 | 38/46 | 0,701 | 0,03 s | 42/46 | 0,780 | 0,02 s | **80/92** | **0,740** | **0,03 s** |
| Simple (baseline) | Section, max 200 | 39/46 | 0,740 | 0,02 s | 45/46 | 0,773 | 0,02 s | **84/92** | **0,756** | **0,02 s** |
| Simple (baseline) | Section, max 500 | 39/46 | 0,734 | 0,03 s | 44/46 | 0,774 | 0,03 s | **83/92** | **0,754** | **0,03 s** |
| Simple (baseline) | Complet (sections) | 39/46 | 0,734 | 0,03 s | 44/46 | 0,776 | 0,02 s | **83/92** | **0,755** | **0,03 s** |

### Multiquery

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Multiquery | Section, max 50 | 41/46 | 0,747 | 0,38 s | 42/46 | 0,731 | 0,47 s | **83/92** | **0,739** | **0,43 s** |
| Multiquery | Section, max 100 | 41/46 | 0,743 | 0,39 s | 42/46 | 0,762 | 0,46 s | **83/92** | **0,753** | **0,43 s** |
| Multiquery | Section, max 200 | 40/46 | 0,769 | 0,39 s | 43/46 | 0,757 | 0,46 s | **83/92** | **0,763** | **0,43 s** |
| Multiquery | Section, max 500 | 41/46 | 0,759 | 0,38 s | 42/46 | 0,740 | 0,46 s | **83/92** | **0,750** | **0,42 s** |
| Multiquery | Complet (sections) | 41/46 | 0,760 | 0,41 s | 42/46 | 0,737 | 0,48 s | **83/92** | **0,748** | **0,45 s** |

### Hybride

| Méthode recherche | Méthode chunking | Recall@5 réglage | MRR réglage | Latence médiane réglage | Recall@5 test | MRR test | Latence médiane test | **Total Recall@5** | **Total MRR** | **Total latence médiane** |
|---|---|---|---|---|---|---|---|---|---|---|
| Hybride | Section, max 50 | 35/46 | 0,654 | 0,07 s | 40/46 | 0,789 | 0,07 s | **75/92** | **0,721** | **0,07 s** |
| Hybride | Section, max 100 | 36/46 | 0,666 | 0,05 s | 40/46 | 0,783 | 0,06 s | **76/92** | **0,724** | **0,06 s** |
| Hybride | Section, max 200 | 35/46 | 0,684 | 0,06 s | 43/46 | 0,822 | 0,06 s | **78/92** | **0,753** | **0,06 s** |
| Hybride | Section, max 500 | 36/46 | 0,683 | 0,05 s | 44/46 | 0,824 | 0,05 s | **80/92** | **0,753** | **0,05 s** |
| Hybride | Complet (sections) | 35/46 | 0,679 | 0,04 s | 44/46 | 0,824 | 0,05 s | **79/92** | **0,751** | **0,05 s** |

### Nombre de passages

| Taille max | 50 | 100 | 200 | 500 | Sections sans limite |
|---|---|---|---|---|---|
| Nombre de passages | 903 | 489 | 279 | 186 | 184 |

## Ce qu'on en retient

- **Garder les sections vaut plus que la taille** : à taille égale, « section + taille max » dépasse la taille fixe dans les 12 combinaisons, de 1 à 9 questions sur 92 (+4,6 en moyenne). Le chevauchement à 20 % ne comble qu'une partie de l'écart.
- **Elle ne bat pas les sections sans limite** : l'écart moyen est de -1,0, avec 5 combinaisons en baisse : 4 à 50 ou 100 caractères (de 3 à 4 questions), et une seule à 200 (hybride, -1). À 200 et 500, elle est à égalité ou à une question près (84/92 en recherche simple à 200, contre 83/92). Une question d'écart ne permet pas de conclure.
- **Trop petit coûte encore** : à 50 caractères, il y a 903 passages au lieu de 184, et la recherche simple et l'hybride perdent 3 à 4 questions face aux sections.
- **À 200 et 500 caractères, la limite ne change pas le score** : la section médiane fait environ 190 caractères. À 500 seuls 2 passages s'ajoutent ; à 200, il y en a 279 au lieu de 184, sans effet visible.
- **La multiquery ne bouge pas** : 83/92 aux quatre tailles, comme les sections sans limite.
- **Pour ce corpus, la limite ne sert donc pas à grand-chose.** Elle est une assurance pour des sections longues, qui n'existent presque pas ici : c'est ce que testeront des documents longs ou mal structurés.

## Limites de la mesure

- **Notation plus indulgente** : ces passages ont des titres, donc la notation est celle de l'application (le bon titre est dans les 5 premiers résultats). Un morceau d'une section compte déjà comme un succès, même s'il n'en contient pas l'information cherchée. Les chiffres ne sont pas strictement comparables à ceux de la taille fixe, notée par recouvrement.
- **Les gros passages sont avantagés**, comme dans les mesures précédentes.
- **Documents courts et bien structurés** : les sections y gagnent presque par construction.
- **Le jeu de test a maintenant servi à comparer plus de 60 combinaisons** : retenir la meilleure d'après ces chiffres reviendrait à la choisir sur l'examen.
- **Conditions** : PC (RX 7700), 20 résultats demandés par recherche, `embeddinggemma:300m`, `qwen3:8b`. Copie de l'application et base à part. À 500 caractères, les scores des sections sans limite sont retrouvés à l'identique en recherche simple et en multiquery.
