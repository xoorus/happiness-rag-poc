- Commit : feat: fetching metrics with qwen3:8b model (5ae44d9) + modifications non commitées du backend
- Date : 2026-12-23 18:02:06
- Modèle : embeddinggemma:300m
- Questions : questions.yaml
- Commentaires : TODO

## Précédents résultats
```
══════════ Résultats ══════════
profil          Recall@5       MRR    latence médiane
baseline        39/46 (84 %)   0.734  0.02 s
hybrid-rrf      35/46 (76 %)   0.679  0.04 s
multiquery-rrf  41/46 (89 %)   0.760  0.50 s

Ratées (hors top 5)
baseline        q03, q05, q27, q36, q42, q43, q50
hybrid-rrf      q02, q03, q05, q07, q21, q26, q27, q36, q42, q43, q44
multiquery-rrf  q03, q05, q27, q42, q43

Exclues (pas de réponse attendue) : q09, q10, q39, q40
```

## Résultats
```
══════════ Résultats ══════════
profil          Recall@5       MRR    latence médiane
baseline        39/46 (84 %)   0.734  0.02 s
hybrid-rrf      35/46 (76 %)   0.679  0.04 s
multiquery-rrf  41/46 (89 %)   0.780  0.32 s

Ratées (hors top 5)
baseline        q03, q05, q27, q36, q42, q43, q50
hybrid-rrf      q02, q03, q05, q07, q21, q26, q27, q36, q42, q43, q44
multiquery-rrf  q03, q05, q27, q42, q43

Exclues (pas de réponse attendue) : q09, q10, q39, q40
```

## Détails

