# ADR-003 : Mesurer l'inférence (mesures et protocole)

- **Date** : 2026-12-23
- **Statut** : Accepté, pas encore implémenté

## Contexte

La génération de brouillons fonctionne (Ollama, `qwen3:8b`), mais elle n'est pas
observée : le code ne garde que le texte de la réponse et jette les temps et les
compteurs qu'Ollama renvoie.

## Objectif et livrable

Comprendre où part le temps et ce que consomme la machine quand le RAG appelle un
LLM (l'**inférence**, le calcul d'une réponse par un modèle déjà entraîné), et si
cela change avec la recherche utilisée.

Livrable : les mesures des 3 recherches sur les mêmes questions, et un billet qui
les explique.

## Décisions

### 1. Mesures

| Mesure | Pourquoi | Source |
|--------|----------|--------|
| Durée de chargement | Le modèle était-il déjà en mémoire ? | `load_duration` |
| Tokens du prompt, dont en cache | Combien le modèle a-t-il vraiment lu ? | `prompt_eval_count`, `prompt_eval_cached_count` |
| Durée de lecture du prompt | La lecture pèse-t-elle ? | `prompt_eval_duration` |
| Tokens générés et durée | Vitesse d'écriture en tokens/s | `eval_count`, `eval_duration` |
| Raison d'arrêt | L'email est-il complet ? | `done_reason` |
| Durée de la recherche | Quelle part du temps ne vient pas du LLM ? | chronomètre dans le code |
| Charge CPU et GPU | La machine est-elle le facteur limitant ? | windows_exporter |
| Mémoire vidéo | Le modèle tient-il entièrement sur le GPU ? | `/api/ps` |
| Recall@5 | La bonne réponse est-elle dans les 5 premiers passages ? | évaluation de la recherche |

Les durées d'Ollama sont en nanosecondes. La vitesse de lecture se calcule sur
les tokens hors cache.

### 2. Outils

- **Prometheus** relève les métriques à intervalles réguliers, **Grafana** trace
  les courbes. Les deux tournent dans Docker Compose.
- **windows_exporter** est installé sur Windows, avec le collecteur `gpu` activé.
- **Le backend** enregistre les temps et les tokens avec Micrometer, étiquetés par
  modèle, recherche et type d'appel. Prometheus les lit.
- **L'évaluation** produit la charge et donne le Recall@5.

```mermaid
flowchart LR
    E[Évals : 3 recherches] --> B[Backend Spring]
    B --> O[Ollama]
    O --> B
    B --> E
    E --> R[Rapport : Recall@5]
    P[Prometheus] -->|interroge| B
    P -->|interroge| W[windows_exporter : CPU, GPU]
    G[Grafana] -->|lit| P
```

Pourquoi : des métriques numériques couvrent les deux jeux de questions sans rien
écrire du jeu gardé de côté. En contrepartie, les percentiles sont approchés et
il n'y a pas de détail question par question. Prometheus et Grafana sont aussi des
outils courants en backend.

### 3. Protocole

- **Machine : le PC Windows** (AMD RX 7700 XT, 12 Go de mémoire vidéo).
- **100 questions** (`questions.yaml` et `questions-test.yaml`) **× 3 recherches**
  (`baseline`, `multiquery-rrf`, `hybrid-rrf`), soit 300 brouillons.
- Pour le jeu gardé de côté (`questions-test.yaml`), seuls des totaux et des
  mesures sont écrits, jamais les brouillons ni les questions ratées : il doit
  pouvoir continuer à servir de juge.
- Même modèle et mêmes réglages pour les 3 recherches.
- Le Recall@5 porte sur 92 questions : 4 de chaque jeu n'ont pas de réponse dans
  les documents.

Pourquoi les 100 questions : plus de variété dans la taille des prompts et des
réponses. Durée estimée : environ 33 minutes à 6,5 s par brouillon, bien plus si
la lenteur observée ci-dessous persiste.

### 4. Précautions de mesure

- Un appel de chauffe avant chaque série, pour ne pas compter le chargement.
- Une recherche après l'autre, en notant l'heure de début et de fin.
- 1 minute de relevé au repos avant la série : le CPU et le GPU mesurés incluent
  tout ce qui tourne sur le PC.
- Fermer les programmes qui consomment, et noter ceux qui restent ouverts.
- Isoler si possible le processus d'Ollama.

`multiquery-rrf` appelle le LLM deux fois (reformulation, puis brouillon) : les
deux appels doivent être comptés.

## Observations de départ (à creuser)

Deux appels identiques hors pipeline, le 2026-12-23, `temperature=0`, `seed=42` :

| | Appel 1 (modèle non chargé) | Appel 2 |
|---|---|---|
| Chargement | 15,5 s | 0,005 s |
| Lecture de 1 729 tokens | 4,1 s | 0,09 s (1 728 en cache) |
| Génération | 235 tokens en 20,6 s | 273 tokens en 24,1 s |
| Total | 40,1 s | 24,2 s |

- Environ 11 tokens/s, contre environ 65 mesurés au début du projet. Cause
  inconnue. Le rapport des brouillons du 2026-12-19 donne une latence médiane de
  6,5 s par brouillon.
- Plus tard le même jour, via le backend instrumenté : 34 à 38 tokens/s. La
  vitesse varie donc fortement d'un moment à l'autre, sans explication à ce stade.
- Les deux réponses diffèrent malgré les mêmes réglages. Le cache du prompt est
  une piste, non vérifiée.

## Limites et points à vérifier

- Un écart de 2 ou 3 questions sur 92 peut être de la chance.
- Les 10 premières questions ont servi à choisir le prompt : la qualité des
  brouillons est un peu flattée.
- Le collecteur `gpu` de windows_exporter n'a pas été testé sur cette carte.
