- Commit : Merge branch 'initial-and-reformulated-queries-plus-rrf' (ecdd066) + modifications non commitées du backend
- Date : 2026-12-16 22:11:06
- Modèle : embeddinggemma:300m
- Commentaires : TODO

## Précédents résultats
```
══════════ Résultats ══════════
Recall@5 = 42/46 (91 %)
Ratées (hors top 5) : q05, q42, q43, q47
Exclues (pas de réponse attendue) : q09, q10, q39, q40
```

## Résultats
```
══════════ Résultats ══════════
profil          Recall@5       MRR    latence médiane
baseline        38/46 (82 %)   0.764  0.02 s
multiquery-rrf  42/46 (91 %)   0.804  1.16 s

Ratées (hors top 5)
baseline        q01, q03, q05, q27, q41, q42, q43, q50
multiquery-rrf  q05, q42, q43, q47

Exclues (pas de réponse attendue) : q09, q10, q39, q40
```

## Détails

### baseline
```
q01 ❌ rang 7 (hors top 5)
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
      score   dist.
   1. —       0.546  cgv > Article 9 – Échange de taille
   2. —       0.554  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   3. —       0.560  fiche-veste-softshell-hv > Garantie
   4. —       0.566  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. —       0.566  fiche-veste-softshell-hv > Taille ne convenant pas

q02 ✅ rang 2
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. —       0.561  fiche-veste-softshell-hv > Guide des tailles
   2. —       0.592  cgv > Article 9 – Échange de taille ◀
   3. —       0.606  fiche-veste-softshell-hv > Taille ne convenant pas
   4. —       0.698  fiche-veste-softshell-hv > Caractéristiques
   5. —       0.709  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q03 ❌ rang 9 (hors top 5)
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux
      score   dist.
   1. —       0.644  fiche-perceuse-visseuse-pv18 > Présentation
   2. —       0.655  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   3. —       0.663  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. —       0.680  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. —       0.684  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation

q04 ✅ rang 1
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. —       0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. —       0.481  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. —       0.572  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. —       0.591  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. —       0.608  fiche-perceuse-visseuse-pv18 > Consignes de sécurité

q05 ❌ rang 15 (hors top 5)
   Q : Notre perceuse a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. —       0.578  fiche-perceuse-visseuse-pv18 > Garantie
   2. —       0.615  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. —       0.630  fiche-perceuse-visseuse-pv18 > Présentation
   4. —       0.639  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   5. —       0.658  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q06 ✅ rang 1
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.596  cgv > Article 6 – Livraison ◀
   2. —       0.657  cgv > Article 3 – Prix
   3. —       0.688  cgv > Article 4 – Commande
   4. —       0.712  cgv > Article 5 – Paiement
   5. —       0.719  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q07 ✅ rang 1
   Q : Comment on met la perceuse en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. —       0.501  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. —       0.607  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. —       0.651  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. —       0.652  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. —       0.658  fiche-perceuse-visseuse-pv18 > Présentation

q08 ✅ rang 1
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. —       0.598  cgv > Article 1 – Objet et clientèle ◀
   2. —       0.674  cgv > Article 11 – Données personnelles
   3. —       0.704  cgv > Article 4 – Commande
   4. —       0.708  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. —       0.723  cgv > Article 12 – Droit applicable et litiges

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.494  fiche-perceuse-visseuse-pv18 > Garantie
   2. —       0.503  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. —       0.526  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. —       0.577  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. —       0.615  fiche-perceuse-visseuse-pv18 > Présentation

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.731  cgv > Article 5 – Paiement
   2. —       0.771  cgv > Article 3 – Prix
   3. —       0.776  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. —       0.779  cgv > Article 6 – Livraison
   5. —       0.788  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.607  cgv > Article 6 – Livraison ◀
   2. —       0.756  cgv > Article 3 – Prix
   3. —       0.756  cgv > Article 8 – Produit défectueux
   4. —       0.780  cgv > Article 9 – Échange de taille
   5. —       0.785  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.568  cgv > Article 6 – Livraison ◀
   2. —       0.634  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. —       0.660  cgv > Article 4 – Commande
   4. —       0.663  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. —       0.680  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement
      score   dist.
   1. —       0.631  cgv > Article 5 – Paiement ◀
   2. —       0.773  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. —       0.807  cgv > Article 4 – Commande
   4. —       0.819  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. —       0.846  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande
      score   dist.
   1. —       0.538  cgv > Article 4 – Commande ◀
   2. —       0.669  cgv > Article 6 – Livraison
   3. —       0.677  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. —       0.692  cgv > Article 2 – Produits
   5. —       0.701  cgv

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. —       0.246  fiche-veste-softshell-hv > Entretien ◀
   2. —       0.415  fiche-veste-softshell-hv > Présentation
   3. —       0.434  fiche-veste-softshell-hv > Garantie
   4. —       0.444  fiche-veste-softshell-hv > Caractéristiques
   5. —       0.487  fiche-veste-softshell-hv

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
      score   dist.
   1. —       0.348  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. —       0.529  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   3. —       0.533  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. —       0.537  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. —       0.542  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la perceuse ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
      score   dist.
   1. —       0.414  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. —       0.566  cgv > Article 2 – Produits
   3. —       0.619  fiche-perceuse-visseuse-pv18
   4. —       0.627  fiche-perceuse-visseuse-pv18 > Présentation
   5. —       0.656  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille de veste ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
      score   dist.
   1. —       0.398  fiche-veste-softshell-hv > Guide des tailles ◀
   2. —       0.656  fiche-veste-softshell-hv > Caractéristiques
   3. —       0.673  fiche-veste-softshell-hv > Taille ne convenant pas
   4. —       0.686  cgv > Article 9 – Échange de taille
   5. —       0.722  fiche-veste-softshell-hv > Présentation

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
      score   dist.
   1. —       0.614  cgv > Article 11 – Données personnelles ◀
   2. —       0.769  cgv > Article 1 – Objet et clientèle
   3. —       0.807  cgv > Article 5 – Paiement
   4. —       0.815  cgv > Article 4 – Commande
   5. —       0.832  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
      score   dist.
   1. —       0.365  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. —       0.428  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. —       0.455  fiche-perceuse-visseuse-pv18 > Présentation
   4. —       0.461  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. —       0.515  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q21 ✅ rang 4
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.647  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   2. —       0.657  cgv > Article 8 – Produit défectueux
   3. —       0.689  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. —       0.699  cgv > Article 6 – Livraison ◀
   5. —       0.744  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q22 ✅ rang 1
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
      score   dist.
   1. —       0.464  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   2. —       0.548  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. —       0.570  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. —       0.593  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. —       0.616  cgv > Article 9 – Échange de taille

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. —       0.509  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   2. —       0.551  fiche-perceuse-visseuse-pv18 > Garantie
   3. —       0.599  cgv > Article 2 – Produits
   4. —       0.626  cgv > Article 10 – Garanties > 10.2 Garantie légale
   5. —       0.636  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q24 ✅ rang 1
   Q : la veste ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
      score   dist.
   1. —       0.564  fiche-veste-softshell-hv > Caractéristiques ◀
   2. —       0.600  fiche-veste-softshell-hv > Garantie
   3. —       0.624  fiche-veste-softshell-hv > Guide des tailles
   4. —       0.632  fiche-veste-softshell-hv > Entretien
   5. —       0.641  fiche-veste-softshell-hv > Présentation

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
      score   dist.
   1. —       0.464  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. —       0.550  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. —       0.571  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. —       0.577  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. —       0.604  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q26 ✅ rang 2
   Q : la perceuse a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
      score   dist.
   1. —       0.525  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. —       0.555  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse ◀
   3. —       0.571  fiche-perceuse-visseuse-pv18 > Présentation
   4. —       0.574  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   5. —       0.581  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q27 ❌ rang 12 (hors top 5)
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
      score   dist.
   1. —       0.573  fiche-perceuse-visseuse-pv18 > Présentation
   2. —       0.610  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   3. —       0.624  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   4. —       0.632  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. —       0.640  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q28 ✅ rang 1
   Q : les bande reflechissante de la veste tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. —       0.432  fiche-veste-softshell-hv > Entretien ◀
   2. —       0.580  fiche-veste-softshell-hv > Garantie
   3. —       0.635  fiche-veste-softshell-hv > Caractéristiques
   4. —       0.679  fiche-veste-softshell-hv > Présentation
   5. —       0.691  fiche-veste-softshell-hv > Guide des tailles

q29 ✅ rang 1
   Q : la veste sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
      score   dist.
   1. —       0.467  fiche-veste-softshell-hv > Garantie ◀
   2. —       0.553  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. —       0.576  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. —       0.605  cgv > Article 9 – Échange de taille
   5. —       0.667  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q30 ✅ rang 1
   Q : ou je range les batterie quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge
      score   dist.
   1. —       0.543  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. —       0.716  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. —       0.726  fiche-perceuse-visseuse-pv18 > Garantie
   4. —       0.758  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. —       0.802  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
      score   dist.
   1. —       0.588  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. —       0.632  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. —       0.633  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   4. —       0.655  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. —       0.668  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q32 ✅ rang 1
   Q : le prix de la veste
   attendu : fiche-veste-softshell-hv
      score   dist.
   1. —       0.621  fiche-veste-softshell-hv ◀
   2. —       0.628  fiche-veste-softshell-hv > Garantie
   3. —       0.652  fiche-veste-softshell-hv > Présentation
   4. —       0.671  fiche-veste-softshell-hv > Guide des tailles
   5. —       0.682  fiche-veste-softshell-hv > Caractéristiques

q33 ✅ rang 1
   Q : garantie batterie
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. —       0.525  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. —       0.626  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. —       0.654  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. —       0.660  fiche-veste-softshell-hv > Garantie
   5. —       0.668  fiche-perceuse-visseuse-pv18 > Batteries et charge

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.650  cgv > Article 6 – Livraison ◀
   2. —       0.715  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   3. —       0.732  cgv > Article 3 – Prix
   4. —       0.791  cgv > Article 9 – Échange de taille
   5. —       0.812  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement

q35 ✅ rang 1
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
      score   dist.
   1. —       0.646  cgv > Article 12 – Droit applicable et litiges ◀
   2. —       0.776  cgv > Article 8 – Produit défectueux
   3. —       0.777  cgv > Article 4 – Commande
   4. —       0.794  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. —       0.796  cgv

q36 ✅ rang 3
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. —       0.595  fiche-veste-softshell-hv > Guide des tailles
   2. —       0.628  fiche-veste-softshell-hv > Taille ne convenant pas
   3. —       0.681  cgv > Article 9 – Échange de taille ◀
   4. —       0.795  fiche-veste-softshell-hv > Caractéristiques
   5. —       0.795  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q37 ✅ rang 1
   Q : foret coincé dans le bois
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. —       0.785  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. —       0.834  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. —       0.849  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. —       0.854  fiche-perceuse-visseuse-pv18 > Présentation
   5. —       0.857  cgv > Article 10 – Garanties > 10.1 Garantie commerciale

q38 ✅ rang 1
   Q : réglage pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. —       0.570  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   2. —       0.664  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   3. —       0.682  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. —       0.721  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   5. —       0.727  fiche-perceuse-visseuse-pv18 > Présentation

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.620  cgv > Article 6 – Livraison
   2. —       0.623  cgv > Article 4 – Commande
   3. —       0.659  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. —       0.659  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. —       0.675  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.525  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   2. —       0.544  fiche-perceuse-visseuse-pv18 > Garantie
   3. —       0.554  fiche-perceuse-visseuse-pv18 > Présentation
   4. —       0.562  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. —       0.582  fiche-perceuse-visseuse-pv18

q41 ❌ rang 8 (hors top 5)
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux
      score   dist.
   1. —       0.681  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   2. —       0.682  fiche-perceuse-visseuse-pv18 > Batteries et charge
   3. —       0.721  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. —       0.737  fiche-perceuse-visseuse-pv18 > Présentation
   5. —       0.742  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q42 ❌ rang 6 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. —       0.490  fiche-veste-softshell-hv > Garantie
   2. —       0.497  fiche-veste-softshell-hv > Présentation
   3. —       0.504  fiche-veste-softshell-hv > Caractéristiques
   4. —       0.507  fiche-veste-softshell-hv
   5. —       0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ rang 11 (hors top 5)
   Q : La perceuse est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. —       0.641  fiche-perceuse-visseuse-pv18 > Présentation
   2. —       0.654  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. —       0.681  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. —       0.693  fiche-perceuse-visseuse-pv18
   5. —       0.696  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q44 ✅ rang 1
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. —       0.495  cgv > Article 9 – Échange de taille ◀
   2. —       0.515  fiche-veste-softshell-hv > Taille ne convenant pas
   3. —       0.611  fiche-veste-softshell-hv > Guide des tailles
   4. —       0.618  fiche-veste-softshell-hv > Garantie
   5. —       0.621  fiche-veste-softshell-hv > Entretien

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement
      score   dist.
   1. —       0.634  cgv > Article 5 – Paiement ◀
   2. —       0.698  fiche-perceuse-visseuse-pv18 > Présentation
   3. —       0.706  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. —       0.714  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   5. —       0.718  fiche-perceuse-visseuse-pv18

q46 ✅ rang 2
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
      score   dist.
   1. —       0.476  cgv > Article 9 – Échange de taille
   2. —       0.498  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   3. —       0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. —       0.516  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. —       0.530  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q47 ✅ rang 5
   Q : Quand je visse, la perceuse fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. —       0.628  fiche-perceuse-visseuse-pv18 > Présentation
   2. —       0.643  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. —       0.646  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   4. —       0.651  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. —       0.657  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. —       0.514  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. —       0.534  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. —       0.585  fiche-veste-softshell-hv > Garantie
   4. —       0.593  fiche-perceuse-visseuse-pv18 > Garantie
   5. —       0.689  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q49 ✅ rang 1
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. —       0.588  cgv > Article 1 – Objet et clientèle ◀
   2. —       0.604  cgv > Article 4 – Commande
   3. —       0.676  cgv
   4. —       0.688  cgv > Article 2 – Produits
   5. —       0.707  cgv > Article 3 – Prix

q50 ❌ rang 14 (hors top 5)
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
      score   dist.
   1. —       0.666  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. —       0.668  fiche-perceuse-visseuse-pv18 > Présentation
   3. —       0.688  fiche-perceuse-visseuse-pv18 > Garantie
   4. —       0.689  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. —       0.700  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
```

