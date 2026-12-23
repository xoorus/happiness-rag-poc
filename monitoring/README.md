# Mesurer l'inférence

Décisions et protocole : [ADR-003](../docs/adr/003-mesure-inference.md).

## Démarrer

1. Installer [windows_exporter](https://github.com/prometheus-community/windows_exporter/releases) (version 0.32.2 vérifiée dans la doc), puis le lancer :

   ```powershell
   .\windows_exporter-0.32.2-amd64.exe --collectors.enabled="cpu,memory,gpu,process" --collector.process.include="(ollama|llama).*"
   ```

2. Démarrer le backend, puis la pile : `docker compose --profile monitoring up -d`
3. Vérifier que les deux cibles sont `UP` : http://127.0.0.1:9090/targets
4. Tableau de bord : http://127.0.0.1:3000/d/rag-inference (utilisateur `admin`, mot de passe `dev` par défaut)

windows_exporter écoute par défaut sur toutes les interfaces : l'arrêter après les mesures.

## Lire les métriques

| Métrique | Contenu |
|----------|---------|
| `llm_call_seconds` | appel complet vu par le backend |
| `llm_load_seconds`, `llm_prompt_eval_seconds`, `llm_generation_seconds` | chargement, lecture du prompt, génération (mesurés par Ollama) |
| `llm_tokens_total` | tokens, `kind` = `prompt`, `prompt_cached` (inclus dans `prompt`), `output` |
| `llm_completions_total` | réponses par `done_reason` |
| `rag_search_seconds`, `rag_draft_seconds` | recherche, brouillon complet |

Étiquettes : `model`, `profile`, `operation` (`draft` ou `rewrite`). Jamais de texte libre.

## Pièges

- Une série de mesures = une période dans Grafana : sélectionner ses heures de début et de fin.
- Les compteurs repartent de zéro au redémarrage du backend.
- Une métrique n'apparaît qu'après son premier appel, et ce premier point échappe à `increase()` : faire un appel de chauffe **par recherche**, puis attendre quelques secondes avant de noter l'heure de début.
- `increase()` extrapole : les totaux sont très proches mais pas exacts à l'unité.
- `rag_search_seconds` compte aussi les recherches de l'évaluation du Recall@5 : la lancer hors des périodes mesurées.

## Sauvegarder et restaurer les métriques

Les métriques vivent dans le volume Docker `promdata` (conservation : 5 ans). Modifier un graphique ne les touche pas.

Les copies vont dans `monitoring/snapshots/`, ignoré par Git : elles peuvent contenir des informations sur la machine. Commandes PowerShell, depuis la racine du projet.

Sauvegarder (remplacer la date) :

```powershell
docker compose --profile monitoring stop prometheus
docker compose --profile monitoring cp prometheus:/prometheus/. monitoring/snapshots/2026-12-23
docker compose --profile monitoring start prometheus
```

Restaurer, seulement si le volume a été perdu (sinon les données se mélangent) :

```powershell
docker compose --profile monitoring up --no-start prometheus
docker compose --profile monitoring cp monitoring/snapshots/2026-12-23/. prometheus:/prometheus
docker compose --profile monitoring run --rm --no-deps --user root --entrypoint chown prometheus -R nobody:nobody /prometheus
docker compose --profile monitoring up -d
```

La dernière commande `chown` est nécessaire : sans elle, Prometheus n'a pas le droit d'écrire les fichiers copiés et s'arrête.

## Modifier un graphique

Le tableau de bord est lu depuis `grafana/dashboards/rag-inference.json`, et Grafana ne peut pas écrire ce fichier. Après une modification dans l'interface, copier le JSON proposé à l'enregistrement et le coller dans le fichier, puis `docker compose --profile monitoring restart grafana`.
