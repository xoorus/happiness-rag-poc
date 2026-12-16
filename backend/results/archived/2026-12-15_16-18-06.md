- Commit : first live eval + scores (5401147) + modifications non commitées du backend
- Date : 2026-12-15 18:55:17
- Modèle : embeddinggemma:300m
- Commentaires : premier run

## Précédents résultats
```
Aucun (premier run)
```

## Résultats
```
══════════ Résultats ══════════
Recall@5 = 5/8 (62 %)
Ratées (hors top 5) : q01, q03, q05
Exclues (pas de réponse attendue) : q09, q10
```

## Détails
```
q01 ❌ rang 7 (hors top 5)
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   1. 0.546  cgv > Article 9 – Échange de taille
   2. 0.554  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   3. 0.560  fiche-veste-softshell-hv > Garantie
   4. 0.566  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.566  fiche-veste-softshell-hv > Taille ne convenant pas

q02 ✅ rang 2
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
   1. 0.561  fiche-veste-softshell-hv > Guide des tailles
   2. 0.592  cgv > Article 9 – Échange de taille ◀
   3. 0.606  fiche-veste-softshell-hv > Taille ne convenant pas
   4. 0.698  fiche-veste-softshell-hv > Caractéristiques
   5. 0.709  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q03 ❌ rang 9 (hors top 5)
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux
   1. 0.644  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.655  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   3. 0.663  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. 0.680  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.684  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation

q04 ✅ rang 1
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
   1. 0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. 0.481  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. 0.572  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.591  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.608  fiche-perceuse-visseuse-pv18 > Consignes de sécurité

q05 ❌ rang 15 (hors top 5)
   Q : Notre perceuse a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
   1. 0.578  fiche-perceuse-visseuse-pv18 > Garantie
   2. 0.615  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.630  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.639  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   5. 0.658  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q06 ✅ rang 1
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison
   1. 0.596  cgv > Article 6 – Livraison ◀
   2. 0.657  cgv > Article 3 – Prix
   3. 0.688  cgv > Article 4 – Commande
   4. 0.712  cgv > Article 5 – Paiement
   5. 0.719  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q07 ✅ rang 1
   Q : Comment on met la perceuse en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   1. 0.501  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. 0.607  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. 0.651  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. 0.652  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.658  fiche-perceuse-visseuse-pv18 > Présentation

q08 ✅ rang 1
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
   1. 0.598  cgv > Article 1 – Objet et clientèle ◀
   2. 0.674  cgv > Article 11 – Données personnelles
   3. 0.704  cgv > Article 4 – Commande
   4. 0.708  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.723  cgv > Article 12 – Droit applicable et litiges

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
   1. 0.494  fiche-perceuse-visseuse-pv18 > Garantie
   2. 0.503  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. 0.526  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.577  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.615  fiche-perceuse-visseuse-pv18 > Présentation

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
   1. 0.731  cgv > Article 5 – Paiement
   2. 0.771  cgv > Article 3 – Prix
   3. 0.776  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. 0.779  cgv > Article 6 – Livraison
   5. 0.788  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
```