### multiquery-rrf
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

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0328  0.605  cgv > Article 6 – Livraison ◀
   2. 0.0323  0.739  cgv > Article 3 – Prix
   3. 0.0317  0.753  cgv > Article 8 – Produit défectueux
   4. 0.0310  0.775  cgv > Article 9 – Échange de taille
   5. 0.0305  0.778  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0328  0.565  cgv > Article 6 – Livraison ◀
   2. 0.0323  0.629  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0315  0.659  cgv > Article 4 – Commande
   4. 0.0315  0.659  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.674  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement
      score   dist.
   1. 0.0328  0.609  cgv > Article 5 – Paiement ◀
   2. 0.0320  0.684  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0320  0.620  cgv > Article 4 – Commande
   4. 0.0308  0.767  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0308  0.706  cgv > Article 6 – Livraison

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande
      score   dist.
   1. 0.0328  0.464  cgv > Article 4 – Commande ◀
   2. 0.0318  0.587  cgv > Article 6 – Livraison
   3. 0.0315  0.571  cgv
   4. 0.0310  0.626  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0310  0.579  cgv > Article 1 – Objet et clientèle

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.246  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0323  0.408  fiche-veste-softshell-hv > Présentation
   3. 0.0317  0.434  fiche-veste-softshell-hv > Garantie
   4. 0.0313  0.444  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0308  0.471  fiche-veste-softshell-hv

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
      score   dist.
   1. 0.0328  0.342  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. 0.0323  0.527  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   3. 0.0315  0.533  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   4. 0.0315  0.532  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.0308  0.542  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la perceuse ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
      score   dist.
   1. 0.0325  0.408  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. 0.0325  0.408  cgv > Article 2 – Produits
   3. 0.0313  0.604  fiche-perceuse-visseuse-pv18
   4. 0.0305  0.610  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.0303  0.627  fiche-perceuse-visseuse-pv18 > Présentation

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille de veste ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
      score   dist.
   1. 0.0328  0.398  fiche-veste-softshell-hv > Guide des tailles ◀
   2. 0.0318  0.568  cgv > Article 9 – Échange de taille
   3. 0.0317  0.600  fiche-veste-softshell-hv > Taille ne convenant pas
   4. 0.0315  0.656  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0303  0.734  fiche-veste-softshell-hv

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
      score   dist.
   1. 0.0328  0.575  cgv > Article 11 – Données personnelles ◀
   2. 0.0323  0.769  cgv > Article 1 – Objet et clientèle
   3. 0.0315  0.815  cgv > Article 4 – Commande
   4. 0.0308  0.807  cgv > Article 5 – Paiement
   5. 0.0303  0.831  cgv

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
      score   dist.
   1. 0.0328  0.326  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. 0.0323  0.428  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   3. 0.0317  0.455  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0313  0.461  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.0308  0.497  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q21 ✅ rang 4
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0325  0.626  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   2. 0.0325  0.589  cgv > Article 8 – Produit défectueux
   3. 0.0315  0.663  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. 0.0315  0.628  cgv > Article 6 – Livraison ◀
   5. 0.0303  0.689  cgv > Article 12 – Droit applicable et litiges

