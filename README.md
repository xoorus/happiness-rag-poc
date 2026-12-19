# happiness-rag-poc

POC d'un assistant IA pour une équipe de support client : un collaborateur saisit la question d'un client et obtient un **brouillon de réponse** construit à partir de la documentation métier, de l'historique du client et de règles de ton. L'IA ne répond jamais directement au client.

L'objectif premier du projet est **d'apprendre et de maîtriser un pipeline RAG de bout en bout**, sans framework qui masque son fonctionnement. 
> Les modèles sont locaux (Ollama), la logique d'ingestion, de recherche et d'orchestration est écrite à la main.

> Toutes les données sont fictives. Aucun appel à une API LLM externe : tout tourne en local.

## Où j'en suis

La recherche fonctionne et elle est mesurée sur 20 documents (184 passages) et 100 questions de clients : claires, vagues, avec des fautes ou piégeuses.

La génération du brouillon fonctionne aussi : à partir du message du client et des passages retrouvés, le LLM rédige un email qui cite ses sources, à relire dans une petite page web. La qualité de ces brouillons n'est pas encore mesurée, et l'historique du client n'est pas encore pris en compte.

Bon passage dans le top 5 :

| Approche | Questions de réglage | Questions gardées de côté | Latence médiane |
|---|---|---|---|
| Recherche vectorielle simple | 39/46 (84 %) | **44/46 (95 %)** | environ 0,03 s |
| Question reformulée par le LLM + fusion RRF | **41/46 (89 %)** | 42/46 (91 %) | 1 à 1,4 s |
| Hybride : recherche par le sens + par mots-clés, fusion RRF | 35/46 (76 %) | **44/46 (95 %)** | environ 0,05 s |

La reformulation semblait gagner sur les questions qui ont servi à la régler. Sur des questions nouvelles, l'avantage disparaît : au total, la recherche simple et la reformulation font 83/92, mais l'une est environ 40 fois plus lente.

L'hybride fait l'inverse : il perd sur les questions de réglage, mais il égale la recherche simple sur les questions nouvelles, en classant la bonne réponse plus haut. Je ne sais pas encore pourquoi.

Chaque jeu contient 50 questions, dont 4 sans réponse dans les documents, d'où les totaux sur 46.

Chaque approche a sa fiche avec ce qui a marché et ce qui a raté : [journal des expériences](docs/experiences/README.md).

## L'histoire du dépôt

| Date (2026) | Étape |
|---|---|
| 22 novembre | Mise en place : PostgreSQL + pgvector, Ollama, squelette Spring Boot, premiers embeddings et premiers documents |
| 23 novembre au 1er décembre | Ingestion : découpage des documents en passages, stockage des vecteurs en base |
| 15 décembre | Recherche vectorielle, et une application d'évaluation à part pour mesurer chaque changement |
| 16 décembre | Reformulation de la question par le LLM + fusion RRF, jeu porté à une cinquantaine de questions |
| 18 décembre | Profils de recherche comparables, corpus porté à 20 documents, second jeu de questions gardé de côté |
| 19 décembre | Recherche hybride, puis génération du brouillon et page web |

## Principe (RAG, en deux mots)

Un LLM ne connaît pas la documentation interne et risque d'inventer -> Hallucination. 
Plutôt que de lui donner tous les documents, on **retrouve d'abord les quelques passages utiles**, puis on ne lui donne que ceux-là comme base de travail pour générer la réponse. 

Notions :

Ingestion : récupérer les documents (CGV, fiches produits, Confluence).

Parsing : extraire et nettoyer leur contenu.

Chunking : découper les documents en morceaux pertinents. 

Embedding : transformer chaque morceau en vecteur avec un modèle d'embedding.

Vector storage : stocker ces vecteurs dans PostgreSQL + pgvector.

Retrieval : retrouver les morceaux les plus pertinents pour une question.

Augmentation : construire le contexte envoyé au LLM.

Generation : demander au LLM de produire une réponse à partir de ce contexte.

Evaluation : mesurer si les bons documents sont retrouvés et si les réponses sont fiables.

<br>
<br>
Deux pipelines indépendants :

```mermaid
flowchart LR
    subgraph Preparation["PRÉPARATION (une fois, ou quand un document change)"]
        A[Documents Markdown] --> B[Découpage en chunks]
        B --> C[Modèle d'embedding<br/>texte → vecteur]
        C --> D[(PostgreSQL + pgvector<br/>texte + vecteur)]
    end
    subgraph Question["QUESTION (à chaque demande)"]
        Q[Question] --> QE[Modèle d'embedding<br/>question → vecteur]
        QE --> S[Recherche des K chunks<br/>les plus proches]
        D --> S
        H[(Historique du client<br/>isolé, hors index)] --> P
        S --> P[Construction du prompt]
        P --> L[LLM]
        L --> R[Brouillon + sources]
    end
```

Choix d'architecture importants :
- La documentation est indexée durablement ; **l'historique client n'est jamais mélangé à l'index** et reste strictement isolé par client.
- Les modèles sont **interchangeables** derrière une abstraction, pour pouvoir les comparer.
- L'évaluation (qualité de la recherche, puis de la génération) fait partie du projet, pas d'un bonus final.

## Stack

| Composant | Technologie                                                |
|---|------------------------------------------------------------|
| Backend | Kotlin + Spring Boot                                       |
| Frontend | Page HTML / CSS / JavaScript servie par le backend         |
| Base de données | PostgreSQL + pgvector                                      |
| LLM local | Ollama + Qwen3 8B                                          |
| Embeddings | embeddinggemma via Ollama                                  |
| Infra locale | Docker Compose (base de données), Ollama installé en natif |

