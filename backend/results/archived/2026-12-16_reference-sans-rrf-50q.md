- Commit : archiving evaluated resultsets (af643f4)
- Date : 2026-12-16 17:35:42
- Modèle : embeddinggemma:300m
- Commentaires : Passage a une 50aine de questions

## Précédents résultats
```
══════════ Résultats ══════════
Recall@5 = 32/36 (88 %)
Ratées (hors top 5) : q01, q03, q05, q27
Exclues (pas de réponse attendue) : q09, q10, q39, q40
```

## Résultats
```
══════════ Résultats ══════════
Recall@5 = 38/46 (82 %)
Ratées (hors top 5) : q01, q03, q05, q27, q41, q42, q43, q50
Exclues (pas de réponse attendue) : q09, q10, q39, q40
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

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison
   1. 0.607  cgv > Article 6 – Livraison ◀
   2. 0.756  cgv > Article 3 – Prix
   3. 0.756  cgv > Article 8 – Produit défectueux
   4. 0.780  cgv > Article 9 – Échange de taille
   5. 0.785  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison
   1. 0.568  cgv > Article 6 – Livraison ◀
   2. 0.634  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.660  cgv > Article 4 – Commande
   4. 0.663  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.680  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement
   1. 0.631  cgv > Article 5 – Paiement ◀
   2. 0.773  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.807  cgv > Article 4 – Commande
   4. 0.819  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.846  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande
   1. 0.538  cgv > Article 4 – Commande ◀
   2. 0.669  cgv > Article 6 – Livraison
   3. 0.677  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. 0.692  cgv > Article 2 – Produits
   5. 0.701  cgv

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
   1. 0.246  fiche-veste-softshell-hv > Entretien ◀
   2. 0.415  fiche-veste-softshell-hv > Présentation
   3. 0.434  fiche-veste-softshell-hv > Garantie
   4. 0.444  fiche-veste-softshell-hv > Caractéristiques
   5. 0.487  fiche-veste-softshell-hv

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
   1. 0.348  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. 0.529  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   3. 0.533  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. 0.537  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.542  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la perceuse ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
   1. 0.414  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. 0.566  cgv > Article 2 – Produits
   3. 0.619  fiche-perceuse-visseuse-pv18
   4. 0.627  fiche-perceuse-visseuse-pv18 > Présentation
   5. 0.656  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille de veste ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
   1. 0.398  fiche-veste-softshell-hv > Guide des tailles ◀
   2. 0.656  fiche-veste-softshell-hv > Caractéristiques
   3. 0.673  fiche-veste-softshell-hv > Taille ne convenant pas
   4. 0.686  cgv > Article 9 – Échange de taille
   5. 0.722  fiche-veste-softshell-hv > Présentation

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
   1. 0.614  cgv > Article 11 – Données personnelles ◀
   2. 0.769  cgv > Article 1 – Objet et clientèle
   3. 0.807  cgv > Article 5 – Paiement
   4. 0.815  cgv > Article 4 – Commande
   5. 0.832  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   1. 0.365  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. 0.428  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. 0.455  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.461  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.515  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q21 ✅ rang 4
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison
   1. 0.647  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   2. 0.657  cgv > Article 8 – Produit défectueux
   3. 0.689  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. 0.699  cgv > Article 6 – Livraison ◀
   5. 0.744  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q22 ✅ rang 1
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   1. 0.464  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   2. 0.548  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. 0.570  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. 0.593  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.616  cgv > Article 9 – Échange de taille

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   1. 0.509  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   2. 0.551  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.599  cgv > Article 2 – Produits
   4. 0.626  cgv > Article 10 – Garanties > 10.2 Garantie légale
   5. 0.636  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q24 ✅ rang 1
   Q : la veste ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
   1. 0.564  fiche-veste-softshell-hv > Caractéristiques ◀
   2. 0.600  fiche-veste-softshell-hv > Garantie
   3. 0.624  fiche-veste-softshell-hv > Guide des tailles
   4. 0.632  fiche-veste-softshell-hv > Entretien
   5. 0.641  fiche-veste-softshell-hv > Présentation

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   1. 0.464  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. 0.550  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.571  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. 0.577  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.604  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q26 ✅ rang 2
   Q : la perceuse a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   1. 0.525  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. 0.555  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse ◀
   3. 0.571  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.574  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   5. 0.581  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q27 ❌ rang 12 (hors top 5)
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   1. 0.573  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.610  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   3. 0.624  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   4. 0.632  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.640  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q28 ✅ rang 1
   Q : les bande reflechissante de la veste tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
   1. 0.432  fiche-veste-softshell-hv > Entretien ◀
   2. 0.580  fiche-veste-softshell-hv > Garantie
   3. 0.635  fiche-veste-softshell-hv > Caractéristiques
   4. 0.679  fiche-veste-softshell-hv > Présentation
   5. 0.691  fiche-veste-softshell-hv > Guide des tailles

q29 ✅ rang 1
   Q : la veste sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
   1. 0.467  fiche-veste-softshell-hv > Garantie ◀
   2. 0.553  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.576  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.605  cgv > Article 9 – Échange de taille
   5. 0.667  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q30 ✅ rang 1
   Q : ou je range les batterie quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge
   1. 0.543  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. 0.716  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. 0.726  fiche-perceuse-visseuse-pv18 > Garantie
   4. 0.758  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.802  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   1. 0.588  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. 0.632  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.633  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   4. 0.655  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.668  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q32 ✅ rang 1
   Q : le prix de la veste
   attendu : fiche-veste-softshell-hv
   1. 0.621  fiche-veste-softshell-hv ◀
   2. 0.628  fiche-veste-softshell-hv > Garantie
   3. 0.652  fiche-veste-softshell-hv > Présentation
   4. 0.671  fiche-veste-softshell-hv > Guide des tailles
   5. 0.682  fiche-veste-softshell-hv > Caractéristiques

q33 ✅ rang 1
   Q : garantie batterie
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
   1. 0.525  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. 0.626  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.654  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.660  fiche-veste-softshell-hv > Garantie
   5. 0.668  fiche-perceuse-visseuse-pv18 > Batteries et charge

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison
   1. 0.650  cgv > Article 6 – Livraison ◀
   2. 0.715  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   3. 0.732  cgv > Article 3 – Prix
   4. 0.791  cgv > Article 9 – Échange de taille
   5. 0.812  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement

q35 ✅ rang 1
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
   1. 0.646  cgv > Article 12 – Droit applicable et litiges ◀
   2. 0.776  cgv > Article 8 – Produit défectueux
   3. 0.777  cgv > Article 4 – Commande
   4. 0.794  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.796  cgv

q36 ✅ rang 3
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille
   1. 0.595  fiche-veste-softshell-hv > Guide des tailles
   2. 0.628  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.681  cgv > Article 9 – Échange de taille ◀
   4. 0.795  fiche-veste-softshell-hv > Caractéristiques
   5. 0.795  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q37 ✅ rang 1
   Q : foret coincé dans le bois
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   1. 0.785  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. 0.834  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. 0.849  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.854  fiche-perceuse-visseuse-pv18 > Présentation
   5. 0.857  cgv > Article 10 – Garanties > 10.1 Garantie commerciale

q38 ✅ rang 1
   Q : réglage pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   1. 0.570  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   2. 0.664  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   3. 0.682  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.721  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   5. 0.727  fiche-perceuse-visseuse-pv18 > Présentation

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
   1. 0.620  cgv > Article 6 – Livraison
   2. 0.623  cgv > Article 4 – Commande
   3. 0.659  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. 0.659  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.675  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
   1. 0.525  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   2. 0.544  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.554  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.562  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.582  fiche-perceuse-visseuse-pv18

q41 ❌ rang 8 (hors top 5)
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux
   1. 0.681  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   2. 0.682  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. 0.721  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. 0.737  fiche-perceuse-visseuse-pv18 > Présentation
   5. 0.742  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q42 ❌ rang 6 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison
   1. 0.490  fiche-veste-softshell-hv > Garantie
   2. 0.497  fiche-veste-softshell-hv > Présentation
   3. 0.504  fiche-veste-softshell-hv > Caractéristiques
   4. 0.507  fiche-veste-softshell-hv
   5. 0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ rang 11 (hors top 5)
   Q : La perceuse est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   1. 0.641  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.654  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. 0.681  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. 0.693  fiche-perceuse-visseuse-pv18
   5. 0.696  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q44 ✅ rang 1
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille
   1. 0.495  cgv > Article 9 – Échange de taille ◀
   2. 0.515  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.611  fiche-veste-softshell-hv > Guide des tailles
   4. 0.618  fiche-veste-softshell-hv > Garantie
   5. 0.621  fiche-veste-softshell-hv > Entretien

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement
   1. 0.634  cgv > Article 5 – Paiement ◀
   2. 0.698  fiche-perceuse-visseuse-pv18 > Présentation
   3. 0.706  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.714  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. 0.718  fiche-perceuse-visseuse-pv18

q46 ✅ rang 2
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   1. 0.476  cgv > Article 9 – Échange de taille
   2. 0.498  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   3. 0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. 0.516  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.530  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q47 ✅ rang 5
   Q : Quand je visse, la perceuse fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   1. 0.628  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.643  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. 0.646  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   4. 0.651  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.657  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
   1. 0.514  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. 0.534  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.585  fiche-veste-softshell-hv > Garantie
   4. 0.593  fiche-perceuse-visseuse-pv18 > Garantie
   5. 0.689  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q49 ✅ rang 1
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
   1. 0.588  cgv > Article 1 – Objet et clientèle ◀
   2. 0.604  cgv > Article 4 – Commande
   3. 0.676  cgv
   4. 0.688  cgv > Article 2 – Produits
   5. 0.707  cgv > Article 3 – Prix

q50 ❌ rang 14 (hors top 5)
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   1. 0.666  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. 0.668  fiche-perceuse-visseuse-pv18 > Présentation
   3. 0.688  fiche-perceuse-visseuse-pv18 > Garantie
   4. 0.689  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.700  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
```