### baseline
```
q01 ✅ rang 1
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. —       0.440  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   2. —       0.544  guide-retour > Pourquoi un retour peut être refusé
   3. —       0.546  cgv > Article 9 – Échange de taille
   4. —       0.551  guide-retour > Étape 1 : prévenir le service client
   5. —       0.554  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q02 ✅ rang 3
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. —       0.535  fiche-parka-hiver-hv > Guide des tailles
   2. —       0.561  fiche-veste-softshell-hv > Guide des tailles
   3. —       0.592  cgv > Article 9 – Échange de taille ◀
   4. —       0.606  fiche-veste-softshell-hv > Taille ne convenant pas
   5. —       0.610  fiche-veste-softshell-basic > Guide des tailles

q03 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux + depannage-outils-sans-fil > L'outil ne démarre pas
      score   dist.
   1. —       0.497  depannage-outils-sans-fil > L'outil ne démarre pas ◀
   2. —       0.512  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   3. —       0.542  depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide
   4. —       0.569  depannage-outils-sans-fil > L'outil s'arrête en plein travail
   5. —       0.604  depannage-outils-sans-fil > La batterie ne charge pas

q04 ✅ rang 2
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. —       0.451  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. —       0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
   3. —       0.480  fiche-perceuse-visseuse-pv18 > Batteries et charge
   4. —       0.489  fiche-batteries-chargeurs-18v > Compatibilité
   5. —       0.512  fiche-perceuse-visseuse-pv12 > Batteries et charge

q05 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. —       0.517  fiche-perceuse-visseuse-pv18 > Garantie
   2. —       0.521  fiche-perceuse-visseuse-pv18-pro > Garantie
   3. —       0.581  fiche-ponceuse-delta-pd18 > Garantie
   4. —       0.594  fiche-perceuse-visseuse-pv18-pro > Entretien
   5. —       0.606  fiche-perceuse-visseuse-pv12 > Garantie

q06 ✅ rang 1
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. —       0.499  faq-commande-livraison > Combien coûte la livraison ? ◀
   2. —       0.596  cgv > Article 6 – Livraison ◀
   3. —       0.623  faq-commande-livraison > Quand suis-je débité ?
   4. —       0.634  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   5. —       0.646  guide-retour > Étape 4 : contrôle et remboursement

q07 ✅ rang 1
   Q : Comment on met la PV-18 en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. —       0.427  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. —       0.535  fiche-perceuse-visseuse-pv12 > Utilisation > Inverseur du sens de rotation
   3. —       0.542  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale
   4. —       0.543  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   5. —       0.550  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple

q08 ✅ rang 1
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. —       0.598  cgv > Article 1 – Objet et clientèle ◀
   2. —       0.673  cgv > Article 11 – Données personnelles
   3. —       0.704  cgv > Article 4 – Commande
   4. —       0.708  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. —       0.712  faq-commande-livraison > Comment créer un compte pour commander ?

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.489  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. —       0.494  fiche-perceuse-visseuse-pv18 > Garantie
   3. —       0.502  fiche-perceuse-visseuse-pv18 > Batteries et charge
   4. —       0.509  fiche-batteries-chargeurs-18v > Compatibilité
   5. —       0.524  fiche-perceuse-visseuse-pv12 > Batteries et charge

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.696  faq-commande-livraison > Quand suis-je débité ?
   2. —       0.709  faq-commande-livraison > Combien coûte la livraison ?
   3. —       0.731  cgv > Article 5 – Paiement
   4. —       0.739  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   5. —       0.752  guide-retour > Étape 4 : contrôle et remboursement

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Où livrez-vous ?
      score   dist.
   1. —       0.594  faq-commande-livraison > Où livrez-vous ? ◀
   2. —       0.607  cgv > Article 6 – Livraison ◀
   3. —       0.643  faq-commande-livraison > Combien coûte la livraison ?
   4. —       0.650  faq-commande-livraison > Combien de temps met le colis ?
   5. —       0.666  faq-commande-livraison > Je ne serai pas là pour recevoir le colis

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien de temps met le colis ?
      score   dist.
   1. —       0.399  faq-commande-livraison > Combien de temps met le colis ? ◀
   2. —       0.410  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   3. —       0.411  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. —       0.497  faq-commande-livraison > Quand suis-je débité ?
   5. —       0.544  faq-commande-livraison > Comment suivre mon colis ?

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Quand suis-je débité ?
      score   dist.
   1. —       0.484  faq-commande-livraison > Quand suis-je débité ? ◀
   2. —       0.618  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   3. —       0.631  cgv > Article 5 – Paiement ◀
   4. —       0.694  guide-retour > Étape 4 : contrôle et remboursement
   5. —       0.773  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande | faq-commande-livraison > Comment créer un compte pour commander ?
      score   dist.
   1. —       0.474  faq-commande-livraison > Comment créer un compte pour commander ? ◀
   2. —       0.538  cgv > Article 4 – Commande ◀
   3. —       0.541  guide-retour > Étape 1 : prévenir le service client
   4. —       0.594  faq-commande-livraison > Combien coûte la livraison ?
   5. —       0.605  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. —       0.247  fiche-veste-softshell-hv > Entretien ◀
   2. —       0.318  fiche-veste-softshell-basic > Entretien
   3. —       0.361  fiche-parka-hiver-hv > Entretien
   4. —       0.374  fiche-pantalon-travail > Entretien
   5. —       0.402  fiche-gants-anti-coupure > Entretien

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
      score   dist.
   1. —       0.347  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. —       0.392  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. —       0.513  fiche-perceuse-percussion-pp750 > Présentation
   4. —       0.517  fiche-batteries-chargeurs-18v > Compatibilité
   5. —       0.529  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
      score   dist.
   1. —       0.404  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. —       0.435  fiche-perceuse-visseuse-pv18-pro > Contenu du coffret
   3. —       0.527  fiche-perceuse-visseuse-pv12 > Contenu du coffret
   4. —       0.562  fiche-visseuse-chocs-vc18 > Contenu de l'emballage
   5. —       0.572  fiche-perceuse-visseuse-pv18

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
      score   dist.
   1. —       0.331  fiche-veste-softshell-hv > Guide des tailles ◀
   2. —       0.385  fiche-veste-softshell-basic > Guide des tailles
   3. —       0.447  fiche-parka-hiver-hv > Guide des tailles
   4. —       0.452  fiche-pantalon-travail > Guide des tailles
   5. —       0.500  fiche-veste-softshell-hv > Caractéristiques

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
      score   dist.
   1. —       0.615  cgv > Article 11 – Données personnelles ◀
   2. —       0.756  faq-commande-livraison > Comment créer un compte pour commander ?
   3. —       0.770  cgv > Article 1 – Objet et clientèle
   4. —       0.807  cgv > Article 5 – Paiement
   5. —       0.808  guide-retour > Étape 1 : prévenir le service client

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
      score   dist.
   1. —       0.365  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. —       0.402  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
   3. —       0.428  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   4. —       0.429  fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir le réglage de couple
   5. —       0.434  fiche-perceuse-visseuse-pv12 > Caractéristiques techniques

q21 ✅ rang 1
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
      score   dist.
   1. —       0.485  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose ◀
   2. —       0.493  faq-commande-livraison > Je me suis trompé dans ma commande
   3. —       0.567  guide-retour > Étape 2 : préparer le colis
   4. —       0.576  guide-retour > Étape 3 : envoyer le colis
   5. —       0.605  guide-retour > Étape 1 : prévenir le service client

q22 ✅ rang 2
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. —       0.453  guide-retour > Quel retour est possible, et jusqu'à quand ?
   2. —       0.464  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   3. —       0.521  guide-retour > Étape 4 : contrôle et remboursement ◀
   4. —       0.548  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. —       0.570  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale | fiche-coffret-forets > Garantie
      score   dist.
   1. —       0.407  fiche-coffret-forets > Garantie ◀
   2. —       0.488  fiche-perceuse-percussion-pp750 > Garantie
   3. —       0.509  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   4. —       0.531  fiche-tournevis-isoles-1000v > Garantie
   5. —       0.545  fiche-ponceuse-delta-pd18 > Garantie

q24 ✅ rang 1
   Q : la veste hapi wear pro ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
      score   dist.
   1. —       0.324  fiche-veste-softshell-hv > Caractéristiques ◀
   2. —       0.351  fiche-veste-softshell-hv > Présentation
   3. —       0.365  fiche-veste-softshell-hv > Garantie
   4. —       0.406  fiche-parka-hiver-hv > Caractéristiques
   5. —       0.418  fiche-veste-softshell-hv > Entretien

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi | guide-retour > Étape 3 : envoyer le colis
      score   dist.
   1. —       0.464  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. —       0.550  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. —       0.563  guide-retour > Étape 4 : contrôle et remboursement
   4. —       0.566  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. —       0.568  guide-retour > Étape 3 : envoyer le colis ◀

q26 ✅ rang 5
   Q : la pv18 a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
      score   dist.
   1. —       0.528  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. —       0.543  fiche-perceuse-visseuse-pv18 > Contenu du coffret
   3. —       0.549  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   4. —       0.549  fiche-batteries-chargeurs-18v > Compatibilité
   5. —       0.557  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse ◀

q27 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. —       0.574  fiche-perceuse-visseuse-pv18 > Présentation
   2. —       0.576  fiche-coffret-forets > Affûtage et durée de vie
   3. —       0.576  fiche-coffret-forets > Quel foret pour quel matériau
   4. —       0.584  fiche-perceuse-percussion-pp750 > Présentation
   5. —       0.586  fiche-perceuse-visseuse-pv18-pro > Présentation

q28 ✅ rang 1
   Q : les bande reflechissante de la hapi wear pro tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. —       0.347  fiche-veste-softshell-hv > Entretien ◀
   2. —       0.494  fiche-veste-softshell-hv > Garantie
   3. —       0.502  fiche-gants-anti-coupure > Entretien
   4. —       0.503  fiche-veste-softshell-hv > Caractéristiques
   5. —       0.504  fiche-parka-hiver-hv > Entretien

q29 ✅ rang 1
   Q : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
      score   dist.
   1. —       0.333  fiche-veste-softshell-hv > Garantie ◀
   2. —       0.391  fiche-perceuse-visseuse-pv18-pro > Garantie
   3. —       0.420  fiche-veste-softshell-basic > Garantie
   4. —       0.441  fiche-pantalon-travail > Garantie
   5. —       0.452  fiche-perceuse-percussion-pp750 > Garantie

q30 ✅ rang 1
   Q : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge | fiche-batteries-chargeurs-18v > Stockage et durée de vie
      score   dist.
   1. —       0.466  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. —       0.479  fiche-batteries-chargeurs-18v > Compatibilité
   3. —       0.512  fiche-perceuse-visseuse-pv12 > Batteries et charge
   4. —       0.519  fiche-batteries-chargeurs-18v > Stockage et durée de vie ◀
   5. —       0.543  fiche-perceuse-visseuse-pv18 > Garantie

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour | guide-retour > Quel retour est possible, et jusqu'à quand ? | guide-retour > Étape 1 : prévenir le service client
      score   dist.
   1. —       0.588  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. —       0.589  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   3. —       0.620  guide-retour > Pourquoi un retour peut être refusé
   4. —       0.624  guide-retour > Étape 2 : préparer le colis
   5. —       0.632  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement

q32 ✅ rang 2
   Q : le prix de la veste hapi wear pro
   attendu : fiche-veste-softshell-hv
      score   dist.
   1. —       0.326  fiche-veste-softshell-hv > Présentation
   2. —       0.330  fiche-veste-softshell-hv ◀
   3. —       0.394  fiche-veste-softshell-hv > Caractéristiques
   4. —       0.395  fiche-veste-softshell-basic
   5. —       0.400  fiche-veste-softshell-hv > Garantie

q33 ✅ rang 2
   Q : garantie batterie pv18
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. —       0.378  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. —       0.380  fiche-perceuse-visseuse-pv18 > Garantie ◀
   3. —       0.464  fiche-perceuse-visseuse-pv12 > Garantie
   4. —       0.487  fiche-batteries-chargeurs-18v > Garantie
   5. —       0.490  fiche-batteries-chargeurs-18v > Compatibilité

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. —       0.552  faq-commande-livraison > Combien coûte la livraison ? ◀
   2. —       0.651  cgv > Article 6 – Livraison ◀
   3. —       0.683  guide-retour > Étape 3 : envoyer le colis
   4. —       0.716  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   5. —       0.716  faq-commande-livraison > Combien de temps met le colis ?

q35 ✅ rang 1
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
      score   dist.
   1. —       0.646  cgv > Article 12 – Droit applicable et litiges ◀
   2. —       0.772  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
   3. —       0.777  cgv > Article 8 – Produit défectueux
   4. —       0.777  cgv > Article 4 – Commande
   5. —       0.783  depannage-outils-sans-fil > Ça claque et la vis n'avance plus

q36 ❌ rang 9 (hors top 5)
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. —       0.590  fiche-parka-hiver-hv > Guide des tailles
   2. —       0.596  fiche-veste-softshell-hv > Guide des tailles
   3. —       0.624  fiche-gants-anti-coupure > Guide des tailles
   4. —       0.628  fiche-veste-softshell-hv > Taille ne convenant pas
   5. —       0.631  fiche-pantalon-travail > Guide des tailles

q37 ✅ rang 3
   Q : foret coincé dans le bois avec la pv18
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. —       0.557  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale
   2. —       0.574  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   3. —       0.577  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   4. —       0.578  fiche-perceuse-visseuse-pv18 > Présentation
   5. —       0.593  fiche-perceuse-visseuse-pv18-pro > Présentation

q38 ✅ rang 2
   Q : réglage pv18 pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. —       0.447  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   2. —       0.460  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   3. —       0.511  fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir la vitesse
   4. —       0.523  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   5. —       0.525  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.563  faq-commande-livraison > Je me suis trompé dans ma commande
   2. —       0.568  faq-commande-livraison > Quand suis-je débité ?
   3. —       0.569  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   4. —       0.592  guide-retour > Étape 1 : prévenir le service client
   5. —       0.604  guide-retour > Étape 4 : contrôle et remboursement

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. —       0.340  fiche-batteries-chargeurs-18v > Compatibilité
   2. —       0.367  fiche-visseuse-chocs-vc18 > Batteries compatibles
   3. —       0.442  fiche-perceuse-visseuse-pv12 > Batteries et charge
   4. —       0.465  fiche-ponceuse-delta-pd18 > Batteries compatibles
   5. —       0.525  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q41 ✅ rang 1
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux | depannage-outils-sans-fil > Odeur de brûlé ou fumée
      score   dist.
   1. —       0.490  depannage-outils-sans-fil > Odeur de brûlé ou fumée ◀
   2. —       0.569  depannage-outils-sans-fil > La batterie ne charge pas
   3. —       0.598  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   4. —       0.616  depannage-outils-sans-fil > L'outil s'arrête en plein travail
   5. —       0.619  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q42 ❌ rang 6 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. —       0.490  fiche-veste-softshell-hv > Garantie
   2. —       0.498  fiche-veste-softshell-hv > Présentation
   3. —       0.504  fiche-veste-softshell-hv > Caractéristiques
   4. —       0.507  fiche-veste-softshell-hv
   5. —       0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. —       0.590  fiche-batteries-chargeurs-18v > Compatibilité
   2. —       0.616  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   3. —       0.633  fiche-perceuse-visseuse-pv18 > Présentation
   4. —       0.639  fiche-perceuse-visseuse-pv18-pro > Présentation
   5. —       0.642  fiche-perceuse-visseuse-pv18-pro > Garantie

q44 ✅ rang 1
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Pourquoi un retour peut être refusé
      score   dist.
   1. —       0.495  cgv > Article 9 – Échange de taille ◀
   2. —       0.516  fiche-veste-softshell-hv > Taille ne convenant pas
   3. —       0.553  fiche-veste-softshell-basic > Taille ne convenant pas
   4. —       0.579  fiche-pantalon-travail > Régler la longueur
   5. —       0.608  guide-retour > Quel retour est possible, et jusqu'à quand ?

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
      score   dist.
   1. —       0.435  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ? ◀
   2. —       0.518  faq-commande-livraison > Quand suis-je débité ?
   3. —       0.601  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   4. —       0.633  cgv > Article 5 – Paiement ◀
   5. —       0.663  guide-retour > Étape 4 : contrôle et remboursement

q46 ✅ rang 1
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. —       0.419  guide-retour > Étape 4 : contrôle et remboursement ◀
   2. —       0.449  guide-retour > Quel retour est possible, et jusqu'à quand ?
   3. —       0.476  cgv > Article 9 – Échange de taille
   4. —       0.499  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   5. —       0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q47 ✅ rang 2
   Q : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple | depannage-outils-sans-fil > Ça claque et la vis n'avance plus
      score   dist.
   1. —       0.445  fiche-visseuse-chocs-vc18 > Utilisation > Bruit pendant le vissage
   2. —       0.477  depannage-outils-sans-fil > Ça claque et la vis n'avance plus ◀
   3. —       0.521  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   4. —       0.541  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   5. —       0.545  fiche-perceuse-visseuse-pv18 > Présentation

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. —       0.514  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. —       0.535  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. —       0.567  fiche-perceuse-visseuse-pv18-pro > Garantie
   4. —       0.568  fiche-batteries-chargeurs-18v > Garantie
   5. —       0.570  fiche-veste-softshell-basic > Garantie

q49 ✅ rang 2
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. —       0.570  faq-commande-livraison > Comment créer un compte pour commander ?
   2. —       0.588  cgv > Article 1 – Objet et clientèle ◀
   3. —       0.605  cgv > Article 4 – Commande
   4. —       0.676  cgv
   5. —       0.689  cgv > Article 2 – Produits

q50 ❌ rang 10 (hors top 5)
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. —       0.633  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   2. —       0.658  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
   3. —       0.661  fiche-perceuse-visseuse-pv18-pro > Présentation
   4. —       0.661  fiche-ponceuse-delta-pd18 > Présentation
   5. —       0.667  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
```