q22 ✅ rang 1
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
      score   dist.
   1. 0.0328  0.413  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   2. 0.0323  0.466  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. 0.0317  0.492  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. 0.0313  0.512  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0308  0.577  cgv > Article 9 – Échange de taille

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. 0.0328  0.509  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   2. 0.0323  0.551  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0317  0.578  cgv > Article 2 – Produits
   4. 0.0313  0.581  cgv > Article 10 – Garanties > 10.2 Garantie légale
   5. 0.0308  0.618  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q24 ✅ rang 1
   Q : la veste ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
      score   dist.
   1. 0.0328  0.561  fiche-veste-softshell-hv > Caractéristiques ◀
   2. 0.0323  0.600  fiche-veste-softshell-hv > Garantie
   3. 0.0315  0.624  fiche-veste-softshell-hv > Guide des tailles
   4. 0.0313  0.641  fiche-veste-softshell-hv > Présentation
   5. 0.0310  0.632  fiche-veste-softshell-hv > Entretien

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
      score   dist.
   1. 0.0328  0.400  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. 0.0320  0.529  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0320  0.529  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   4. 0.0313  0.553  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0308  0.604  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q26 ✅ rang 2
   Q : la perceuse a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
      score   dist.
   1. 0.0325  0.525  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. 0.0325  0.478  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse ◀
   3. 0.0315  0.571  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0310  0.575  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   5. 0.0310  0.574  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple

