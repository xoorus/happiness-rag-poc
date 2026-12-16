- Commit : adding scenarios and results inside readme (98b718c) +RRF
- Date : 2026-12-16 21:29:17
- Modèle : embeddinggemma:300m
- Commentaires : On fait mieux de cette manière mais on manque de raisonnement. Un rephrasing de la question ne permet pas de répondre correctement à la question 5 -> 8 mois, c'est plus que les 6 mois de garantie commerciale. Reformuler la qusetion ne permet pas de le savoir

## Précédents résultats
```
══════════ Résultats ══════════
Recall@5 = 5/8 (62 %)
Ratées (hors top 5) : q01, q03, q05
Exclues (pas de réponse attendue) : q09, q10
```

## Résultats
```
══════════ Résultats ══════════
Recall@5 = 7/8 (87 %)
Ratées (hors top 5) : q05
Exclues (pas de réponse attendue) : q09, q10
```

## Détails
```
q01 ✅ rang 4
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
      score   dist.
   1. 0.0320  0.516  cgv > Article 9 – Échange de taille
   2. 0.0320  0.504  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   3. 0.0318  0.485  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   4. 0.0313  0.440  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation ◀
   5. 0.0310  0.560  fiche-veste-softshell-hv > Garantie

q02 ✅ rang 1
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. 0.0325  0.438  cgv > Article 9 – Échange de taille ◀
   2. 0.0323  0.561  fiche-veste-softshell-hv > Guide des tailles
   3. 0.0320  0.536  fiche-veste-softshell-hv > Taille ne convenant pas
   4. 0.0310  0.600  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.698  fiche-veste-softshell-hv > Caractéristiques

q03 ✅ rang 1
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux
      score   dist.
   1. 0.0306  0.587  cgv > Article 8 – Produit défectueux ◀
   2. 0.0301  0.537  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   3. 0.0300  0.655  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. 0.0297  0.679  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   5. 0.0294  0.648  cgv > Article 2 – Produits

q04 ✅ rang 1
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0328  0.425  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. 0.0323  0.481  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. 0.0313  0.572  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.0308  0.591  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.0303  0.608  fiche-perceuse-visseuse-pv18 > Consignes de sécurité

q05 ❌ rang 7 (hors top 5)
   Q : Notre perceuse a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0325  0.492  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   2. 0.0323  0.539  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0306  0.630  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0301  0.646  fiche-veste-softshell-hv > Garantie
   5. 0.0299  0.630  cgv > Article 8 – Produit défectueux

q06 ✅ rang 1
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0328  0.517  cgv > Article 6 – Livraison ◀
   2. 0.0323  0.646  cgv > Article 3 – Prix
   3. 0.0313  0.688  cgv > Article 4 – Commande
   4. 0.0310  0.704  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   5. 0.0310  0.705  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q07 ✅ rang 1
   Q : Comment on met la perceuse en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0328  0.493  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. 0.0323  0.607  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. 0.0315  0.652  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   4. 0.0313  0.651  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   5. 0.0310  0.657  fiche-perceuse-visseuse-pv18 > Présentation

q08 ✅ rang 3
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0320  0.468  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   2. 0.0310  0.609  cgv > Article 4 – Commande
   3. 0.0309  0.598  cgv > Article 1 – Objet et clientèle ◀
   4. 0.0308  0.643  cgv > Article 11 – Données personnelles
   5. 0.0298  0.511  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0325  0.494  fiche-perceuse-visseuse-pv18 > Garantie
   2. 0.0325  0.494  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. 0.0317  0.526  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.0313  0.577  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.0305  0.619  fiche-perceuse-visseuse-pv18

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0325  0.575  cgv > Article 5 – Paiement
   2. 0.0323  0.529  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0308  0.687  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   4. 0.0306  0.762  cgv > Article 3 – Prix
   5. 0.0299  0.725  cgv > Article 4 – Commande
```
