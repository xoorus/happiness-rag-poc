# ADR-006 : Garder Ollama comme moteur d'inférence sur ce PC

- **Date** : 2026-12-28
- **Statut** : Proposé

## Contexte

L'[ADR-005](005-test-de-charge.md) montre qu'avec Ollama l'attente est devant le LLM. **vLLM** est un
moteur d'inférence (le programme qui charge le modèle et calcule ses réponses) conçu pour servir
beaucoup de demandes à la fois. Question : avec le même modèle sur la même carte (RX 7700 XT,
12 Go), à partir de combien d'utilisateurs fait-il mieux qu'Ollama, et à quel prix ?

## Décision

**Ollama reste le moteur par défaut.** vLLM reste disponible par configuration (`llm.engine=vllm`).
Jusqu'à 20 utilisateurs, il ne fait mieux à aucun palier.

### Ce qui est comparé

```mermaid
flowchart LR
    K[k6 : 1 à 20 utilisateurs] --> B[Backend Spring]
    B --> E[Embedding : Ollama]
    B -->|llm.engine=ollama| O[Ollama sous Windows : Q4, 4 en parallèle]
    B -->|llm.engine=vllm| V[vLLM sous WSL2 : 16 bits, lots continus]
```

Chaque moteur est pris dans sa meilleure configuration praticable sur cette carte, pas dans la même :

- **vLLM avec le fichier d'Ollama** (GGUF, poids sur 4 bits) lit le prompt à 100 à 110 tokens/s,
  contre environ 5 000 avec les poids d'origine. Il est écarté de la charge.
- **vLLM en 16 bits** : les poids occupent 7,65 Gio, il reste un cache d'environ 15 000 tokens pour
  les demandes en cours.

La qualité des trois configurations ne se distingue pas (une ou deux questions d'écart sur 50, dans
un sens ou dans l'autre).

### Protocole

Celui de l'ADR-005, avec les paliers 1, 2, 5, 10 et 20 et la recherche `baseline` seule. Modèle
déchargé (Ollama) ou serveur redémarré (vLLM) avant chaque palier.

## Résultats

| Utilisateurs | 1 | 2 | 5 | 10 | 20 |
|---|---|---|---|---|---|
| Brouillons/min, Ollama | 49 | 71 | 102 | 101 | 100 |
| Brouillons/min, vLLM | 18 | 27 | 45 | 57 | 60 |
| p95 (s), Ollama | 2,0 | 2,7 | 4,5 | 7,1 | 14,1 |
| p95 (s), vLLM | 6,0 | 7,2 | 11,8 | 16,5 | 30,6 |

- **Plafond** : environ 100 brouillons par minute pour Ollama dès 5 utilisateurs, 60 pour vLLM à
  partir de 10.
- vLLM gagne davantage avec la charge (débit multiplié par 3,4 de 1 à 20, contre 2), depuis un
  point de départ trop bas.
- À 20 utilisateurs son cache est plein : 4 préemptions (une réponse mise de côté puis recalculée).
- vLLM occupe 11,4 Go de mémoire vidéo, contre 10,1 pour Ollama, et deux fois plus de processeur.

Détail : [compte rendu](../../backend/results/charge/moteurs-2026-12-28.md).

## Prix à payer pour vLLM sur ce PC

WSL2, ROCm en préversion, et quatre contournements :

| Problème | Contournement |
|---|---|
| La carte est annoncée gfx1102 au lieu de gfx1101 sous WSL2 | `HSA_OVERRIDE_GFX_VERSION=11.0.1` |
| Le serveur tombe au premier brouillon | `--disable-extensible-kv-cache` |
| Le client HTTP de Java propose HTTP/2 et vLLM perd le corps (400) | HTTP/1.1 forcé (`VllmHttpConfig`) |
| Le modèle d'embedding chargé empêche le démarrage | déchargé avant de lancer vLLM |

Le greffon GGUF a aussi dû être recompilé pour ROCm.

## Reproduire

vLLM 0.36.0 et ROCm 10.2.0 installés sous WSL2 (Ubuntu 24.04), modèle dans
`~/models/qwen3-4b-instruct-2507/hf`, Ollama lancé avec `OLLAMA_NUM_PARALLEL=4`, supervision
démarrée. Le backend est lancé pour le moteur mesuré, puis :

```powershell
powershell -ExecutionPolicy Bypass -Command "& .\load-test\run-series-engines.ps1 -Engine vllm"
```

```powershell
powershell -ExecutionPolicy Bypass -Command "& .\load-test\releve-metriques.ps1"
```

## Limites

- Ollama tourne sous Windows et vLLM sous WSL2 : une partie de l'écart peut venir du système.
- Poids différents (4 bits contre 16 bits). L'écart de débit ne mesure donc pas les moteurs seuls.
- Une seule carte de 12 Go, loin d'un serveur de production où vLLM est à sa place.
- ROCm sous WSL2 en préversion : les chiffres peuvent changer d'une version à l'autre.
- Une seule passe par palier. Arrivées à rythme imposé non mesurées : la file qui déborde n'est pas
  observée, seulement le plafond de débit.
- La qualité n'a pas été notée avec des demandes en parallèle.

## À revoir si

Une carte avec plus de mémoire vidéo, un Linux natif, ou des poids 4 bits que vLLM lise vite sur
cette carte.