### hybrid-rrf
```
q01 ✅ rang 1
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0318  0.440  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   2. 0.0308  0.560  fiche-veste-softshell-hv > Garantie
   3. 0.0298  0.544  guide-retour > Pourquoi un retour peut être refusé
   4. 0.0296  0.566  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0296  0.583  fiche-veste-softshell-basic > Garantie

q02 ❌ rang 7 (hors top 5)
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. 0.0325  0.561  fiche-veste-softshell-hv > Guide des tailles
   2. 0.0313  0.610  fiche-veste-softshell-basic > Guide des tailles
   3. 0.0288  0.705  fiche-veste-softshell-basic > Personnalisation
   4. 0.0273  0.712  fiche-veste-softshell-hv > Entretien
   5. 0.0164  0.535  fiche-parka-hiver-hv > Guide des tailles

q03 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux + depannage-outils-sans-fil > L'outil ne démarre pas
      score   dist.
   1. 0.0320  0.497  depannage-outils-sans-fil > L'outil ne démarre pas ◀
   2. 0.0303  0.604  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   3. 0.0297  0.629  fiche-perceuse-percussion-pp750 > Utilisation > Activer la percussion
   4. 0.0270  0.637  fiche-perceuse-percussion-pp750 > Contenu du coffret
   5. 0.0263  0.644  fiche-perceuse-visseuse-pv18 > Présentation

q04 ✅ rang 2
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0328  0.451  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0323  0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
   3. 0.0317  0.480  fiche-perceuse-visseuse-pv18 > Batteries et charge
   4. 0.0313  0.489  fiche-batteries-chargeurs-18v > Compatibilité
   5. 0.0305  0.537  fiche-perceuse-visseuse-pv12 > Garantie

q05 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0320  0.521  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0318  0.517  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0309  0.633  fiche-perceuse-visseuse-pv18-pro > Présentation
   4. 0.0298  0.641  fiche-perceuse-visseuse-pv18-pro > Contenu du coffret
   5. 0.0297  0.594  fiche-perceuse-visseuse-pv18-pro > Entretien

q06 ✅ rang 2
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0317  0.623  faq-commande-livraison > Quand suis-je débité ?
   2. 0.0313  0.499  faq-commande-livraison > Combien coûte la livraison ? ◀
   3. 0.0313  0.634  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. 0.0308  0.646  guide-retour > Étape 4 : contrôle et remboursement
   5. 0.0306  0.596  cgv > Article 6 – Livraison ◀

q07 ❌ rang 11 (hors top 5)
   Q : Comment on met la PV-18 en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0320  0.543  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   2. 0.0302  0.591  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. 0.0296  0.564  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0295  0.550  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   5. 0.0290  0.542  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale

q08 ✅ rang 1
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0328  0.598  cgv > Article 1 – Objet et clientèle ◀
   2. 0.0293  0.777  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. 0.0161  0.673  cgv > Article 11 – Données personnelles
   4. 0.0159  0.704  cgv > Article 4 – Commande
   5. 0.0159  —      faq-commande-livraison > Où livrez-vous ?

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0315  0.509  fiche-batteries-chargeurs-18v > Compatibilité
   2. 0.0313  0.526  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   3. 0.0311  0.489  fiche-perceuse-visseuse-pv18-pro > Garantie
   4. 0.0309  0.560  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
   5. 0.0306  0.556  fiche-visseuse-chocs-vc18 > Batteries compatibles

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0304  0.784  fiche-ponceuse-delta-pd18 > Utilisation > Faire durer les abrasifs
   2. 0.0276  0.788  fiche-visseuse-chocs-vc18 > Utilisation > Choisir la puissance de frappe
   3. 0.0274  0.787  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   4. 0.0164  0.696  faq-commande-livraison > Quand suis-je débité ?
   5. 0.0164  —      fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Où livrez-vous ?
      score   dist.
   1. 0.0325  0.607  cgv > Article 6 – Livraison ◀
   2. 0.0323  0.594  faq-commande-livraison > Où livrez-vous ? ◀
   3. 0.0161  —      depannage-outils-sans-fil > L'outil ne démarre pas
   4. 0.0159  0.643  faq-commande-livraison > Combien coûte la livraison ?
   5. 0.0156  0.650  faq-commande-livraison > Combien de temps met le colis ?

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien de temps met le colis ?
      score   dist.
   1. 0.0325  0.399  faq-commande-livraison > Combien de temps met le colis ? ◀
   2. 0.0320  0.410  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   3. 0.0315  0.411  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. 0.0311  0.576  faq-commande-livraison > Je me suis trompé dans ma commande
   5. 0.0306  0.497  faq-commande-livraison > Quand suis-je débité ?

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Quand suis-je débité ?
      score   dist.
   1. 0.0325  0.484  faq-commande-livraison > Quand suis-je débité ? ◀
   2. 0.0323  0.631  cgv > Article 5 – Paiement ◀
   3. 0.0320  0.618  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. 0.0284  0.823  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. 0.0281  0.840  faq-commande-livraison > Comment suivre mon colis ?

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande | faq-commande-livraison > Comment créer un compte pour commander ?
      score   dist.
   1. 0.0325  0.538  cgv > Article 4 – Commande ◀
   2. 0.0307  0.474  faq-commande-livraison > Comment créer un compte pour commander ? ◀
   3. 0.0296  0.644  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. 0.0295  0.605  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
   5. 0.0295  0.669  cgv > Article 6 – Livraison

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.247  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0320  0.318  fiche-veste-softshell-basic > Entretien
   3. 0.0313  0.416  fiche-veste-softshell-hv > Présentation
   4. 0.0303  0.435  fiche-veste-softshell-hv > Garantie
   5. 0.0299  0.491  fiche-veste-softshell-hv > Guide des tailles

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
      score   dist.
   1. 0.0325  0.347  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. 0.0325  0.392  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. 0.0315  0.517  fiche-batteries-chargeurs-18v > Compatibilité
   4. 0.0308  0.513  fiche-perceuse-percussion-pp750 > Présentation
   5. 0.0291  0.564  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
      score   dist.
   1. 0.0323  0.404  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. 0.0323  0.435  fiche-perceuse-visseuse-pv18-pro > Contenu du coffret
   3. 0.0308  0.572  fiche-perceuse-visseuse-pv18
   4. 0.0306  0.590  fiche-perceuse-visseuse-pv18-pro
   5. 0.0300  0.527  fiche-perceuse-visseuse-pv12 > Contenu du coffret

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
      score   dist.
   1. 0.0328  0.331  fiche-veste-softshell-hv > Guide des tailles ◀
   2. 0.0323  0.385  fiche-veste-softshell-basic > Guide des tailles
   3. 0.0317  0.447  fiche-parka-hiver-hv > Guide des tailles
   4. 0.0310  0.452  fiche-pantalon-travail > Guide des tailles
   5. 0.0310  0.500  fiche-veste-softshell-hv > Caractéristiques

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
      score   dist.
   1. 0.0328  0.615  cgv > Article 11 – Données personnelles ◀
   2. 0.0305  0.808  guide-retour > Étape 1 : prévenir le service client
   3. 0.0293  0.837  cgv > Article 6 – Livraison
   4. 0.0288  0.824  guide-retour > Renvoyer un outil avec une batterie
   5. 0.0272  0.840  guide-retour > Le produit est en panne

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
      score   dist.
   1. 0.0325  0.365  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. 0.0325  0.402  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
   3. 0.0317  0.428  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   4. 0.0310  0.429  fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir le réglage de couple
   5. 0.0310  0.434  fiche-perceuse-visseuse-pv12 > Caractéristiques techniques

q21 ❌ rang 7 (hors top 5)
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
      score   dist.
   1. 0.0317  0.567  guide-retour > Étape 2 : préparer le colis
   2. 0.0315  0.605  guide-retour > Étape 1 : prévenir le service client
   3. 0.0308  0.493  faq-commande-livraison > Je me suis trompé dans ma commande
   4. 0.0301  0.576  guide-retour > Étape 3 : envoyer le colis
   5. 0.0301  0.611  faq-commande-livraison > Je ne serai pas là pour recevoir le colis

q22 ✅ rang 1
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. 0.0323  0.464  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   2. 0.0320  0.453  guide-retour > Quel retour est possible, et jusqu'à quand ?
   3. 0.0315  0.592  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   4. 0.0315  0.548  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.570  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale | fiche-coffret-forets > Garantie
      score   dist.
   1. 0.0325  0.407  fiche-coffret-forets > Garantie ◀
   2. 0.0323  0.509  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   3. 0.0306  0.488  fiche-perceuse-percussion-pp750 > Garantie
   4. 0.0299  0.551  fiche-perceuse-visseuse-pv18 > Garantie
   5. 0.0294  0.580  fiche-perceuse-visseuse-pv18-pro > Garantie

q24 ✅ rang 1
   Q : la veste hapi wear pro ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
      score   dist.
   1. 0.0323  0.324  fiche-veste-softshell-hv > Caractéristiques ◀
   2. 0.0323  0.365  fiche-veste-softshell-hv > Garantie
   3. 0.0323  0.351  fiche-veste-softshell-hv > Présentation
   4. 0.0308  0.418  fiche-veste-softshell-hv > Entretien
   5. 0.0303  0.420  fiche-veste-softshell-basic > Caractéristiques

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi | guide-retour > Étape 3 : envoyer le colis
      score   dist.
   1. 0.0325  0.464  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. 0.0323  0.563  guide-retour > Étape 4 : contrôle et remboursement
   3. 0.0299  0.635  cgv > Article 9 – Échange de taille
   4. 0.0294  0.626  guide-retour > Étape 1 : prévenir le service client
   5. 0.0288  0.576  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q26 ❌ rang 11 (hors top 5)
   Q : la pv18 a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
      score   dist.
   1. 0.0301  0.559  fiche-perceuse-visseuse-pv18-pro > Présentation
   2. 0.0280  0.602  fiche-perceuse-visseuse-pv18
   3. 0.0164  0.528  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   4. 0.0164  —      fiche-pantalon-travail > Régler la longueur
   5. 0.0161  0.543  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q27 ❌ rang 12 (hors top 5)
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0310  0.587  fiche-ponceuse-delta-pd18 > Présentation
   2. 0.0310  0.584  fiche-perceuse-percussion-pp750 > Présentation
   3. 0.0307  0.574  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0296  0.607  fiche-perceuse-percussion-pp750 > Contenu du coffret
   5. 0.0285  0.576  fiche-coffret-forets > Quel foret pour quel matériau

q28 ✅ rang 1
   Q : les bande reflechissante de la hapi wear pro tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.347  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0313  0.516  fiche-veste-softshell-hv > Présentation
   3. 0.0313  0.504  fiche-parka-hiver-hv > Entretien
   4. 0.0311  0.494  fiche-veste-softshell-hv > Garantie
   5. 0.0308  0.503  fiche-veste-softshell-hv > Caractéristiques

q29 ✅ rang 1
   Q : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
      score   dist.
   1. 0.0325  0.333  fiche-veste-softshell-hv > Garantie ◀
   2. 0.0320  0.441  fiche-pantalon-travail > Garantie
   3. 0.0318  0.391  fiche-perceuse-visseuse-pv18-pro > Garantie
   4. 0.0310  0.454  fiche-veste-softshell-hv > Présentation
   5. 0.0297  0.452  fiche-perceuse-percussion-pp750 > Garantie

q30 ✅ rang 1
   Q : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge | fiche-batteries-chargeurs-18v > Stockage et durée de vie
      score   dist.
   1. 0.0323  0.466  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. 0.0323  0.512  fiche-perceuse-visseuse-pv12 > Batteries et charge
   3. 0.0318  0.519  fiche-batteries-chargeurs-18v > Stockage et durée de vie ◀
   4. 0.0308  0.479  fiche-batteries-chargeurs-18v > Compatibilité
   5. 0.0292  0.578  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour | guide-retour > Quel retour est possible, et jusqu'à quand ? | guide-retour > Étape 1 : prévenir le service client
      score   dist.
   1. 0.0328  0.588  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. 0.0313  0.633  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   3. 0.0308  0.589  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   4. 0.0308  0.632  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   5. 0.0304  0.655  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q32 ✅ rang 2
   Q : le prix de la veste hapi wear pro
   attendu : fiche-veste-softshell-hv
      score   dist.
   1. 0.0328  0.326  fiche-veste-softshell-hv > Présentation
   2. 0.0323  0.330  fiche-veste-softshell-hv ◀
   3. 0.0308  0.394  fiche-veste-softshell-hv > Caractéristiques
   4. 0.0308  0.395  fiche-veste-softshell-basic
   5. 0.0308  0.400  fiche-veste-softshell-hv > Garantie

q33 ✅ rang 4
   Q : garantie batterie pv18
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0323  0.378  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0320  0.487  fiche-batteries-chargeurs-18v > Garantie
   3. 0.0320  0.464  fiche-perceuse-visseuse-pv12 > Garantie
   4. 0.0318  0.380  fiche-perceuse-visseuse-pv18 > Garantie ◀
   5. 0.0295  0.490  fiche-batteries-chargeurs-18v > Compatibilité

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0323  0.552  faq-commande-livraison > Combien coûte la livraison ? ◀
   2. 0.0323  0.651  cgv > Article 6 – Livraison ◀
   3. 0.0313  0.716  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi
   4. 0.0305  0.792  cgv > Article 9 – Échange de taille
   5. 0.0296  0.732  cgv > Article 3 – Prix

q35 ✅ rang 1
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
      score   dist.
   1. 0.0328  0.646  cgv > Article 12 – Droit applicable et litiges ◀
   2. 0.0315  0.777  cgv > Article 4 – Commande
   3. 0.0290  0.787  guide-retour > Quel retour est possible, et jusqu'à quand ?
   4. 0.0286  0.819  cgv > Article 10 – Garanties > 10.2 Garantie légale
   5. 0.0267  0.815  guide-retour > Pourquoi un retour peut être refusé

q36 ❌ rang 6 (hors top 5)
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0323  0.624  fiche-gants-anti-coupure > Guide des tailles
   2. 0.0315  0.590  fiche-parka-hiver-hv > Guide des tailles
   3. 0.0315  0.596  fiche-veste-softshell-hv > Guide des tailles
   4. 0.0310  0.631  fiche-pantalon-travail > Guide des tailles
   5. 0.0306  0.628  fiche-veste-softshell-hv > Taille ne convenant pas

q37 ✅ rang 1
   Q : foret coincé dans le bois avec la pv18
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0313  0.577  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. 0.0279  0.593  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. 0.0164  0.557  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale
   4. 0.0164  —      fiche-coffret-forets > Contenu du coffret
   5. 0.0161  0.574  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q38 ✅ rang 2
   Q : réglage pv18 pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. 0.0325  0.447  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   2. 0.0325  0.460  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   3. 0.0290  0.596  fiche-visseuse-chocs-vc18 > Présentation
   4. 0.0290  0.576  fiche-visseuse-chocs-vc18 > Utilisation > Choisir la puissance de frappe
   5. 0.0287  0.527  fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir le réglage de couple

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0317  0.569  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   2. 0.0313  0.568  faq-commande-livraison > Quand suis-je débité ?
   3. 0.0311  0.563  faq-commande-livraison > Je me suis trompé dans ma commande
   4. 0.0301  0.624  cgv > Article 4 – Commande
   5. 0.0301  0.621  cgv > Article 6 – Livraison

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0325  0.340  fiche-batteries-chargeurs-18v > Compatibilité
   2. 0.0325  0.367  fiche-visseuse-chocs-vc18 > Batteries compatibles
   3. 0.0315  0.465  fiche-ponceuse-delta-pd18 > Batteries compatibles
   4. 0.0306  0.536  fiche-perceuse-visseuse-pv18-pro > Contenu du coffret
   5. 0.0305  0.525  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q41 ✅ rang 1
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux | depannage-outils-sans-fil > Odeur de brûlé ou fumée
      score   dist.
   1. 0.0323  0.490  depannage-outils-sans-fil > Odeur de brûlé ou fumée ◀
   2. 0.0309  0.654  guide-retour > Renvoyer un outil avec une batterie
   3. 0.0290  0.653  fiche-perceuse-percussion-pp750 > Consignes de sécurité
   4. 0.0280  0.696  fiche-perceuse-percussion-pp750 > Utilisation > Activer la percussion
   5. 0.0265  0.696  fiche-batteries-chargeurs-18v > Voyants du chargeur

q42 ❌ rang 14 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0325  0.498  fiche-veste-softshell-hv > Présentation
   2. 0.0320  0.490  fiche-veste-softshell-hv > Garantie
   3. 0.0306  0.504  fiche-veste-softshell-hv > Caractéristiques
   4. 0.0306  0.507  fiche-veste-softshell-hv
   5. 0.0299  0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. 0.0328  0.590  fiche-batteries-chargeurs-18v > Compatibilité
   2. 0.0318  0.639  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. 0.0306  0.633  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0306  0.645  fiche-perceuse-visseuse-pv18-pro > Entretien
   5. 0.0305  0.643  fiche-visseuse-chocs-vc18 > Batteries compatibles

q44 ❌ rang 11 (hors top 5)
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Pourquoi un retour peut être refusé
      score   dist.
   1. 0.0315  0.579  fiche-pantalon-travail > Régler la longueur
   2. 0.0311  0.613  fiche-veste-softshell-basic > Présentation
   3. 0.0299  0.608  guide-retour > Quel retour est possible, et jusqu'à quand ?
   4. 0.0298  0.634  fiche-veste-softshell-basic > Personnalisation
   5. 0.0284  0.611  fiche-veste-softshell-hv > Guide des tailles

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
      score   dist.
   1. 0.0328  0.435  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ? ◀
   2. 0.0323  0.518  faq-commande-livraison > Quand suis-je débité ?
   3. 0.0315  0.633  cgv > Article 5 – Paiement ◀
   4. 0.0293  0.663  guide-retour > Étape 4 : contrôle et remboursement
   5. 0.0288  0.714  fiche-perceuse-visseuse-pv18 > Contenu du coffret

q46 ✅ rang 1
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. 0.0328  0.419  guide-retour > Étape 4 : contrôle et remboursement ◀
   2. 0.0320  0.476  cgv > Article 9 – Échange de taille
   3. 0.0308  0.449  guide-retour > Quel retour est possible, et jusqu'à quand ?
   4. 0.0299  0.499  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   5. 0.0290  0.516  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange

q47 ✅ rang 3
   Q : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple | depannage-outils-sans-fil > Ça claque et la vis n'avance plus
      score   dist.
   1. 0.0320  0.541  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   2. 0.0315  0.445  fiche-visseuse-chocs-vc18 > Utilisation > Bruit pendant le vissage
   3. 0.0298  0.477  depannage-outils-sans-fil > Ça claque et la vis n'avance plus ◀
   4. 0.0298  0.585  fiche-perceuse-visseuse-pv18-pro > Présentation
   5. 0.0297  0.579  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0328  0.514  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. 0.0320  0.567  fiche-perceuse-visseuse-pv18-pro > Garantie
   3. 0.0315  0.568  fiche-batteries-chargeurs-18v > Garantie
   4. 0.0311  0.535  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   5. 0.0301  0.594  fiche-perceuse-visseuse-pv12 > Garantie

q49 ✅ rang 4
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0323  0.605  cgv > Article 4 – Commande
   2. 0.0311  0.570  faq-commande-livraison > Comment créer un compte pour commander ?
   3. 0.0308  0.676  cgv
   4. 0.0302  0.588  cgv > Article 1 – Objet et clientèle ◀
   5. 0.0293  0.738  cgv > Article 6 – Livraison

q50 ✅ rang 2
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0307  0.633  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   2. 0.0307  0.678  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   3. 0.0294  0.661  fiche-perceuse-visseuse-pv18-pro > Présentation
   4. 0.0286  0.661  fiche-ponceuse-delta-pd18 > Présentation
   5. 0.0286  0.676  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir la vitesse
```