## Prérequis

- **Docker** (Docker Desktop sous Windows, Colima ou Docker Desktop sous macOS). Sous Windows, la virtualisation doit être activée (WSL2).
- **Ollama** installé sur la machine (pour utiliser le GPU).
- **JDK 21**.

## Démarrage rapide

```bash
# 1. Télécharger les deux modèles (une seule fois)
ollama pull embeddinggemma:300m
ollama pull qwen3:8b

# 2. Lancer PostgreSQL + pgvector
docker compose up -d      # ou docker-compose, selon l'installation

# 3. Lancer le backend (il crée les tables au démarrage)
cd backend
./gradlew bootRun
```

Dans un autre terminal :

```bash
# 4. Indexer les documents
curl -X POST http://localhost:8080/api/reindex

# 5. Poser une question
curl -G http://localhost:8080/api/search --data-urlencode "question=La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?"
```

La recherche utilise le profil `baseline` par défaut. Pour en essayer un autre, ajouter par exemple `-d profile=hybrid-rrf`. La liste est sur `GET /api/search/profiles`.

Pour obtenir un brouillon de réponse, ouvrir <http://localhost:8080/api/> : on y colle le message du client, on choisit l'approche de recherche, et on relit le brouillon avec ses sources. La page appelle `POST /api/drafts`.

La base est exposée uniquement sur `127.0.0.1:5433`. Sous PowerShell, écrire chaque commande sur une seule ligne.

## Lancer l'évaluation

Le backend doit tourner. L'éval réindexe les documents, pose les 50 questions à chaque profil et écrit un tableau comparatif dans [`backend/results/actual.md`](backend/results/actual.md). Le rapport précédent part dans `archived/`.

```bash
cd happiness-rag-eval
./gradlew run -q --args="--backend-url=http://localhost:8080/api"
```

Il y a deux jeux de questions :
- `data/questions.yaml` sert à régler (prompts, paramètres). C'est celui par défaut.
- `data/questions-test.yaml` est gardé de côté et ne sert qu'au score final. On ne corrige jamais rien pour lui. Pour le lancer, ajouter `--questions=data/questions-test.yaml --totals-only` dans `--args` : seuls les totaux s'affichent, sans dire quelles questions ont raté.

## Organisation du dépôt

| Dossier | Contenu |
|---|---|
| `backend/` | L'API (ingestion, embeddings, recherche, génération) et la page web |
| `happiness-rag-eval/` | L'évaluation, une appli à part qui interroge l'API de l'extérieur, et ses questions |
| `data/documents/` | Les 20 documents indexés : CGV, fiches produits, FAQ, guide de retour, dépannage |
| `docs/experiences/` | Le journal des approches testées |
| `docs/adr/` | Les décisions d'architecture |
| `docs/recap-regles-metier.md` | Le résumé des règles métier, pour écrire les questions d'éval |

## Avancement

- [x] Phase 1 : PostgreSQL + pgvector, Ollama, squelette Kotlin / Spring Boot
- [x] Phase 2 : ingestion documentaire (découpage, embeddings, stockage)
- [x] Phase 3 : recherche vectorielle
- [x] Évaluation de la recherche, avec comparaison des approches
- [x] Recherche hybride (vecteurs + mots-clés)
- [ ] Autres approches de recherche : hybride pondérée, reranking, autres modèles d'embedding et découpages
- [x] Phase 4 : génération avec le LLM (prompt, sources citées)
- [ ] Historique du client, isolé par client
- [x] Phase 5 : interface web (en JavaScript simple, plutôt qu'Angular comme prévu au départ)
- [ ] Phase 6 : évaluation des réponses générées

## Mesures de vitesse du LLM

Mesures manuelles via l'API Ollama (`/api/generate`, `stream = false`), un seul essai par ligne. Prompt : « Un client veut renvoyer un album photo reçu abîmé. Que lui répondre en trois phrases ? ». Les chiffres seront refaits proprement (plusieurs essais, démarrage à chaud).

| Machine                           | Modèle | Thinking | Tokens générés | Vitesse (tokens/s) | Durée totale |
|-----------------------------------|---|---|---|---|---|
| PC, AMD Radeon RX 7700 XT (12 Go) | qwen3:8b | activé | 335 | 65,4 | 5,2 s |
| PC, AMD Radeon RX 7700 XT (12 Go) | qwen3:8b | désactivé | 51 | 66,6 | 0,8 s |
| Mac M4 Pro (24 Go)                | qwen3:8b | activé | 179 | 22,6 | 8,0 s |
| Mac M4 Pro (24 Go)                | qwen3:8b | désactivé | 81 | 24,3 | 3,8 s |

Constats :
- La vitesse de génération est la même avec ou sans thinking (environ 65 tokens/s) : le thinking ne ralentit pas le modèle, il lui fait générer environ 6,6 fois plus de tokens, donc la réponse arrive environ 6,5 fois plus tard.
- Sur Mac M4 Pro (100 % GPU, modèle déjà chargé), la génération est environ 2,8 fois plus lente que sur la RX 7700 XT (environ 23 tokens/s contre 65).
- Modèle d'embedding `embeddinggemma` : vecteurs de **768 dimensions**.

## Hors périmètre du premier POC

Connexion réelle à Confluence ou à un outil de support, authentification, multi-tenant, agents et tool calling, fine-tuning, déploiement cloud.

## Décisions d'architecture

Les choix importants sont documentés sous forme d'ADR dans [`docs/adr/`](docs/adr/).

## Licence

MIT, voir [LICENSE](LICENSE).
