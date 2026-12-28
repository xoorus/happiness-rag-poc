# ADR-005 : Mettre la génération de brouillons sous charge

- **Date** : 2026-12-28
- **Statut** : Accepté, implémenté

## Contexte

Un brouillon sort en environ 1,2 s quand une seule personne le demande. Que se
passe-t-il quand plusieurs collaborateurs en demandent un en même temps : combien
attend chacun, combien de brouillons sortent par minute, et où attendent les
demandes ?

On étudie le service, pas les modèles : un seul LLM (`qwen3:4b-instruct`), sur le
PC Windows.

## Décision

### 1. Outil et modèle de charge

**k6**, avec des **utilisateurs virtuels fixes** : chacun envoie une demande,
attend la réponse, puis envoie la suivante, sans pause.

```mermaid
flowchart LR
    K[k6 : 1 à 5 utilisateurs] --> B[Backend Spring]
    B --> S[Recherche]
    S --> O[File d'Ollama puis LLM]
    O --> B
    B --> K
    P[Prometheus] -->|interroge| B
    P -->|interroge| W[windows_exporter]
```

### 2. Paliers

- 1, 2, 4 et 5 utilisateurs, **100 questions par palier** (les deux jeux),
  partagées entre les utilisateurs.
- Deux recherches : `baseline` et `multiquery-rrf` (deux appels au LLM par
  brouillon).
- Quatre séries : `OLLAMA_NUM_PARALLEL` à 1, 2, 3 puis 4.
- Modèle déchargé avant chaque palier, puis un brouillon de chauffe non mesuré.
- Du jeu gardé de côté, k6 ne lit que la question et n'enregistre que des temps et
  des codes HTTP.

### 3. Mesures

| Mesure | Source |
|---|---|
| Durées (moyenne, p50, p95), débit, erreurs | k6 |
| Appels au LLM en cours | backend, `llm.active` (ajoutée pour ce test) |
| Demandes en cours dans le backend | threads Tomcat occupés |
| GPU, mémoire vidéo, CPU, RAM | windows_exporter |

`llm.active` compte un appel tant qu'Ollama n'a pas répondu : l'attente dans sa
file et le calcul y sont confondus.

## Pourquoi

- **k6** : un seul exécutable, et les percentiles sont fournis. Le but est
  d'observer le service, pas d'écrire un injecteur.
- **Utilisateurs fixes** : correspond à « N demandes simultanées ». Un rythme
  d'arrivée imposé servirait à étudier la saturation, qui n'est pas mesurée ici.
- **Volume fixe plutôt que durée fixe** : chaque palier fait le même travail.
- **Paliers limités à 5 et 100 demandes** : assez pour voir à partir de quand on
  perd en rapidité, avec des séries d'environ 20 minutes.

## Résultats

Détail dans les comptes rendus : [série 1](../../backend/results/charge/serie1-2026-12-27.md),
[série 2](../../backend/results/charge/serie2-2026-12-27.md),
[série 3](../../backend/results/charge/serie3-2026-12-28.md) et
[série 4](../../backend/results/charge/serie4-2026-12-28.md).

| À 5 utilisateurs, demandes en parallèle | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| Brouillons par minute, `baseline` | 50 | 72 | 90 | 99 |
| Brouillons par minute, `multiquery-rrf` | 39 | 55 | 69 | 78 |
| Mémoire vidéo utilisée | 6,5 Go | 7,6 Go | 8,3 Go | 9,4 Go |

- La durée d'un brouillon croît à peu près comme le nombre d'utilisateurs.
- L'attente est au LLM : toutes les demandes présentes dans le backend sont dans
  un appel à Ollama.
- Le gain du parallélisme diminue à chaque cran, pour environ 1 Go de mémoire
  vidéo à chaque fois.
- Aucune erreur sur les 3 200 brouillons des quatre séries.
- **Non expliqué** : avec `multiquery-rrf` à 2 utilisateurs, le débit recule quand
  le parallélisme monte (53, 46 puis 39 par minute). Le palier à 4, rejoué une
  fois, donne 39,6.

## Reproduire

Ollama, le backend (`--ollama.chat-model=qwen3:4b-instruct`) et la pile de
supervision démarrés ([monitoring/README.md](../../monitoring/README.md)), depuis
la racine du projet :

```powershell
powershell -ExecutionPolicy Bypass -Command "& .\load-test\run-series.ps1 -Parallel 1"
```

`-Parallel` ne fait que nommer les fichiers de résultats. Pour les séries 2 à 4,
redémarrer Ollama avec `OLLAMA_NUM_PARALLEL` à la valeur voulue et vérifier
`n_slots` dans son journal.

## Limites

- **Saturation non mesurée** : ni file pleine, ni délai dépassé, ni erreur. La
  file d'Ollama accepte 512 demandes par défaut et le backend n'a pas de délai
  maximal.
- Une seule passe par palier.
- Des utilisateurs sans pause chargent bien plus que le même nombre de
  collaborateurs réels.
- Les p95 portent sur 100 demandes.
- La qualité des brouillons n'a pas été notée avec des demandes en parallèle.
- Parallélisme supérieur à 4 non mesuré.
- Une seule machine ; RAM et CPU comprennent les autres programmes ouverts.
- Appels sans streaming : le temps avant le premier mot n'est pas mesuré.