### multiquery-rrf
```
q01 ✅ rang 1
   Q : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0328  0.440  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   2. 0.0315  0.554  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   3. 0.0315  0.551  guide-retour > Étape 1 : prévenir le service client
   4. 0.0308  0.544  guide-retour > Pourquoi un retour peut être refusé
   5. 0.0299  0.569  guide-retour > Étape 4 : contrôle et remboursement

q02 ✅ rang 1
   Q : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?
   attendu : cgv > Article 9 – Échange de taille
      score   dist.
   1. 0.0323  0.411  cgv > Article 9 – Échange de taille ◀
   2. 0.0313  0.508  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.0311  0.535  fiche-parka-hiver-hv > Guide des tailles
   4. 0.0306  0.473  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. 0.0305  0.515  fiche-parka-hiver-hv > Taille ne convenant pas

q03 ❌ rang 15 (hors top 5)
   Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
   attendu : cgv > Article 8 – Produit défectueux + depannage-outils-sans-fil > L'outil ne démarre pas
      score   dist.
   1. 0.0328  0.481  depannage-outils-sans-fil > L'outil ne démarre pas ◀
   2. 0.0323  0.512  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   3. 0.0317  0.542  depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide
   4. 0.0313  0.560  depannage-outils-sans-fil > L'outil s'arrête en plein travail
   5. 0.0305  0.576  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q04 ✅ rang 2
   Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0328  0.451  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0323  0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
   3. 0.0315  0.489  fiche-batteries-chargeurs-18v > Compatibilité
   4. 0.0308  0.537  fiche-perceuse-visseuse-pv12 > Garantie
   5. 0.0306  0.480  fiche-perceuse-visseuse-pv18 > Batteries et charge

q05 ❌ rang 13 (hors top 5)
   Q : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0325  0.481  fiche-perceuse-visseuse-pv18 > Garantie
   2. 0.0325  0.473  fiche-perceuse-visseuse-pv18-pro > Garantie
   3. 0.0315  0.572  fiche-ponceuse-delta-pd18 > Garantie
   4. 0.0313  0.570  fiche-perceuse-visseuse-pv12 > Garantie
   5. 0.0301  0.611  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q06 ✅ rang 1
   Q : Pour une commande de 65 €, on paie combien de port ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0328  0.397  faq-commande-livraison > Combien coûte la livraison ? ◀
   2. 0.0323  0.512  cgv > Article 6 – Livraison ◀
   3. 0.0313  0.614  guide-retour > Étape 4 : contrôle et remboursement
   4. 0.0310  0.634  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   5. 0.0308  0.623  faq-commande-livraison > Quand suis-je débité ?

q07 ✅ rang 1
   Q : Comment on met la PV-18 en marche arrière pour desserrer une vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0328  0.427  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   2. 0.0317  0.542  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale
   3. 0.0313  0.543  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
   4. 0.0311  0.535  fiche-perceuse-visseuse-pv12 > Utilisation > Inverseur du sens de rotation
   5. 0.0311  0.564  fiche-perceuse-visseuse-pv18 > Présentation

q08 ✅ rang 1
   Q : Je suis un particulier, je peux acheter chez vous ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0328  0.491  cgv > Article 1 – Objet et clientèle ◀
   2. 0.0320  0.659  cgv > Article 11 – Données personnelles
   3. 0.0320  0.637  cgv > Article 4 – Commande
   4. 0.0308  0.671  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0308  0.660  cgv > Article 12 – Droit applicable et litiges

q09 — exclue (pas de réponse attendue)
   Q : La batterie de la PV-18 tient combien de temps en usage continu ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0325  0.489  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0325  0.487  fiche-perceuse-visseuse-pv18 > Garantie
   3. 0.0317  0.498  fiche-perceuse-visseuse-pv18 > Batteries et charge
   4. 0.0313  0.500  fiche-batteries-chargeurs-18v > Compatibilité
   5. 0.0308  0.524  fiche-perceuse-visseuse-pv12 > Batteries et charge

q10 — exclue (pas de réponse attendue)
   Q : On peut régler en trois fois sans frais ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0328  0.649  faq-commande-livraison > Quand suis-je débité ?
   2. 0.0317  0.673  cgv > Article 5 – Paiement
   3. 0.0315  0.689  faq-commande-livraison > Combien coûte la livraison ?
   4. 0.0315  0.667  guide-retour > Étape 4 : contrôle et remboursement
   5. 0.0313  0.686  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?

q11 ✅ rang 1
   Q : Vous livrez en Belgique ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Où livrez-vous ?
      score   dist.
   1. 0.0325  0.566  faq-commande-livraison > Où livrez-vous ? ◀
   2. 0.0325  0.551  cgv > Article 6 – Livraison ◀
   3. 0.0317  0.628  faq-commande-livraison > Combien coûte la livraison ?
   4. 0.0313  0.649  faq-commande-livraison > Combien de temps met le colis ?
   5. 0.0308  0.651  faq-commande-livraison > Je ne serai pas là pour recevoir le colis

q12 ✅ rang 1
   Q : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien de temps met le colis ?
      score   dist.
   1. 0.0328  0.399  faq-commande-livraison > Combien de temps met le colis ? ◀
   2. 0.0320  0.410  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   3. 0.0320  0.411  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   4. 0.0308  0.497  faq-commande-livraison > Quand suis-je débité ?
   5. 0.0308  0.519  guide-retour > Étape 4 : contrôle et remboursement

q13 ✅ rang 1
   Q : À quel moment ma carte bancaire est-elle débitée ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Quand suis-je débité ?
      score   dist.
   1. 0.0328  0.371  faq-commande-livraison > Quand suis-je débité ? ◀
   2. 0.0323  0.508  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
   3. 0.0317  0.526  cgv > Article 5 – Paiement ◀
   4. 0.0313  0.616  guide-retour > Étape 4 : contrôle et remboursement
   5. 0.0305  0.691  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement

q14 ✅ rang 1
   Q : Qu'est-ce que je dois fournir pour passer ma première commande ?
   attendu : cgv > Article 4 – Commande | faq-commande-livraison > Comment créer un compte pour commander ?
      score   dist.
   1. 0.0325  0.474  faq-commande-livraison > Comment créer un compte pour commander ? ◀
   2. 0.0325  0.521  cgv > Article 4 – Commande ◀
   3. 0.0315  0.541  guide-retour > Étape 1 : prévenir le service client
   4. 0.0310  0.576  faq-commande-livraison
   5. 0.0305  0.605  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose

q15 ✅ rang 1
   Q : La veste Hapi Wear Pro se lave en machine à quelle température ?
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.247  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0320  0.318  fiche-veste-softshell-basic > Entretien
   3. 0.0318  0.360  fiche-pantalon-travail > Entretien
   4. 0.0315  0.361  fiche-parka-hiver-hv > Entretien
   5. 0.0308  0.402  fiche-gants-anti-coupure > Entretien

q16 ✅ rang 1
   Q : Est-ce que la PV-18 peut percer dans du béton ?
   attendu : fiche-perceuse-visseuse-pv18 > Présentation
      score   dist.
   1. 0.0328  0.347  fiche-perceuse-visseuse-pv18 > Présentation ◀
   2. 0.0318  0.392  fiche-perceuse-visseuse-pv18-pro > Présentation
   3. 0.0310  0.517  fiche-batteries-chargeurs-18v > Compatibilité
   4. 0.0286  0.550  fiche-visseuse-chocs-vc18 > Batteries compatibles
   5. 0.0284  0.529  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques

q17 ✅ rang 1
   Q : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Contenu du coffret
      score   dist.
   1. 0.0328  0.404  fiche-perceuse-visseuse-pv18 > Contenu du coffret ◀
   2. 0.0323  0.435  fiche-perceuse-visseuse-pv18-pro > Contenu du coffret
   3. 0.0317  0.519  fiche-perceuse-visseuse-pv12 > Contenu du coffret
   4. 0.0310  0.555  fiche-perceuse-visseuse-pv18
   5. 0.0308  0.560  fiche-visseuse-chocs-vc18 > Contenu de l'emballage

q18 ✅ rang 1
   Q : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?
   attendu : fiche-veste-softshell-hv > Guide des tailles
      score   dist.
   1. 0.0328  0.331  fiche-veste-softshell-hv > Guide des tailles ◀
   2. 0.0323  0.385  fiche-veste-softshell-basic > Guide des tailles
   3. 0.0317  0.447  fiche-parka-hiver-hv > Guide des tailles
   4. 0.0310  0.451  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0308  0.452  fiche-pantalon-travail > Guide des tailles

q19 ✅ rang 1
   Q : Vous revendez les données de vos clients à des partenaires ?
   attendu : cgv > Article 11 – Données personnelles
      score   dist.
   1. 0.0328  0.534  cgv > Article 11 – Données personnelles ◀
   2. 0.0320  0.749  cgv > Article 1 – Objet et clientèle
   3. 0.0302  0.756  faq-commande-livraison > Comment créer un compte pour commander ?
   4. 0.0299  0.812  cgv > Article 4 – Commande
   5. 0.0299  0.811  faq-commande-livraison > Comment avoir une facture ?

q20 ✅ rang 1
   Q : Quel est le couple maximal de la perceuse PV-18 ?
   attendu : fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
      score   dist.
   1. 0.0328  0.365  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques ◀
   2. 0.0323  0.402  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
   3. 0.0308  0.417  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0305  0.434  fiche-perceuse-visseuse-pv12 > Caractéristiques techniques
   5. 0.0303  0.418  fiche-perceuse-visseuse-pv18-pro > Présentation

q21 ✅ rang 1
   Q : jai recu le colis tout abimé hier, je fai quoi ??
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
      score   dist.
   1. 0.0315  0.485  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose ◀
   2. 0.0315  0.437  guide-retour > Étape 1 : prévenir le service client
   3. 0.0315  0.470  guide-retour > Étape 2 : préparer le colis
   4. 0.0311  0.435  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour
   5. 0.0308  0.493  faq-commande-livraison > Je me suis trompé dans ma commande

q22 ✅ rang 2
   Q : combien de temp pour etre remboursé apres un retour
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. 0.0328  0.372  guide-retour > Quel retour est possible, et jusqu'à quand ?
   2. 0.0323  0.442  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   3. 0.0317  0.458  guide-retour > Étape 4 : contrôle et remboursement ◀
   4. 0.0313  0.459  cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange
   5. 0.0308  0.472  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q23 ✅ rang 1
   Q : est ce que les foret sont compri dans la garantie de la perceuse
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale | fiche-coffret-forets > Garantie
      score   dist.
   1. 0.0328  0.407  fiche-coffret-forets > Garantie ◀
   2. 0.0320  0.488  fiche-perceuse-percussion-pp750 > Garantie
   3. 0.0320  0.463  cgv > Article 10 – Garanties > 10.1 Garantie commerciale ◀
   4. 0.0313  0.527  fiche-tournevis-isoles-1000v > Garantie
   5. 0.0305  0.545  fiche-ponceuse-delta-pd18 > Garantie

q24 ✅ rang 1
   Q : la veste hapi wear pro ele respecte quel norme ?
   attendu : fiche-veste-softshell-hv > Caractéristiques
      score   dist.
   1. 0.0328  0.320  fiche-veste-softshell-hv > Caractéristiques ◀
   2. 0.0323  0.351  fiche-veste-softshell-hv > Présentation
   3. 0.0317  0.362  fiche-veste-softshell-hv > Garantie
   4. 0.0313  0.396  fiche-parka-hiver-hv > Caractéristiques
   5. 0.0305  0.417  fiche-veste-softshell-hv > Entretien

q25 ✅ rang 1
   Q : cest qui qui paye le renvoi si je me retracte
   attendu : cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi | guide-retour > Étape 3 : envoyer le colis
      score   dist.
   1. 0.0328  0.353  cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi ◀
   2. 0.0315  0.523  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement
   3. 0.0315  0.499  guide-retour > Étape 3 : envoyer le colis ◀
   4. 0.0313  0.522  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. 0.0310  0.512  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation

q26 ✅ rang 2
   Q : la pv18 a combien de vitese ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse
      score   dist.
   1. 0.0323  0.528  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
   2. 0.0318  0.539  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse ◀
   3. 0.0313  0.549  fiche-batteries-chargeurs-18v > Compatibilité
   4. 0.0303  0.559  fiche-perceuse-visseuse-pv18-pro > Présentation
   5. 0.0299  0.570  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques

q27 ❌ rang 8 (hors top 5)
   Q : jpeux echanger la perceuse contre une ponceuse ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0318  0.576  fiche-coffret-forets > Affûtage et durée de vie
   2. 0.0292  0.607  fiche-ponceuse-excentrique-pe125 > Utilisation > Changer le disque abrasif
   3. 0.0292  0.576  fiche-coffret-forets > Quel foret pour quel matériau
   4. 0.0286  0.598  fiche-perceuse-percussion-pp750 > Utilisation > Inverseur du sens de rotation
   5. 0.0282  0.611  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation

q28 ✅ rang 1
   Q : les bande reflechissante de la hapi wear pro tiennent combien de lavage
   attendu : fiche-veste-softshell-hv > Entretien
      score   dist.
   1. 0.0328  0.334  fiche-veste-softshell-hv > Entretien ◀
   2. 0.0323  0.457  fiche-veste-softshell-hv > Garantie
   3. 0.0317  0.485  fiche-gants-anti-coupure > Entretien
   4. 0.0310  0.503  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0310  0.490  fiche-parka-hiver-hv > Entretien

q29 ✅ rang 1
   Q : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?
   attendu : fiche-veste-softshell-hv > Garantie
      score   dist.
   1. 0.0328  0.333  fiche-veste-softshell-hv > Garantie ◀
   2. 0.0318  0.435  fiche-pantalon-travail > Garantie
   3. 0.0317  0.420  fiche-veste-softshell-basic > Garantie
   4. 0.0315  0.391  fiche-perceuse-visseuse-pv18-pro > Garantie
   5. 0.0301  0.459  fiche-parka-hiver-hv > Garantie

q30 ✅ rang 1
   Q : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp
   attendu : fiche-perceuse-visseuse-pv18 > Batteries et charge | fiche-batteries-chargeurs-18v > Stockage et durée de vie
      score   dist.
   1. 0.0328  0.463  fiche-perceuse-visseuse-pv18 > Batteries et charge ◀
   2. 0.0320  0.479  fiche-batteries-chargeurs-18v > Compatibilité
   3. 0.0318  0.482  fiche-batteries-chargeurs-18v > Stockage et durée de vie ◀
   4. 0.0308  0.543  fiche-perceuse-visseuse-pv18 > Garantie
   5. 0.0304  0.512  fiche-perceuse-visseuse-pv12 > Batteries et charge

q31 ✅ rang 1
   Q : retour ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour | guide-retour > Quel retour est possible, et jusqu'à quand ? | guide-retour > Étape 1 : prévenir le service client
      score   dist.
   1. 0.0328  0.411  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour ◀
   2. 0.0323  0.417  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   3. 0.0315  0.438  guide-retour > Pourquoi un retour peut être refusé
   4. 0.0310  0.474  guide-retour > Étape 2 : préparer le colis
   5. 0.0301  0.477  guide-retour > Étape 1 : prévenir le service client ◀

q32 ✅ rang 2
   Q : le prix de la veste hapi wear pro
   attendu : fiche-veste-softshell-hv
      score   dist.
   1. 0.0328  0.321  fiche-veste-softshell-hv > Présentation
   2. 0.0323  0.322  fiche-veste-softshell-hv ◀
   3. 0.0315  0.391  fiche-veste-softshell-hv > Caractéristiques
   4. 0.0315  0.390  fiche-veste-softshell-basic
   5. 0.0305  0.400  fiche-veste-softshell-hv > Garantie

q33 ✅ rang 2
   Q : garantie batterie pv18
   attendu : fiche-perceuse-visseuse-pv18 > Garantie
      score   dist.
   1. 0.0328  0.367  fiche-perceuse-visseuse-pv18-pro > Garantie
   2. 0.0323  0.372  fiche-perceuse-visseuse-pv18 > Garantie ◀
   3. 0.0317  0.460  fiche-perceuse-visseuse-pv12 > Garantie
   4. 0.0310  0.487  fiche-batteries-chargeurs-18v > Garantie
   5. 0.0310  0.490  fiche-batteries-chargeurs-18v > Compatibilité

q34 ✅ rang 1
   Q : frais de port offerts à partir de combien
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0328  0.451  faq-commande-livraison > Combien coûte la livraison ? ◀
   2. 0.0323  0.544  cgv > Article 6 – Livraison ◀
   3. 0.0310  0.668  faq-commande-livraison > Combien de temps met le colis ?
   4. 0.0308  0.635  cgv > Article 3 – Prix
   5. 0.0305  0.672  faq-commande-livraison > Je ne serai pas là pour recevoir le colis

q35 ✅ rang 1
   Q : on a un litige avec vous
   attendu : cgv > Article 12 – Droit applicable et litiges
      score   dist.
   1. 0.0320  0.637  cgv > Article 12 – Droit applicable et litiges ◀
   2. 0.0320  0.618  cgv > Article 8 – Produit défectueux
   3. 0.0310  0.623  guide-retour > Quel retour est possible, et jusqu'à quand ?
   4. 0.0296  0.702  faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose
   5. 0.0294  0.616  cgv > Article 10 – Garanties > 10.2 Garantie légale

q36 ✅ rang 2
   Q : taille trop grande
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0318  0.462  fiche-veste-softshell-hv > Taille ne convenant pas
   2. 0.0309  0.452  cgv > Article 9 – Échange de taille ◀
   3. 0.0306  0.505  fiche-veste-softshell-basic > Taille ne convenant pas
   4. 0.0306  0.511  fiche-parka-hiver-hv > Taille ne convenant pas
   5. 0.0297  0.590  fiche-parka-hiver-hv > Guide des tailles

q37 ✅ rang 4
   Q : foret coincé dans le bois avec la pv18
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
      score   dist.
   1. 0.0328  0.557  fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale
   2. 0.0323  0.574  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   3. 0.0315  0.578  fiche-perceuse-visseuse-pv18 > Présentation
   4. 0.0313  0.577  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation ◀
   5. 0.0299  0.593  fiche-perceuse-visseuse-pv18-pro > Présentation

q38 ✅ rang 4
   Q : réglage pv18 pour des petites vis ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple
      score   dist.
   1. 0.0290  0.575  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation
   2. 0.0164  0.447  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   3. 0.0164  0.491  guide-retour > Quel retour est possible, et jusqu'à quand ?
   4. 0.0161  0.460  fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple ◀
   5. 0.0161  0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q39 — exclue (pas de réponse attendue)
   Q : Je peux passer récupérer ma commande directement en magasin ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0318  0.537  faq-commande-livraison > Je me suis trompé dans ma commande
   2. 0.0310  0.535  guide-retour > Étape 4 : contrôle et remboursement
   3. 0.0308  0.541  guide-retour > Étape 1 : prévenir le service client
   4. 0.0293  0.513  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. 0.0292  0.569  faq-commande-livraison > Je ne serai pas là pour recevoir le colis

q40 — exclue (pas de réponse attendue)
   Q : La PV-18 est compatible avec des batteries d'une autre marque ?
   attendu : aucune réponse dans les documents
      score   dist.
   1. 0.0328  0.340  fiche-batteries-chargeurs-18v > Compatibilité
   2. 0.0323  0.367  fiche-visseuse-chocs-vc18 > Batteries compatibles
   3. 0.0317  0.442  fiche-perceuse-visseuse-pv12 > Batteries et charge
   4. 0.0313  0.465  fiche-ponceuse-delta-pd18 > Batteries compatibles
   5. 0.0305  0.531  fiche-perceuse-visseuse-pv18-pro > Garantie

q41 ✅ rang 1
   Q : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?
   attendu : cgv > Article 8 – Produit défectueux | depannage-outils-sans-fil > Odeur de brûlé ou fumée
      score   dist.
   1. 0.0328  0.490  depannage-outils-sans-fil > Odeur de brûlé ou fumée ◀
   2. 0.0306  0.569  depannage-outils-sans-fil > La batterie ne charge pas
   3. 0.0288  0.654  guide-retour > Renvoyer un outil avec une batterie
   4. 0.0285  0.598  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   5. 0.0284  0.619  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique

q42 ❌ rang 8 (hors top 5)
   Q : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?
   attendu : cgv > Article 6 – Livraison | faq-commande-livraison > Combien coûte la livraison ?
      score   dist.
   1. 0.0328  0.490  fiche-veste-softshell-hv > Garantie
   2. 0.0320  0.498  fiche-veste-softshell-hv > Présentation
   3. 0.0318  0.507  fiche-veste-softshell-hv
   4. 0.0315  0.504  fiche-veste-softshell-hv > Caractéristiques
   5. 0.0308  0.508  fiche-veste-softshell-hv > Taille ne convenant pas

q43 ❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)
   Q : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?
   attendu : cgv > Article 10 – Garanties > 10.1 Garantie commerciale
      score   dist.
   1. 0.0328  0.590  fiche-batteries-chargeurs-18v > Compatibilité
   2. 0.0323  0.616  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   3. 0.0305  0.642  fiche-perceuse-visseuse-pv18-pro > Garantie
   4. 0.0303  0.645  fiche-perceuse-visseuse-pv18-pro > Entretien
   5. 0.0299  0.639  fiche-perceuse-visseuse-pv18-pro > Présentation

q44 ✅ rang 1
   Q : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?
   attendu : cgv > Article 9 – Échange de taille | guide-retour > Pourquoi un retour peut être refusé
      score   dist.
   1. 0.0328  0.495  cgv > Article 9 – Échange de taille ◀
   2. 0.0320  0.516  fiche-veste-softshell-hv > Taille ne convenant pas
   3. 0.0320  0.553  fiche-veste-softshell-basic > Taille ne convenant pas
   4. 0.0308  0.608  guide-retour > Quel retour est possible, et jusqu'à quand ?
   5. 0.0306  0.579  fiche-pantalon-travail > Régler la longueur

q45 ✅ rang 1
   Q : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?
   attendu : cgv > Article 5 – Paiement | faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?
      score   dist.
   1. 0.0294  0.435  faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ? ◀
   2. 0.0285  0.643  guide-retour > Étape 4 : contrôle et remboursement
   3. 0.0284  0.637  faq-commande-livraison > Combien de temps met le colis ?
   4. 0.0274  0.662  faq-commande-livraison > Je ne serai pas là pour recevoir le colis
   5. 0.0164  0.516  cgv > Article 10 – Garanties > 10.1 Garantie commerciale

q46 ✅ rang 1
   Q : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.5 Remboursement | guide-retour > Étape 4 : contrôle et remboursement
      score   dist.
   1. 0.0328  0.397  guide-retour > Étape 4 : contrôle et remboursement ◀
   2. 0.0323  0.449  guide-retour > Quel retour est possible, et jusqu'à quand ?
   3. 0.0315  0.476  cgv > Article 9 – Échange de taille
   4. 0.0315  0.481  cgv > Article 7 – Rétractation et retours > 7.5 Remboursement ◀
   5. 0.0308  0.508  cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour

q47 ✅ rang 2
   Q : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?
   attendu : fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple | depannage-outils-sans-fil > Ça claque et la vis n'avance plus
      score   dist.
   1. 0.0328  0.445  fiche-visseuse-chocs-vc18 > Utilisation > Bruit pendant le vissage
   2. 0.0323  0.477  depannage-outils-sans-fil > Ça claque et la vis n'avance plus ◀
   3. 0.0317  0.521  fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique
   4. 0.0310  0.541  fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple
   5. 0.0310  0.545  fiche-perceuse-visseuse-pv18 > Présentation

q48 ✅ rang 1
   Q : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?
   attendu : cgv > Article 10 – Garanties > 10.2 Garantie légale
      score   dist.
   1. 0.0328  0.469  cgv > Article 10 – Garanties > 10.2 Garantie légale ◀
   2. 0.0323  0.530  cgv > Article 10 – Garanties > 10.1 Garantie commerciale
   3. 0.0310  0.577  fiche-coffret-forets > Garantie
   4. 0.0310  0.568  fiche-batteries-chargeurs-18v > Garantie
   5. 0.0296  0.585  fiche-veste-softshell-hv > Garantie

q49 ✅ rang 2
   Q : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?
   attendu : cgv > Article 1 – Objet et clientèle
      score   dist.
   1. 0.0325  0.570  faq-commande-livraison > Comment créer un compte pour commander ?
   2. 0.0325  0.573  cgv > Article 1 – Objet et clientèle ◀
   3. 0.0317  0.605  cgv > Article 4 – Commande
   4. 0.0310  0.650  cgv > Article 2 – Produits
   5. 0.0308  0.676  cgv

q50 ✅ rang 1
   Q : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?
   attendu : cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange | guide-retour > Quel retour est possible, et jusqu'à quand ?
      score   dist.
   1. 0.0304  0.493  guide-retour > Quel retour est possible, et jusqu'à quand ? ◀
   2. 0.0263  0.660  fiche-perceuse-percussion-pp750 > Garantie
   3. 0.0164  0.633  depannage-outils-sans-fil > Ça claque et la vis n'avance plus
   4. 0.0164  0.458  cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation
   5. 0.0161  0.658  fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques
```
