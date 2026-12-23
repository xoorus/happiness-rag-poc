# Expérience 3 : comparer les découpages

## La question

Le découpage actuel (un passage par section, avec son fil d'Ariane) est-il le bon, et le reste-t-il avec des documents moins propres ?

## Point de départ

- 20 documents, 184 passages.
- Section médiane : environ 190 caractères. Document médian : environ 2 000 caractères.
- Recherche `baseline` : 39/46 sur les questions de réglage, 44/46 sur le jeu de côté.
- Un premier essai hors de l'application est sur la branche `experiment/chunking` (`experiments/chunking/`).

## Étapes

- [x] 1. Une interface pour les découpages, sans changer le comportement
- [ ] 2. Découpage à taille fixe
- [ ] 3. Chevauchement
- [ ] 4. Choisir le découpage à l'indexation
- [ ] 5. Adapter la notation de l'évaluation aux passages sans titre
- [ ] 6. Ajouter des documents longs et mal structurés
- [ ] 7. Mesurer, comparer, écrire le billet

## Journal

Une entrée par étape : le concept, le choix fait, ce qui a surpris.

### Étape 1 : une interface pour les découpages

- **Concept** : un découpage (*chunking*) est la règle qui transforme un document en passages.
- **Choix** : une seule méthode, `ChunkMethod.chunk(documentId, content)`. Les réglages (taille, chevauchement, en caractères) vont dans le constructeur de chaque classe.
- **Ce qui a surpris** : une classe annotée `@Service` avec un `Int` dans son constructeur empêche l'application de démarrer.
- **Reste ouvert** : le catalogue dépend d'un découpage seulement pour lire le titre.