q27 ✅ rang 4
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
      score   dist.
   1. 0.0309  0.464  cgv > Article 9 – Échange de taille
   2. 0.0304  0.610  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   3. 0.0298  0.554  fiche-veste-softshell-hv > Taille ne convenant pas
   4. 0.0298  0.563  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange ◀
   5. 0.0284  0.713  fiche-veste-softshell-hv > Guide des tailles

q28 ✅ rang 1
   Q : les bande reflechissante de la veste tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.432  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0323  0.580  fiche-veste-softshell-hv > Garantie
   3. 0.0301  0.705  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   4. 0.0299  0.698  cgv > Article 9 – Échange de taille
   5. 0.0292  0.635  fiche-veste-softshell-hv > Caractéristiques

q29 ✅ rang 1
   Q : la veste sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
      score   dist.
   1. 0.0328  0.467  fiche-veste-softshell-hv > Garantie ◀
   2. 0.0320  0.553  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.0320  0.516  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.0310  0.605  cgv > Article 9 – Échange de taille
   5. 0.0305  0.665  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q30 ✅ rang 1
   Q : ou je range les batterie quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge
      score   dist.
   1. 0.0328  0.522  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. 0.0320  0.716  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   3. 0.0320  0.723  fiche-perceuse-visseuse-pv18 > Garantie
   4. 0.0310  0.758  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.0310  0.802  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
      score   dist.
   1. 0.0328  0.427  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. 0.0320  0.475  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. 0.0318  0.507  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   4. 0.0315  0.506  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0308  0.537  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q32 ✅ rang 1
   Q : le prix de la veste
   attendu : fiche-veste-softshell-hv
      score   dist.
   1. 0.0325  0.621  fiche-veste-softshell-hv ◀
   2. 0.0325  0.628  fiche-veste-softshell-hv > Garantie
   3. 0.0317  0.644  fiche-veste-softshell-hv > Présentation
   4. 0.0313  0.671  fiche-veste-softshell-hv > Guide des tailles
   5. 0.0308  0.682  fiche-veste-softshell-hv > Caractéristiques

q33 ✅ rang 1
   Q : garantie batterie
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0325  0.525  fiche-perceuse-visseuse-pv18 > Garantie ◀
   2. 0.0323  0.525  cgv > Article 10 – Garanties > 10.2 Garantie légale
   3. 0.0320  0.598  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   4. 0.0308  0.660  fiche-veste-softshell-hv > Garantie
   5. 0.0306  0.651  cgv > Article 8 – Produit défectueux

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0328  0.519  cgv > Article 6 – Livraison ◀
   2. 0.0320  0.679  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   3. 0.0320  0.636  cgv > Article 3 – Prix
   4. 0.0310  0.722  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   5. 0.0306  0.760  cgv > Article 9 – Échange de taille

q35 ✅ rang 2
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
      score   dist.
   1. 0.0323  0.543  cgv > Article 8 – Produit défectueux
   2. 0.0320  0.615  cgv > Article 12 – Droit applicable et litiges ◀
   3. 0.0313  0.510  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.0306  0.713  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0298  0.608  cgv > Article 10 – Garanties > 10.1 Garantie commerciale

q36 ✅ rang 1
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. 0.0323  0.498  cgv > Article 9 – Échange de taille ◀
   2. 0.0320  0.578  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.0318  0.595  fiche-veste-softshell-hv > Guide des tailles
   4. 0.0315  0.565  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.732  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q37 ✅ rang 2
   Q : foret coincé dans le bois
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0318  0.617  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   2. 0.0315  0.728  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   3. 0.0313  0.716  cgv > Article 10 – Garanties > 10.2 Garantie légale
   4. 0.0308  0.674  cgv > Article 8 – Produit défectueux
   5. 0.0303  0.761  fiche-perceuse-visseuse-pv18 > Présentation

q38 ✅ rang 1
   Q : réglage pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. 0.0328  0.551  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   2. 0.0323  0.623  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   3. 0.0315  0.668  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.0315  0.657  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   5. 0.0308  0.696  fiche-perceuse-visseuse-pv18 > Présentation

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0323  0.608  cgv > Article 6 – Livraison
   2. 0.0323  0.555  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0318  0.617  cgv > Article 4 – Commande
   4. 0.0318  0.601  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0305  0.627  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0328  0.509  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   2. 0.0323  0.520  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0315  0.536  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.0313  0.554  fiche-perceuse-visseuse-pv18 > Présentation
   5. 0.0308  0.547  fiche-perceuse-visseuse-pv18 > Batteries et charge

q41 ✅ rang 1
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux
      score   dist.
   1. 0.0311  0.493  cgv > Article 8 – Produit défectueux ◀
   2. 0.0300  0.568  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.0296  0.700  fiche-perceuse-visseuse-pv18 > Garantie
   4. 0.0289  0.638  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0282  0.724  cgv > Article 2 – Produits

q42 ❌ rang 7 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison
      score   dist.
   1. 0.0325  0.452  fiche-veste-softshell-hv > Présentation
   2. 0.0323  0.464  fiche-veste-softshell-hv > Garantie
   3. 0.0318  0.454  fiche-veste-softshell-hv
   4. 0.0315  0.471  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0308  0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ rang 6 (hors top 5)
   Q : La perceuse est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. 0.0323  0.641  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.0313  0.660  fiche-perceuse-visseuse-pv18
   3. 0.0310  0.678  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   4. 0.0308  0.654  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
   5. 0.0303  0.606  cgv > Article 8 – Produit défectueux

q44 ✅ rang 1
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. 0.0328  0.475  cgv > Article 9 – Échange de taille ◀
   2. 0.0323  0.515  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.0313  0.611  fiche-veste-softshell-hv > Guide des tailles
   4. 0.0306  0.575  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0299  0.718  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement
      score   dist.
   1. 0.0328  0.596  cgv > Article 5 – Paiement ◀
   2. 0.0300  0.640  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0295  0.620  cgv > Article 6 – Livraison
   4. 0.0287  0.706  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. 0.0287  0.736  cgv > Article 4 – Commande

q46 ✅ rang 2
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
      score   dist.
   1. 0.0325  0.476  cgv > Article 9 – Échange de taille
   2. 0.0325  0.444  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   3. 0.0317  0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. 0.0313  0.516  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.529  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi

q47 ❌ rang 10 (hors top 5)
   Q : Quand je visse, la perceuse fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. 0.0307  0.628  fiche-perceuse-visseuse-pv18 > Présentation
   2. 0.0306  0.646  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   3. 0.0306  0.689  fiche-perceuse-visseuse-pv18
   4. 0.0306  0.651  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
   5. 0.0303  0.670  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0328  0.421  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. 0.0323  0.502  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.0317  0.585  fiche-veste-softshell-hv > Garantie
   4. 0.0313  0.593  fiche-perceuse-visseuse-pv18 > Garantie
   5. 0.0308  0.680  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q49 ✅ rang 1
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0328  0.588  cgv > Article 1 – Objet et clientèle ◀
   2. 0.0323  0.604  cgv > Article 4 – Commande
   3. 0.0315  0.654  cgv > Article 2 – Produits
   4. 0.0313  0.676  cgv
   5. 0.0308  0.681  cgv > Article 11 – Données personnelles

q50 ✅ rang 3
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
      score   dist.
   1. 0.0304  0.551  cgv > Article 9 – Échange de taille
   2. 0.0302  0.684  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0299  0.528  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange ◀
   4. 0.0295  0.596  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0292  0.642  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
```
