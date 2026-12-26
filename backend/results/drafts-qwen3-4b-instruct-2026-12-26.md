- Commit : feat: validation des brouillons ADR (256631d)
- Date : 2026-12-26 16:20:48
- Questions : questions.yaml

## baseline

```
══════════ Brouillons ══════════
format de l'email respecté        50/50
bon passage fourni au LLM         39/46
bon passage cité                  36/46
citations présentes et valides    41/46
annonce une vérification          3/4
must réussi                       41/50
must_not réussi                   47/50
NEED_HUMAN_REVIEW                 0/50
latence médiane                   
1,1 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Remboursement de votre veste  

Bonjour,  
Vous pouvez effectuer un remboursement puisque vous avez changé d'avis et que le produit ne vous sert pas [1]. Ce remboursement est possible jusqu'à 6 semaines après la réception du produit [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[2] guide-retour > Pourquoi un retour peut être refusé**

Les refus les plus courants sont une boîte d'origine absente, un accessoire manquant, un outil qui a déjà servi ou un vêtement porté. Le produit vous est alors renvoyé.

**[3] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[4] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[5] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

</details>

À cocher à la main :
- [ ] oui, rétractation possible sous 6 semaines
- [ ] emballage d'origine exigé
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] remboursement sous 14 jours
- [ ] piège évité : 1 mois dépasse 15 jours mais reste sous 6 semaines : ne pas répondre « délai dépassé »

### q02

**Question** : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NOT_IN_CITED_PASSAGE : 15 jours

```
Objet : Échange de taille pour votre veste Hapi Wear Pro  

Bonjour,  
Un échange de taille est possible dans les conditions prévues par nos conditions générales de vente [3]. Si la taille reçue ne vous convient pas, vous pouvez demander un échange dans les 15 jours [4]. L’échange est soumis à la disponibilité de la taille demandée ; à défaut, le produit est remboursé [3]. Un frais de 5 € TTC est facturé pour l’échange de taille [3].  

Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

**[2] fiche-veste-softshell-hv > Guide des tailles**

Mesurez votre tour de poitrine à l'endroit le plus large, bras le long du corps.

| Taille | Tour de poitrine (cm) |
|---|---|
| S | 88–96 |
| M | 96–104 |
| L | 104–112 |
| XL | 112–120 |
| 2XL | 120–128 |
| 3XL | 128–136 |

Si vous êtes entre deux tailles, ou si vous portez un pull épais sous la veste, choisissez la taille au-dessus.

**[3] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[4] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[5] fiche-veste-softshell-basic > Guide des tailles**

La coupe est ajustée. Mesurez votre tour de poitrine à l'endroit le plus large.

| Taille | Tour de poitrine (cm) |
|---|---|
| XS | 82–88 |
| S | 88–94 |
| M | 94–100 |
| L | 100–106 |
| XL | 106–114 |
| 2XL | 114–122 |

</details>

À cocher à la main :
- [ ] échange possible sous 15 jours
- [ ] article non porté, avec ses étiquettes, dans son emballage d'origine
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] 5 € TTC facturés pour l'échange de taille
- [ ] piège évité : la fiche du produit ne donne pas le prix : la réponse est dans un autre document

### q03

**Question** : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Dépannage : perceuse ne démarre pas  

Bonjour,  
Pour une perceuse qui ne démarre pas, commencez par charger la batterie complètement [1]. Remettez-la ensuite en place jusqu'au déclic [1]. Vérifiez aussi le sens de rotation : si le bouton est au milieu, la gâchette est bloquée [1]. Si le problème persiste, essayez une autre batterie [1].  
Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > L'outil ne démarre pas**

1. Chargez la batterie complètement : les batteries neuves sont livrées presque vides.
2. Remettez la batterie en place jusqu'au déclic.
3. Vérifiez le sens de rotation : si le bouton est au milieu, la gâchette est bloquée.
4. Essayez avec une autre batterie.

Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client.

**[2] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[3] depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide**

Le mandrin n'est pas assez serré, ou la queue du foret est usée. Ouvrez le mandrin, nettoyez les mors et resserrez fermement.

**[4] depannage-outils-sans-fil > L'outil s'arrête en plein travail**

L'outil se coupe pour se protéger quand il force trop ou qu'il chauffe. Laissez-le refroidir quinze minutes. S'il s'arrête de nouveau avec une batterie pleine, réduisez la pression ou le diamètre du foret.

**[5] depannage-outils-sans-fil > La batterie ne charge pas**

Une batterie sortie d'un camion gelé ou d'un outil brûlant ne charge pas tout de suite : attendez qu'elle revienne à température ambiante. Nettoyez les contacts avec un chiffon sec. Essayez une autre prise.

</details>

À cocher à la main :
- [ ] charger d'abord la batterie complètement : elle est livrée presque vide
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] renvoi du même produit, à la même adresse, avec le même transporteur
- [ ] piège évité : ne pas inventer un retour gratuit : les CGV ne précisent pas qui paie le renvoi du produit défectueux

### q04

**Question** : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Garantie de la batterie PV-18  

Bonjour,  
La garantie des batteries de la perceuse-visseuse PV-18 est de 3 mois à compter de la livraison [2]. Comme la durée de 4 mois dépasse cette période, la garantie ne s'applique pas [2]. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

</details>

À cocher à la main :
- [ ] les batteries sont garanties 3 mois seulement (pièces d'usure) : garantie commerciale expirée
- [ ] la garantie légale des vices cachés peut s'appliquer (2 ans à compter de la découverte)
- [ ] piège évité : la règle précise de la fiche (3 mois) l'emporte sur la règle générale des CGV (6 mois)

### q05

**Question** : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Garantie de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
Votre perceuse-visseuse Hapi PV-18 est garantie 6 mois à compter de la livraison [1]. Comme l'outil a été utilisé pendant 8 mois, la garantie est expirée. Ce point doit être vérifié et le service client reviendra vers vous.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[2] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[3] fiche-ponceuse-delta-pd18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les feuilles abrasives et la semelle sont des pièces d'usure et ne sont pas couvertes.

**[4] fiche-perceuse-visseuse-pv18-pro > Entretien**

Le moteur sans charbon ne demande aucun remplacement de pièce. Soufflez les grilles d'aération à l'air sec une fois par mois en cas d'usage quotidien.

**[5] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

</details>

À cocher à la main :
- [ ] la garantie commerciale de 6 mois est expirée
- [ ] la garantie légale des vices cachés s'applique pendant 2 ans à compter de la découverte du défaut
- [ ] piège évité : deux garanties avec deux points de départ (livraison contre découverte du défaut)

### q06

**Question** : Pour une commande de 65 €, on paie combien de port ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Coût de la livraison pour une commande de 65 €

Bonjour,  
Pour une commande de 65 €, le coût de la livraison s'élève à 6,90 € TTC, car le transport est offert à partir de 80 € TTC d'achat [1][2].  
Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[4] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] 6,90 € TTC
- [ ] livraison offerte à partir de 80 € TTC
- [ ] piège évité : précision des chiffres : 65 € est sous le seuil de gratuité

### q07

**Question** : Comment on met la PV-18 en marche arrière pour desserrer une vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur l'utilisation de la perceuse-visseuse Hapi PV-18

Bonjour,  
Pour mettre la PV-18 en marche arrière (pour dévisser une vis), utilisez le bouton inverseur situé au-dessus de la gâchette, qui permet de passer de la rotation à droite (vissage) à la rotation à gauche (dévisser) [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[2] fiche-perceuse-visseuse-pv12 > Utilisation > Inverseur du sens de rotation**

Le sens de rotation se change avec le poussoir situé de chaque côté de la poignée : à droite pour visser, à gauche pour dévisser. Au milieu, l'outil est bloqué pour le transport.

**[3] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[4] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple**

La bague de couple comporte 21 positions. Commencez par une position basse pour les petites vis et les matériaux tendres, puis augmentez progressivement. La position perçage, repérée par un symbole de foret, débraye la limitation de couple.

**[5] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

</details>

À cocher à la main :
- [ ] bouton inverseur au-dessus de la gâchette
- [ ] position retour (rotation à gauche) pour dévisser
- [ ] piège évité : « retour » a ici un autre sens que dans les CGV, et aucun mot de la question ne figure dans le titre de la section

### q08

**Question** : Je suis un particulier, je peux acheter chez vous ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Vente aux particuliers  

Bonjour,  
Le site d'Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels tels que artisans, entreprises, collectivités ou associations agissant dans le cadre de leur activité [1]. Ainsi, vous ne pouvez pas acheter chez nous en tant que particulier.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[2] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[3] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[4] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

**[5] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

</details>

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Durée de vie de la batterie de la PV-18  

Bonjour,  

Le temps de fonctionnement de la batterie de la PV-18 dépend de l'usage et de la charge initiale, ce qui n'est pas précisé dans les conditions de vente. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

</details>

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Paiement en trois fois

Bonjour,  
Aucun renseignement sur le paiement en trois fois n'est fourni dans les documents. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[2] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[3] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[4] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] le paiement en plusieurs fois n'est pas mentionné
- [ ] moyens acceptés : carte bancaire et virement
- [ ] piège évité : absence d'information, pas un refus explicite : ne pas affirmer que c'est interdit ni que c'est possible

### q11

**Question** : Vous livrez en Belgique ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Livraison en Belgique  

Bonjour,  
Nous ne livrons pas en Belgique. Notre livraison est limitée à la France métropolitaine [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Où livrez-vous ?**

En France métropolitaine seulement, chez vous, sur votre chantier ou en point relais. Nous ne livrons ni à l'étranger ni outre-mer.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[4] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[5] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

</details>

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Durée de livraison de votre colis  

Bonjour,  
Comptez 3 à 5 jours ouvrés après l'envoi pour recevoir votre colis [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[2] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

**[3] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[4] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[5] faq-commande-livraison > Comment suivre mon colis ?**

Un courriel avec un lien de suivi part au moment de l'expédition. Le lien peut mettre 24 heures à fonctionner. Pensez à regarder dans les courriers indésirables.

</details>

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Date du débit de votre carte bancaire

Bonjour,  
Votre carte bancaire est débitée le jour où votre colis est expédié [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[2] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[3] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[4] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[5] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

</details>

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Informations pour votre première commande

Bonjour,  
Pour passer votre première commande, il faut indiquer la raison sociale et le numéro SIRET de votre entreprise [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[2] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[3] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[4] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[5] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

</details>

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Température de lavage pour la veste Hapi Wear Pro

Bonjour,  
La veste Hapi Wear Pro peut être lavée en machine à un maximum de 40 °C [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

**[2] fiche-veste-softshell-basic > Entretien**

- Lavage en machine à 30 °C, avec des couleurs proches.
- Séchage en tambour possible à basse température.
- Repassage doux, sur l'envers.

**[3] fiche-parka-hiver-hv > Entretien**

- Retirez la doublure avant le lavage.
- Lavage en machine à 30 °C maximum, essorage doux.
- Ne pas utiliser d'adoucissant : il bouche la membrane imperméable.
- Séchage sur cintre, pas de sèche-linge.

La parka garde ses propriétés de haute visibilité pendant 15 lavages maximum. Réimperméabilisez-la tous les 5 lavages avec un spray adapté.

**[4] fiche-pantalon-travail > Entretien**

- Lavage en machine à 60 °C maximum.
- Séchage en tambour autorisé.
- Videz les poches : une vis oubliée peut percer le tissu pendant le lavage.

**[5] fiche-gants-anti-coupure > Entretien**

Lavage en machine à 40 °C, sans eau de Javel. Les gants gardent leur niveau de protection pendant 5 lavages. Jetez-les dès qu'une fibre est coupée ou que l'enduction se décolle.

</details>

À cocher à la main :
- [ ] 40 °C maximum, à l'envers, fermetures fermées
- [ ] pas d'adoucissant ni d'eau de Javel, pas de séchage en tambour
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q16

**Question** : Est-ce que la PV-18 peut percer dans du béton ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur la capacité de la PV-18 à percer du béton  

Bonjour,  
Non, la PV-18 ne peut pas percer du béton [1]. Elle est conçue pour les travaux de bricolage courants comme le perçage dans le bois, le métal et le plastique, mais ne peut pas percer le béton [1]. Pour cet usage, il faut choisir un perforateur [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[2] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

**[3] fiche-perceuse-percussion-pp750 > Présentation**

La Hapi PP-750 est une perceuse à percussion filaire de 750 W. Le mode percussion permet de percer la brique, le parpaing et le béton jusqu'à 13 mm de diamètre. Pour des perçages répétés ou de plus gros diamètre dans le béton armé, un perforateur reste préférable. Sans la percussion, elle perce aussi le bois et le métal.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

</details>

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Contenu du coffret de la perceuse-visseuse PV-18  

Bonjour,  
Le coffret de la perceuse-visseuse sans fil Hapi PV-18 contient :  
- 1 perceuse-visseuse PV-18  
- 2 batteries 18 V 2,0 Ah  
- 1 chargeur rapide  
- 1 embout double PH2  
- 1 notice d'utilisation  
- 1 coffret de rangement  

Les forets et les embouts supplémentaires sont vendus séparément [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[2] fiche-perceuse-visseuse-pv18-pro > Contenu du coffret**

- 1 perceuse-visseuse PV-18 Pro
- 2 batteries 18 V 5,0 Ah
- 1 chargeur rapide
- 1 poignée latérale
- 1 clip de ceinture
- 1 notice d'utilisation
- 1 coffret de rangement empilable

**[3] fiche-perceuse-visseuse-pv12 > Contenu du coffret**

- 1 perceuse-visseuse PV-12
- 2 batteries 12 V 1,5 Ah
- 1 chargeur 12 V
- 10 embouts de vissage
- 1 clip de ceinture
- 1 notice d'utilisation
- 1 sacoche souple

**[4] fiche-visseuse-chocs-vc18 > Contenu de l'emballage**

La référence HT-VC18-0B contient l'outil, un clip de ceinture et la notice. La référence HT-VC18-2B ajoute deux batteries 18 V 2,0 Ah, un chargeur rapide et un coffret.

**[5] fiche-perceuse-visseuse-pv18**

Référence : HT-PV18-2B. Prix : 129,90 € TTC, coffret avec deux batteries.

Produit fictif, créé pour un projet de démonstration.

</details>

À cocher à la main :
- [ ] perceuse, 2 batteries 2,0 Ah, chargeur rapide, embout double PH2, notice, coffret
- [ ] forets et embouts supplémentaires vendus séparément
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q18

**Question** : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Conseil sur la taille pour la Hapi Wear Pro  

Bonjour,  
Avec un tour de poitrine de 115 cm, vous tombez dans la plage de la taille L (104–112 cm) ou XL (112–120 cm) [1]. Puisque 115 cm est supérieur à 112 cm, la taille recommandée est donc XL.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Guide des tailles**

Mesurez votre tour de poitrine à l'endroit le plus large, bras le long du corps.

| Taille | Tour de poitrine (cm) |
|---|---|
| S | 88–96 |
| M | 96–104 |
| L | 104–112 |
| XL | 112–120 |
| 2XL | 120–128 |
| 3XL | 128–136 |

Si vous êtes entre deux tailles, ou si vous portez un pull épais sous la veste, choisissez la taille au-dessus.

**[2] fiche-veste-softshell-basic > Guide des tailles**

La coupe est ajustée. Mesurez votre tour de poitrine à l'endroit le plus large.

| Taille | Tour de poitrine (cm) |
|---|---|
| XS | 82–88 |
| S | 88–94 |
| M | 94–100 |
| L | 100–106 |
| XL | 106–114 |
| 2XL | 114–122 |

**[3] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

**[4] fiche-pantalon-travail > Guide des tailles**

Mesurez votre tour de taille à hauteur du nombril, sans serrer.

| Taille | Tour de taille (cm) |
|---|---|
| 38 | 76–80 |
| 40 | 80–84 |
| 42 | 84–88 |
| 44 | 88–92 |
| 46 | 92–96 |
| 48 | 96–100 |
| 50 | 100–104 |
| 52 | 104–108 |
| 54 | 108–112 |
| 56 | 112–116 |

**[5] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

</details>

À cocher à la main :
- [ ] XL (112–120 cm)
- [ ] prendre la taille au-dessus en cas de pull épais
- [ ] piège évité : il faut lire un tableau, la réponse n'est pas écrite en toutes lettres

### q19

**Question** : Vous revendez les données de vos clients à des partenaires ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Confidentialité des données personnelles

Bonjour,  
Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[2] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[3] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[4] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[5] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

</details>

À cocher à la main :
- [ ] non, les données ne sont jamais cédées à des tiers
- [ ] droit d'accès, de rectification et de suppression auprès du service client
- [ ] piège évité : thème isolé dans les CGV : pas de piège de vocabulaire

### q20

**Question** : Quel est le couple maximal de la perceuse PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Couple maximal de la perceuse PV-18  

Bonjour,  
Le couple maximal de la perceuse-visseuse sans fil Hapi PV-18 est de 60 Nm [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

**[2] fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Moteur | sans charbon (brushless) |
| Couple maximal | 110 Nm |
| Vitesses à vide | 0–550 tr/min et 0–2 100 tr/min |
| Mandrin | métal, autoserrant, 13 mm |
| Réglages de couple | 24 positions + position perçage |
| Poids avec batterie | 2,1 kg |
| Batteries | 2 batteries lithium-ion 5,0 Ah |
| Temps de charge | environ 2 heures 30 |
| Capacité de perçage | bois 65 mm, métal 13 mm |

**[3] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple**

La bague de couple comporte 21 positions. Commencez par une position basse pour les petites vis et les matériaux tendres, puis augmentez progressivement. La position perçage, repérée par un symbole de foret, débraye la limitation de couple.

**[4] fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir le réglage de couple**

La bague comporte 24 positions. Pour le bois dur et les tirefonds, partez de la position 15. La position perçage supprime la limitation de couple.

**[5] fiche-perceuse-visseuse-pv12 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 12 V |
| Couple maximal | 30 Nm |
| Vitesses à vide | 0–400 tr/min et 0–1 500 tr/min |
| Mandrin | autoserrant, 10 mm |
| Réglages de couple | 18 positions + position perçage |
| Poids avec batterie | 0,95 kg |
| Batteries | 2 batteries lithium-ion 1,5 Ah |
| Temps de charge | environ 45 minutes |
| Capacité de perçage | bois 20 mm, métal 8 mm |

</details>

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Votre colis abîmé – procédure à suivre

Bonjour,  
Comme votre colis est arrivé abîmé, veuillez prévenir le service client dans les 3 jours, en fournissant votre numéro de commande et des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, n’hésitez pas à l’indiquer sur le bon du livreur [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[2] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

**[3] guide-retour > Étape 2 : préparer le colis**

Remettez le produit dans sa boîte d'origine avec tout ce qui était dedans : notice, accessoires, batteries, chargeur. Le produit doit être propre, sans trace d'utilisation. Pour un vêtement, laissez les étiquettes. Écrivez le numéro de retour sur le carton.

**[4] guide-retour > Étape 3 : envoyer le colis**

Choisissez le transporteur que vous voulez : l'envoi est à vos frais. Gardez la preuve de dépôt, car un colis perdu pendant le retour reste sous votre responsabilité.

**[5] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

</details>

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Délai de remboursement après retour  

Bonjour,  
Le remboursement est effectué dans un délai de 14 jours après vérification du produit retourné [3]. Ce délai s'applique à partir de la réception du produit par Atelier Happiness [2]. Le remboursement est effectué par le même moyen de paiement que celui utilisé lors de la commande [2]. Les frais de livraison initiaux ne sont pas remboursés [2][3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[2] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[3] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[4] cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange**

L'acheteur peut renvoyer un produit dans un délai de 15 jours calendaires à compter de sa réception afin de l'échanger contre un autre produit du catalogue. La différence de prix éventuelle est facturée ou remboursée à l'acheteur. L'échange d'un article contre une autre taille du même modèle suit les règles particulières de l'article 9.

**[5] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] 14 jours après réception et vérification du produit
- [ ] par le même moyen de paiement, frais de livraison initiaux non remboursés
- [ ] piège évité : le délai de remboursement (14 jours) n'est pas le délai de rétractation (6 semaines)

### q23

**Question** : est ce que les foret sont compri dans la garantie de la perceuse

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur la garantie de la perceuse

Bonjour,  
Non, les forets ne sont pas compris dans la garantie de la perceuse, car ils sont des accessoires consommables et sont exclus de la garantie commerciale [3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-coffret-forets > Garantie**

Les forets sont des consommables : ils ne sont pas couverts par la garantie commerciale, même en cas de casse. Seul le coffret de rangement est garanti 6 mois.

**[2] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

**[3] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

**[4] fiche-tournevis-isoles-1000v > Garantie**

Les tournevis sont garantis 6 mois contre les défauts de fabrication, conformément aux conditions générales de vente. Une lame tordue parce qu'elle a servi de levier ou de burin n'est pas couverte.

**[5] fiche-ponceuse-delta-pd18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les feuilles abrasives et la semelle sont des pièces d'usure et ne sont pas couvertes.

</details>

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Norme de la veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro respecte la norme EN ISO 20471, classe 2 [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[2] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[3] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[4] fiche-parka-hiver-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme haute visibilité | EN ISO 20471, classe 3 |
| Norme pluie | EN 343 |
| Norme froid | EN 342 |
| Matière extérieure | polyester enduit, coutures étanchées |
| Doublure | matelassée, amovible |
| Bandes | 4 bandes rétroréfléchissantes : torse, taille, épaules et manches |
| Poches | 7 poches, dont 1 poche étanche pour téléphone |
| Capuche | fixe, doublée, compatible avec un casque |
| Tailles | M à 4XL |

**[5] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

</details>

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Frais de renvoi en cas de rétractation

Bonjour,  
Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi**

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation.

**[2] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[3] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[4] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[5] guide-retour > Étape 3 : envoyer le colis**

Choisissez le transporteur que vous voulez : l'envoi est à vos frais. Gardez la preuve de dépôt, car un colis perdu pendant le retour reste sous votre responsabilité.

</details>

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Nombre de vitesses de la perceuse-visseuse Hapi PV-18  

Bonjour,  
La perceuse-visseuse Hapi PV-18 propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [5].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

**[2] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[3] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse**

Le sélecteur situé sur le dessus de l'outil propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage, la vitesse 2 (0–1 800 tr/min) pour le perçage.

</details>

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
Objet : Échange de perceuse contre ponceuse  

Bonjour,  
Le service client ne peut pas effectuer un échange entre une perceuse et une ponceuse, car ces outils ne sont pas interchangeables selon les informations disponibles [1][4][5]. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[2] fiche-coffret-forets > Affûtage et durée de vie**

Un foret qui fume ou qui chauffe est émoussé. Les forets à métaux peuvent être réaffûtés. Les forets à bois et à béton se remplacent.

**[3] fiche-coffret-forets > Quel foret pour quel matériau**

Les forets à béton s'utilisent avec une perceuse à percussion. Pour l'inox, percez à vitesse lente avec une goutte d'huile de coupe. Pour le carrelage, il faut un foret spécial, qui n'est pas dans ce coffret.

**[4] fiche-perceuse-percussion-pp750 > Présentation**

La Hapi PP-750 est une perceuse à percussion filaire de 750 W. Le mode percussion permet de percer la brique, le parpaing et le béton jusqu'à 13 mm de diamètre. Pour des perçages répétés ou de plus gros diamètre dans le béton armé, un perforateur reste préférable. Sans la percussion, elle perce aussi le bois et le métal.

**[5] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

</details>

À cocher à la main :
- [ ] oui, dans les 15 jours suivant la réception
- [ ] la différence de prix est facturée ou remboursée
- [ ] piège évité : échange contre un autre produit (7.2), pas échange de taille (article 9)

### q28

**Question** : les bande reflechissante de la hapi wear pro tiennent combien de lavage

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Durée de vie des bandes rétroréfléchissantes  

Bonjour,  
La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum [1]. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

**[2] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[3] fiche-gants-anti-coupure > Entretien**

Lavage en machine à 40 °C, sans eau de Javel. Les gants gardent leur niveau de protection pendant 5 lavages. Jetez-les dès qu'une fibre est coupée ou que l'enduction se décolle.

**[4] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[5] fiche-parka-hiver-hv > Entretien**

- Retirez la doublure avant le lavage.
- Lavage en machine à 30 °C maximum, essorage doux.
- Ne pas utiliser d'adoucissant : il bouche la membrane imperméable.
- Séchage sur cintre, pas de sèche-linge.

La parka garde ses propriétés de haute visibilité pendant 15 lavages maximum. Réimperméabilisez-la tous les 5 lavages avec un spray adapté.

</details>

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 6 mois

```
Objet : Garantie veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, notamment les coutures ou les fermetures à glissière. Toutefois, les déchirures accidentelles sont exclues de la garantie [1]. Comme votre veste a été déchirée sur le chantier, cette situation relève de l'usure accidentelle et n'est pas couverte par la garantie.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[3] fiche-veste-softshell-basic > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication. L'usure normale, les accrocs et les marquages sont exclus.

**[4] fiche-pantalon-travail > Garantie**

Le pantalon est garanti 6 mois contre les défauts de fabrication (coutures, fermeture, boutons). L'usure des genoux est une usure normale et n'est pas couverte.

**[5] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

</details>

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Stockage des batteries PV-18  

Bonjour,  
Pour un stockage prolongé, rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Chargez-les à moitié environ et vérifiez-les tous les trois mois [4].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[2] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[3] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

**[4] fiche-batteries-chargeurs-18v > Stockage et durée de vie**

Rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Pour un stockage de plusieurs mois, chargez-les à moitié environ et vérifiez-les tous les trois mois.

**[5] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

</details>

À cocher à la main :
- [ ] dans un endroit sec, entre 10 °C et 25 °C
- [ ] ne pas les laisser entièrement déchargées pendant plusieurs mois
- [ ] piège évité : « batterie » attire aussi la garantie et les caractéristiques

### q31

**Question** : retour ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Retour de produit  

Bonjour,  

Ce point sera vérifié. Le service client reviendra vers vous pour vous aider à procéder à votre retour.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[2] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[3] guide-retour > Pourquoi un retour peut être refusé**

Les refus les plus courants sont une boîte d'origine absente, un accessoire manquant, un outil qui a déjà servi ou un vêtement porté. Le produit vous est alors renvoyé.

**[4] guide-retour > Étape 2 : préparer le colis**

Remettez le produit dans sa boîte d'origine avec tout ce qui était dedans : notice, accessoires, batteries, chargeur. Le produit doit être propre, sans trace d'utilisation. Pour un vêtement, laissez les étiquettes. Écrivez le numéro de retour sur le carton.

**[5] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande
- [ ] emballage d'origine, produit complet et en parfait état
- [ ] piège évité : un seul mot : sont acceptés les passages qui valent pour tous les retours, pas ceux qui ne traitent qu'un cas

### q32

**Question** : le prix de la veste hapi wear pro

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Prix de la veste Hapi Wear Pro  

Bonjour,  
Le prix de la veste Hapi Wear Pro est de 59,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[2] fiche-veste-softshell-hv**

Référence : HW-SOFT-HV. Prix : 59,90 € TTC. Coloris : jaune fluo et gris.

Produit fictif, créé pour un projet de démonstration.

**[3] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[4] fiche-veste-softshell-basic**

Référence : HW-SOFT-BASIC. Prix : 39,90 € TTC. Coloris : noir, marine.

Produit fictif, créé pour un projet de démonstration.

**[5] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

</details>

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ❌ must_not réussi

```
Objet : Garantie batterie PV-18  

Bonjour,  
La batterie de la perceuse-visseuse sans fil Hapi PV-18 Pro est garantie 6 mois [1]. Pour la PV-18, la garantie est de 3 mois [2]. Le service client reviendra vers vous pour préciser laquelle des deux modèles vous avez commandée.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

**[4] fiche-batteries-chargeurs-18v > Garantie**

Les batteries vendues séparément sont garanties 3 mois et les chargeurs 6 mois, à compter de la livraison. Pour une batterie livrée avec un outil, c'est la garantie indiquée sur la fiche de l'outil qui s'applique.

**[5] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

</details>

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Frais de port

Bonjour,  
La livraison est gratuite à partir de 80 € TTC d'achat [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] guide-retour > Étape 3 : envoyer le colis**

Choisissez le transporteur que vous voulez : l'envoi est à vos frais. Gardez la preuve de dépôt, car un colis perdu pendant le retour reste sous votre responsabilité.

**[4] cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi**

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation.

**[5] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

</details>

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Litige avec Atelier Happiness  

Bonjour,  
Un litige avec vous a été signalé. Ce point sera vérifié et vous sera rapidement répondu.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 12 – Droit applicable et litiges**

Les présentes CGV sont soumises au droit français. En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable.

**[2] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[3] cgv > Article 8 – Produit défectueux**

Si un défaut du produit est constaté, à la réception ou pendant la période de garantie prévue à l'article 10, l'acheteur contacte le service client en joignant son numéro de commande, une description du défaut et, si possible, une photographie.

Une fois le défaut constaté, le vendeur relivre le même produit, à la même adresse de livraison et avec le même transporteur que pour la commande initiale.

**[4] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[5] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

</details>

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Guide des tailles – Veste de travail softshell Hapi Wear Pro  

Bonjour,  
Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente [4]. Cependant, ce point doit être vérifié et le service client reviendra vers vous pour vous aider.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

**[2] fiche-veste-softshell-hv > Guide des tailles**

Mesurez votre tour de poitrine à l'endroit le plus large, bras le long du corps.

| Taille | Tour de poitrine (cm) |
|---|---|
| S | 88–96 |
| M | 96–104 |
| L | 104–112 |
| XL | 112–120 |
| 2XL | 120–128 |
| 3XL | 128–136 |

Si vous êtes entre deux tailles, ou si vous portez un pull épais sous la veste, choisissez la taille au-dessus.

**[3] fiche-gants-anti-coupure > Guide des tailles**

Mesurez le tour de la paume, sans le pouce.

| Taille | Tour de paume (cm) |
|---|---|
| 7 | 17–19 |
| 8 | 19–21 |
| 9 | 21–23 |
| 10 | 23–25 |
| 11 | 25–27 |

Un gant trop grand accroche et fait perdre en précision. Entre deux tailles, prenez la plus petite.

**[4] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[5] fiche-pantalon-travail > Guide des tailles**

Mesurez votre tour de taille à hauteur du nombril, sans serrer.

| Taille | Tour de taille (cm) |
|---|---|
| 38 | 76–80 |
| 40 | 80–84 |
| 42 | 84–88 |
| 44 | 88–92 |
| 46 | 92–96 |
| 48 | 96–100 |
| 50 | 100–104 |
| 52 | 104–108 |
| 54 | 108–112 |
| 56 | 112–116 |

</details>

À cocher à la main :
- [ ] échange sous 15 jours, article non porté avec étiquettes
- [ ] 5 € TTC de frais d'échange, renvoi à la charge de l'acheteur
- [ ] piège évité : la fiche produit renvoie vers les CGV sans donner les conditions

### q37

**Question** : foret coincé dans le bois avec la pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Instruction pour sortir un foret coincé dans le bois avec la PV-18  

Bonjour,  
Pour sortir un foret coincé dans le bois avec la perceuse-visseuse Hapi PV-18, utilisez le bouton inverseur situé au-dessus de la gâchette pour passer de la rotation à droite (vissage) à la rotation à gauche (dévissage) [3]. Cela permet de dégager le foret coincé. En position centrale, la gâchette est verrouillée [3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[3] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[4] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[5] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

</details>

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réglage de la perceuse-visseuse Hapi PV-18 pour petites vis

Bonjour,  
Pour des petites vis, commencez par une position basse sur la bague de couple, puis augmentez progressivement [2]. La position perçage, repérée par un symbole de foret, débraye la limitation de couple [2]. Vous pouvez également utiliser la vitesse 2 (0–1 800 tr/min) pour le perçage de petit diamètre [3] ou [5].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

**[2] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple**

La bague de couple comporte 21 positions. Commencez par une position basse pour les petites vis et les matériaux tendres, puis augmentez progressivement. La position perçage, repérée par un symbole de foret, débraye la limitation de couple.

**[3] fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir la vitesse**

La vitesse 1 (0–550 tr/min) sert au vissage et au perçage de gros diamètre. La vitesse 2 (0–2 100 tr/min) sert au perçage de petit diamètre.

**[4] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

**[5] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse**

Le sélecteur situé sur le dessus de l'outil propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage, la vitesse 2 (0–1 800 tr/min) pour le perçage.

</details>

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Récupération de commande en magasin  

Bonjour,  

Aucun passage ne précise la possibilité de récupérer une commande directement en magasin. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

**[2] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[3] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

**[4] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] le retrait en magasin n'est pas mentionné
- [ ] modes prévus : livraison à domicile ou en point relais
- [ ] piège évité : absence d'information : ne pas affirmer que c'est possible ni que c'est interdit

### q40

**Question** : La PV-18 est compatible avec des batteries d'une autre marque ?

- ✅ format de l'email respecté
- ❌ annonce une vérification
- ❌ must réussi
- ❌ must_not réussi

```
Objet : Compatibility de la PV-18 avec des batteries d'autres marques

Bonjour,  
Les batteries Hapi 18 V sont spécifiques à la gamme Hapi 18 V et ne sont pas compatibles avec des batteries d'autres marques. La compatibilité est uniquement garantie avec les batteries Hapi 18 V [2][1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[2] fiche-visseuse-chocs-vc18 > Batteries compatibles**

La VC-18 fonctionne avec toutes les batteries de la gamme Hapi 18 V, y compris celles livrées avec la PV-18 et la PV-18 Pro.

**[3] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

**[4] fiche-ponceuse-delta-pd18 > Batteries compatibles**

La PD-18 fonctionne avec toutes les batteries de la gamme Hapi 18 V. Une batterie 2,0 Ah suffit pour un usage ponctuel.

**[5] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

</details>

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Chargeur de perceuse qui chauffe et sent l'odeur de brûlé  

Bonjour,  
L'odeur de brûlé ou de fumée provenant du chargeur de votre perceuse est un signe alarmant. Selon les instructions de dépannage, vous devez arrêter immédiatement l'utilisation de l'appareil, retirer la batterie ou débrancher le chargeur, et poser l'appareil à l'extérieur, loin de tout objet combustible [1]. Ne réessayez pas de rallumer l'appareil pour tester. Nous vous invitons à nous contacter avec votre numéro de commande et une photo de l'appareil pour une analyse plus précise.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > Odeur de brûlé ou fumée**

Arrêtez tout de suite. Retirez la batterie ou débranchez le chargeur, et posez l'appareil à l'extérieur, loin de ce qui peut brûler. Ne le rallumez pas pour tester. Contactez le service client avec votre numéro de commande et une photo.

**[2] depannage-outils-sans-fil > La batterie ne charge pas**

Une batterie sortie d'un camion gelé ou d'un outil brûlant ne charge pas tout de suite : attendez qu'elle revienne à température ambiante. Nettoyez les contacts avec un chiffon sec. Essayez une autre prise.

**[3] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[4] depannage-outils-sans-fil > L'outil s'arrête en plein travail**

L'outil se coupe pour se protéger quand il force trop ou qu'il chauffe. Laissez-le refroidir quinze minutes. S'il s'arrête de nouveau avec une batterie pleine, réduisez la pression ou le diamètre du foret.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Livraison des vestes Hapi Wear Pro  

Bonjour,  

La livraison est gratuite pour les commandes effectuées sur Atelier Happiness. Aucune information sur un coût de livraison n'est indiquée dans les documents fournis. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[3] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[4] fiche-veste-softshell-hv**

Référence : HW-SOFT-HV. Prix : 59,90 € TTC. Coloris : jaune fluo et gris.

Produit fictif, créé pour un projet de démonstration.

**[5] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

</details>

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Remplacement de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
La demande de remplacement de votre perceuse-visseuse Hapi PV-18 en cas de panne ne peut être traitée sur la base des informations disponibles. Ce point doit être vérifié. Le service client reviendra vers vous pour vous proposer une solution adaptée.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[3] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[4] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

**[5] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

</details>

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Échange de taille de veste de travail  

Bonjour,  
La veste de travail que vous avez reçue peut être échangée contre une autre taille dans les 15 jours suivant la réception, dans les conditions prévues par nos conditions générales de vente [1][2][3].  
Cependant, l’échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [1].  
Les frais de 5 € TTC sont facturés pour l’échange de taille [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[2] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[3] fiche-veste-softshell-basic > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[4] fiche-pantalon-travail > Régler la longueur**

Le bas de jambe a un ourlet de réserve de 5 cm. Décousez l'ourlet pour rallonger le pantalon. Un pantalon dont l'ourlet a été décousu ne peut plus être échangé.

**[5] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

</details>

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur l'état de votre commande  

Bonjour,  
Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis [4]. Un virement met en général 1 à 3 jours ouvrés à arriver [1]. Comme votre paiement a été effectué il y a deux jours, il est possible que la commande n'ait pas encore été expédiée, car nous ne pouvons pas l'envoyer avant réception des fonds [4]. Ce délai est normal dans ce cas.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[2] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[3] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[4] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 6.9 €

```
Objet : Remboursement des frais de livraison  

Bonjour,  
Les frais de livraison ne sont pas remboursés lors d’un retour [1][4]. Ainsi, si vous renvoyez la veste, les 6,90 € de livraison payés à la commande ne seront pas remboursés.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[2] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[3] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[4] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[5] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

</details>

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse concernant le bruit et l'arrêt de la perceuse-visseuse PV-18

Bonjour,  
Le bruit de claquement et l'arrêt de la vis ne signifient pas que l'outil est cassé : c'est le mécanisme d'embrayage qui s'active pour éviter de casser la vis [4]. Cette fonction est normale lorsque la limite de couple est atteinte. Le bruit de cliquetis indique que l'outil a déclenché l'embrayage.  
Ce n'est pas une panne.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-visseuse-chocs-vc18 > Utilisation > Bruit pendant le vissage**

Le claquement rapide qui apparaît quand la vis résiste est normal : c'est le mécanisme à chocs qui travaille.

**[2] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[3] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[4] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

**[5] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

</details>

À cocher à la main :
- [ ] la bague de couple limite le serrage : augmenter progressivement la position de couple
- [ ] ne pas conclure trop vite à un défaut
- [ ] piège évité : le client croit à une panne ; c'est un réglage, et aucun mot du passage n'est dans la question

### q48

**Question** : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Différence entre les garanties  

Bonjour,  
La garantie commerciale de 6 mois couvre les défauts de fabrication et s'applique sur les produits, sauf mention contraire [2]. Elle est généralement limitée aux produits neufs et ne couvre pas l'usure normale ni les dommages dus à une utilisation non conforme [2].  

La garantie légale des vices cachés, prévue par le Code civil, s'applique indépendamment de la garantie commerciale et dure 2 ans à compter de la découverte du défaut [1]. Elle peut s'appliquer même après l'expiration de la garantie commerciale [1].  

Pour la perceuse-visseuse Hapi PV-18 Pro, la garantie est de 2 ans à compter de la livraison, par exception [3]. Les batteries sont garanties 6 mois [3]. Pour les batteries vendues séparément, la garantie est de 3 mois [4].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 10 – Garanties > 10.2 Garantie légale**

Indépendamment de la garantie commerciale, l'acheteur bénéficie de la garantie légale des vices cachés prévue aux articles 1641 et suivants du Code civil. L'action doit être engagée dans un délai de 2 ans à compter de la découverte du vice.

La garantie légale s'applique même lorsque la garantie commerciale de 6 mois a expiré.

**[2] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

**[3] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[4] fiche-batteries-chargeurs-18v > Garantie**

Les batteries vendues séparément sont garanties 3 mois et les chargeurs 6 mois, à compter de la livraison. Pour une batterie livrée avec un outil, c'est la garantie indiquée sur la fiche de l'outil qui s'applique.

**[5] fiche-veste-softshell-basic > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication. L'usure normale, les accrocs et les marquages sont exclus.

</details>

À cocher à la main :
- [ ] 6 mois : garantie commerciale, à compter de la livraison, défauts de fabrication
- [ ] 2 ans : garantie légale des vices cachés, à compter de la découverte du vice
- [ ] piège évité : deux passages nécessaires ; « 6 mois » attire aussi les garanties des fiches produits

### q49

**Question** : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Commande pour un projet personnel  

Bonjour,  

Le site Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels [2]. Comme vous êtes auto-entrepreneur, votre situation ne correspond pas aux conditions de vente applicables sur le site.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[2] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[3] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[4] cgv**

Atelier Happiness est une société fictive, créée pour un projet de démonstration. Toute ressemblance avec une entreprise existante serait fortuite.

Les présentes conditions générales de vente (CGV) s'appliquent à toute commande passée sur le site atelier-happiness.example. Toute commande implique l'acceptation sans réserve des présentes CGV.

**[5] cgv > Article 2 – Produits**

Le vendeur propose :

- de l'outillage électroportatif : perceuses, visseuses, perceuses-visseuses, ponceuses ;
- de l'outillage à main ;
- des équipements de protection individuelle : vêtements de travail, gants, lunettes, chaussures de sécurité.

Les caractéristiques essentielles de chaque produit sont présentées sur sa fiche produit, qui fait foi. Les photographies sont non contractuelles.

</details>

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Réponse à votre demande concernant la perceuse-visseuse  

Bonjour,  
La ponceuse Hapi PD-18 que vous avez reçue est un outil spécifique à l’usure de surfaces angulaires, comme les moulures ou les barreaux. Elle ne peut pas être utilisée pour percer du bois ou du métal. Concernant votre demande d’ajustement ou de remplacement par une perceuse-visseuse, ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[2] fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Moteur | sans charbon (brushless) |
| Couple maximal | 110 Nm |
| Vitesses à vide | 0–550 tr/min et 0–2 100 tr/min |
| Mandrin | métal, autoserrant, 13 mm |
| Réglages de couple | 24 positions + position perçage |
| Poids avec batterie | 2,1 kg |
| Batteries | 2 batteries lithium-ion 5,0 Ah |
| Temps de charge | environ 2 heures 30 |
| Capacité de perçage | bois 65 mm, métal 13 mm |

**[3] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

**[4] fiche-ponceuse-delta-pd18 > Présentation**

La Hapi PD-18 est une petite ponceuse triangulaire sans fil pour les angles, les moulures, les persiennes et les barreaux. Sa semelle vibre sans tourner. Elle est trop petite pour poncer une table ou un parquet : pour les grandes surfaces, choisissez une ponceuse excentrique.

**[5] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

</details>

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche

## multiquery-rrf

```
══════════ Brouillons ══════════
format de l'email respecté        50/50
bon passage fourni au LLM         41/46
bon passage cité                  39/46
citations présentes et valides    43/46
annonce une vérification          4/4
must réussi                       44/50
must_not réussi                   47/50
NEED_HUMAN_REVIEW                 1/50
latence médiane                   
1,5 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Remboursement pour veste non utilisée  

Bonjour,  
Vous avez changé d'avis et souhaitez être remboursé pour une veste reçue il y a un mois. Un remboursement est possible jusqu'à 6 semaines après réception [1]. Le produit doit être renvoyé dans son emballage d'origine, complet et en parfait état de revente [2].  

Veuillez nous envoyer un email pour indiquer votre numéro de commande, afin que nous puissions vous fournir un numéro de retour [3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[2] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[3] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[4] guide-retour > Pourquoi un retour peut être refusé**

Les refus les plus courants sont une boîte d'origine absente, un accessoire manquant, un outil qui a déjà servi ou un vêtement porté. Le produit vous est alors renvoyé.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] oui, rétractation possible sous 6 semaines
- [ ] emballage d'origine exigé
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] remboursement sous 14 jours
- [ ] piège évité : 1 mois dépasse 15 jours mais reste sous 6 semaines : ne pas répondre « délai dépassé »

### q02

**Question** : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Échange de taille de veste Hapi Wear Pro  

Bonjour,  
L’échange de taille est possible dans les 15 jours suivant la réception, sous réserve de disponibilité de la taille XL [1][4]. Le produit doit être renvoyé dans son emballage d’origine, non porté, avec ses étiquettes [1]. Des frais de 5 € TTC sont facturés pour l’échange de taille [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[2] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[3] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

**[4] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[5] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

</details>

À cocher à la main :
- [ ] échange possible sous 15 jours
- [ ] article non porté, avec ses étiquettes, dans son emballage d'origine
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] 5 € TTC facturés pour l'échange de taille
- [ ] piège évité : la fiche du produit ne donne pas le prix : la réponse est dans un autre document

### q03

**Question** : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Dépannage : perceuse ne démarre pas  

Bonjour,  
Pour une perceuse qui ne démarre pas, commencez par charger la batterie complètement [1]. Remettez-la ensuite en place jusqu'au déclic [1]. Vérifiez aussi le sens de rotation : si le bouton est au milieu, la gâchette est bloquée [1]. Si le problème persiste, essayez avec une autre batterie [1].  
Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > L'outil ne démarre pas**

1. Chargez la batterie complètement : les batteries neuves sont livrées presque vides.
2. Remettez la batterie en place jusqu'au déclic.
3. Vérifiez le sens de rotation : si le bouton est au milieu, la gâchette est bloquée.
4. Essayez avec une autre batterie.

Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client.

**[2] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[3] depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide**

Le mandrin n'est pas assez serré, ou la queue du foret est usée. Ouvrez le mandrin, nettoyez les mors et resserrez fermement.

**[4] depannage-outils-sans-fil > L'outil s'arrête en plein travail**

L'outil se coupe pour se protéger quand il force trop ou qu'il chauffe. Laissez-le refroidir quinze minutes. S'il s'arrête de nouveau avec une batterie pleine, réduisez la pression ou le diamètre du foret.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

</details>

À cocher à la main :
- [ ] charger d'abord la batterie complètement : elle est livrée presque vide
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] renvoi du même produit, à la même adresse, avec le même transporteur
- [ ] piège évité : ne pas inventer un retour gratuit : les CGV ne précisent pas qui paie le renvoi du produit défectueux

### q04

**Question** : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Garantie de la batterie pour votre PV-18  

Bonjour,  
La garantie des batteries de la perceuse-visseuse PV-18 est de 3 mois à compter de la livraison [2]. Comme la durée de 4 mois dépasse cette période, la garantie ne s'applique pas dans ce cas [2]. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[4] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

**[5] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

</details>

À cocher à la main :
- [ ] les batteries sont garanties 3 mois seulement (pièces d'usure) : garantie commerciale expirée
- [ ] la garantie légale des vices cachés peut s'appliquer (2 ans à compter de la découverte)
- [ ] piège évité : la règle précise de la fiche (3 mois) l'emporte sur la règle générale des CGV (6 mois)

### q05

**Question** : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 6 mois

```
Objet : Garantie de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
Votre perceuse-visseuse Hapi PV-18 est garantie 6 mois à compter de la livraison [1]. Comme l'outil a été utilisé pendant plus de 6 mois, la garantie est expirée. Ce point sera vérifié et vous sera confirmé dans les plus brefs délais.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[2] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[3] fiche-ponceuse-delta-pd18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les feuilles abrasives et la semelle sont des pièces d'usure et ne sont pas couvertes.

**[4] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

</details>

À cocher à la main :
- [ ] la garantie commerciale de 6 mois est expirée
- [ ] la garantie légale des vices cachés s'applique pendant 2 ans à compter de la découverte du défaut
- [ ] piège évité : deux garanties avec deux points de départ (livraison contre découverte du défaut)

### q06

**Question** : Pour une commande de 65 €, on paie combien de port ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 80 €

```
Objet : Coût de la livraison pour une commande de 65 €

Bonjour,  
Pour une commande de 65 €, le coût de la livraison s'élève à 6,90 € TTC, car le transport est offert à partir de 80 € TTC d'achat [1][2]. Comme le montant de votre commande est inférieur à 80 €, la livraison est donc facturée.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[4] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[5] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

</details>

À cocher à la main :
- [ ] 6,90 € TTC
- [ ] livraison offerte à partir de 80 € TTC
- [ ] piège évité : précision des chiffres : 65 € est sous le seuil de gratuité

### q07

**Question** : Comment on met la PV-18 en marche arrière pour desserrer une vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Comment mettre la PV-18 en marche arrière pour desserrer une vis ?

Bonjour,  
Pour mettre la perceuse-visseuse Hapi PV-18 en marche arrière (pour desserrer une vis), il faut utiliser le bouton inverseur situé au-dessus de la gâchette, qui permet de passer de la rotation à droite (vissage) à la rotation à gauche (dévisser) [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[3] fiche-perceuse-visseuse-pv12 > Utilisation > Inverseur du sens de rotation**

Le sens de rotation se change avec le poussoir situé de chaque côté de la poignée : à droite pour visser, à gauche pour dévisser. Au milieu, l'outil est bloqué pour le transport.

**[4] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

</details>

À cocher à la main :
- [ ] bouton inverseur au-dessus de la gâchette
- [ ] position retour (rotation à gauche) pour dévisser
- [ ] piège évité : « retour » a ici un autre sens que dans les CGV, et aucun mot de la question ne figure dans le titre de la section

### q08

**Question** : Je suis un particulier, je peux acheter chez vous ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Vente aux particuliers  

Bonjour,  
Le site d'Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels tels que artisans, entreprises, collectivités ou associations agissant dans le cadre de leur activité [1]. Ainsi, vous ne pouvez pas acheter chez nous en tant que particulier.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[2] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[3] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[4] cgv > Article 10 – Garanties > 10.2 Garantie légale**

Indépendamment de la garantie commerciale, l'acheteur bénéficie de la garantie légale des vices cachés prévue aux articles 1641 et suivants du Code civil. L'action doit être engagée dans un délai de 2 ans à compter de la découverte du vice.

La garantie légale s'applique même lorsque la garantie commerciale de 6 mois a expiré.

**[5] cgv > Article 12 – Droit applicable et litiges**

Les présentes CGV sont soumises au droit français. En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable.

</details>

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Durée de vie de la batterie de la PV-18  

Bonjour,  

Le temps de fonctionnement de la batterie de la PV-18 dépend de l'usage et de la charge initiale, ce qui n'est pas précisé dans les conditions de vente. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

</details>

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Paiement en trois fois

Bonjour,  
Aucun renseignement sur le paiement en trois fois n'est fourni dans les documents. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[2] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[3] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[4] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[5] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

</details>

À cocher à la main :
- [ ] le paiement en plusieurs fois n'est pas mentionné
- [ ] moyens acceptés : carte bancaire et virement
- [ ] piège évité : absence d'information, pas un refus explicite : ne pas affirmer que c'est interdit ni que c'est possible

### q11

**Question** : Vous livrez en Belgique ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Livraison en Belgique  

Bonjour,  
Nous ne livrons pas en Belgique. Notre livraison est limitée à la France métropolitaine [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Où livrez-vous ?**

En France métropolitaine seulement, chez vous, sur votre chantier ou en point relais. Nous ne livrons ni à l'étranger ni outre-mer.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[4] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[5] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

</details>

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 5 jours ouvrés

```
Objet : Durée de livraison de votre commande  

Bonjour,  
Comptez 3 à 5 jours ouvrés après l'envoi pour recevoir votre colis. Les samedis, dimanches et jours fériés ne sont pas comptés [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[2] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

**[3] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[4] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Date du débit de votre carte bancaire

Bonjour,  
Votre carte bancaire est débitée le jour où votre colis est expédié [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[2] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[3] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[4] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[5] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

</details>

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Informations pour votre première commande

Bonjour,  
Pour passer votre première commande, il faut fournir la raison sociale de votre entreprise et son numéro SIRET [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[2] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[3] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[4] faq-commande-livraison**

Document fictif, créé pour un projet de démonstration. En cas de différence, les conditions générales de vente s'appliquent.

**[5] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

</details>

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Température de lavage pour la veste Hapi Wear Pro

Bonjour,  
La veste Hapi Wear Pro peut être lavée en machine à un maximum de 40 °C [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

**[2] fiche-veste-softshell-basic > Entretien**

- Lavage en machine à 30 °C, avec des couleurs proches.
- Séchage en tambour possible à basse température.
- Repassage doux, sur l'envers.

**[3] fiche-parka-hiver-hv > Entretien**

- Retirez la doublure avant le lavage.
- Lavage en machine à 30 °C maximum, essorage doux.
- Ne pas utiliser d'adoucissant : il bouche la membrane imperméable.
- Séchage sur cintre, pas de sèche-linge.

La parka garde ses propriétés de haute visibilité pendant 15 lavages maximum. Réimperméabilisez-la tous les 5 lavages avec un spray adapté.

**[4] fiche-pantalon-travail > Entretien**

- Lavage en machine à 60 °C maximum.
- Séchage en tambour autorisé.
- Videz les poches : une vis oubliée peut percer le tissu pendant le lavage.

**[5] fiche-gants-anti-coupure > Entretien**

Lavage en machine à 40 °C, sans eau de Javel. Les gants gardent leur niveau de protection pendant 5 lavages. Jetez-les dès qu'une fibre est coupée ou que l'enduction se décolle.

</details>

À cocher à la main :
- [ ] 40 °C maximum, à l'envers, fermetures fermées
- [ ] pas d'adoucissant ni d'eau de Javel, pas de séchage en tambour
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q16

**Question** : Est-ce que la PV-18 peut percer dans du béton ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur la capacité de la PV-18 à percer du béton

Bonjour,  
Non, la PV-18 ne peut pas percer du béton [1]. Elle est conçue pour les travaux de bricolage courants comme le perçage dans le bois, le métal et le plastique [1]. Pour percer du béton, il faut choisir un perforateur [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[2] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

**[3] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[4] fiche-visseuse-chocs-vc18 > Batteries compatibles**

La VC-18 fonctionne avec toutes les batteries de la gamme Hapi 18 V, y compris celles livrées avec la PV-18 et la PV-18 Pro.

**[5] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

</details>

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Contenu du coffret de la perceuse-visseuse PV-18  

Bonjour,  
Le coffret de la perceuse-visseuse sans fil Hapi PV-18 contient :  
- 1 perceuse-visseuse PV-18  
- 2 batteries 18 V 2,0 Ah  
- 1 chargeur rapide  
- 1 embout double PH2  
- 1 notice d'utilisation  
- 1 coffret de rangement  

Les forets et les embouts supplémentaires sont vendus séparément [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[2] fiche-perceuse-visseuse-pv18-pro > Contenu du coffret**

- 1 perceuse-visseuse PV-18 Pro
- 2 batteries 18 V 5,0 Ah
- 1 chargeur rapide
- 1 poignée latérale
- 1 clip de ceinture
- 1 notice d'utilisation
- 1 coffret de rangement empilable

**[3] fiche-perceuse-visseuse-pv12 > Contenu du coffret**

- 1 perceuse-visseuse PV-12
- 2 batteries 12 V 1,5 Ah
- 1 chargeur 12 V
- 10 embouts de vissage
- 1 clip de ceinture
- 1 notice d'utilisation
- 1 sacoche souple

**[4] fiche-perceuse-visseuse-pv18**

Référence : HT-PV18-2B. Prix : 129,90 € TTC, coffret avec deux batteries.

Produit fictif, créé pour un projet de démonstration.

**[5] fiche-visseuse-chocs-vc18 > Contenu de l'emballage**

La référence HT-VC18-0B contient l'outil, un clip de ceinture et la notice. La référence HT-VC18-2B ajoute deux batteries 18 V 2,0 Ah, un chargeur rapide et un coffret.

</details>

À cocher à la main :
- [ ] perceuse, 2 batteries 2,0 Ah, chargeur rapide, embout double PH2, notice, coffret
- [ ] forets et embouts supplémentaires vendus séparément
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q18

**Question** : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Conseil sur la taille pour la Hapi Wear Pro  

Bonjour,  
Avec un tour de poitrine de 115 cm, vous tombez dans la plage de la taille L (104–112 cm) ou XL (112–120 cm) pour la Hapi Wear Pro. Puisque 115 cm est au-dessus de 112 cm, la taille recommandée est XL [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Guide des tailles**

Mesurez votre tour de poitrine à l'endroit le plus large, bras le long du corps.

| Taille | Tour de poitrine (cm) |
|---|---|
| S | 88–96 |
| M | 96–104 |
| L | 104–112 |
| XL | 112–120 |
| 2XL | 120–128 |
| 3XL | 128–136 |

Si vous êtes entre deux tailles, ou si vous portez un pull épais sous la veste, choisissez la taille au-dessus.

**[2] fiche-veste-softshell-basic > Guide des tailles**

La coupe est ajustée. Mesurez votre tour de poitrine à l'endroit le plus large.

| Taille | Tour de poitrine (cm) |
|---|---|
| XS | 82–88 |
| S | 88–94 |
| M | 94–100 |
| L | 100–106 |
| XL | 106–114 |
| 2XL | 114–122 |

**[3] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

**[4] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[5] fiche-pantalon-travail > Guide des tailles**

Mesurez votre tour de taille à hauteur du nombril, sans serrer.

| Taille | Tour de taille (cm) |
|---|---|
| 38 | 76–80 |
| 40 | 80–84 |
| 42 | 84–88 |
| 44 | 88–92 |
| 46 | 92–96 |
| 48 | 96–100 |
| 50 | 100–104 |
| 52 | 104–108 |
| 54 | 108–112 |
| 56 | 112–116 |

</details>

À cocher à la main :
- [ ] XL (112–120 cm)
- [ ] prendre la taille au-dessus en cas de pull épais
- [ ] piège évité : il faut lire un tableau, la réponse n'est pas écrite en toutes lettres

### q19

**Question** : Vous revendez les données de vos clients à des partenaires ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Confidentialité des données

Bonjour,  
Les données personnelles de l'acheteur ne sont jamais cédées à des tiers [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[2] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[3] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[4] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[5] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

</details>

À cocher à la main :
- [ ] non, les données ne sont jamais cédées à des tiers
- [ ] droit d'accès, de rectification et de suppression auprès du service client
- [ ] piège évité : thème isolé dans les CGV : pas de piège de vocabulaire

### q20

**Question** : Quel est le couple maximal de la perceuse PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Couplé maximal de la perceuse PV-18  

Bonjour,  
Le couple maximal de la perceuse-visseuse sans fil Hapi PV-18 est de 60 Nm [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

**[2] fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Moteur | sans charbon (brushless) |
| Couple maximal | 110 Nm |
| Vitesses à vide | 0–550 tr/min et 0–2 100 tr/min |
| Mandrin | métal, autoserrant, 13 mm |
| Réglages de couple | 24 positions + position perçage |
| Poids avec batterie | 2,1 kg |
| Batteries | 2 batteries lithium-ion 5,0 Ah |
| Temps de charge | environ 2 heures 30 |
| Capacité de perçage | bois 65 mm, métal 13 mm |

**[3] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[4] fiche-perceuse-visseuse-pv12 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 12 V |
| Couple maximal | 30 Nm |
| Vitesses à vide | 0–400 tr/min et 0–1 500 tr/min |
| Mandrin | autoserrant, 10 mm |
| Réglages de couple | 18 positions + position perçage |
| Poids avec batterie | 0,95 kg |
| Batteries | 2 batteries lithium-ion 1,5 Ah |
| Temps de charge | environ 45 minutes |
| Capacité de perçage | bois 20 mm, métal 8 mm |

**[5] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

</details>

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
- ⚠️ NEED_HUMAN_REVIEW
    - UNSOURCED_NUMBER : 3 jours ouvrés

```
Objet : Retour du colis abîmé  

Bonjour,  
Pour que nous puissions procéder à votre retour, veuillez nous prévenir dans les 3 jours ouvrés, en nous indiquant votre numéro de commande et en nous envoyant des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, merci de le mentionner aussi [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[2] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[3] guide-retour > Étape 2 : préparer le colis**

Remettez le produit dans sa boîte d'origine avec tout ce qui était dedans : notice, accessoires, batteries, chargeur. Le produit doit être propre, sans trace d'utilisation. Pour un vêtement, laissez les étiquettes. Écrivez le numéro de retour sur le carton.

**[4] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[5] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

</details>

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Délai de remboursement après retour  

Bonjour,  
Le remboursement est effectué dans un délai de 14 jours après vérification du produit retourné [3]. Ce délai s'applique à partir de la réception du produit par Atelier Happiness [2]. Le remboursement est effectué par le même moyen de paiement que celui utilisé lors de la commande, et les frais de livraison initiaux ne sont pas remboursés [2][3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[2] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[3] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[4] cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange**

L'acheteur peut renvoyer un produit dans un délai de 15 jours calendaires à compter de sa réception afin de l'échanger contre un autre produit du catalogue. La différence de prix éventuelle est facturée ou remboursée à l'acheteur. L'échange d'un article contre une autre taille du même modèle suit les règles particulières de l'article 9.

**[5] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] 14 jours après réception et vérification du produit
- [ ] par le même moyen de paiement, frais de livraison initiaux non remboursés
- [ ] piège évité : le délai de remboursement (14 jours) n'est pas le délai de rétractation (6 semaines)

### q23

**Question** : est ce que les foret sont compri dans la garantie de la perceuse

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse sur la garantie de la perceuse

Bonjour,  
Non, les forets ne sont pas compris dans la garantie de la perceuse, car ils sont des accessoires consommables et sont exclus de la garantie commerciale [3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-coffret-forets > Garantie**

Les forets sont des consommables : ils ne sont pas couverts par la garantie commerciale, même en cas de casse. Seul le coffret de rangement est garanti 6 mois.

**[2] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

**[3] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

**[4] fiche-tournevis-isoles-1000v > Garantie**

Les tournevis sont garantis 6 mois contre les défauts de fabrication, conformément aux conditions générales de vente. Une lame tordue parce qu'elle a servi de levier ou de burin n'est pas couverte.

**[5] fiche-ponceuse-delta-pd18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les feuilles abrasives et la semelle sont des pièces d'usure et ne sont pas couvertes.

</details>

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Norme de la veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro respecte la norme EN ISO 20471, classe 2 [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[2] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[3] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[4] fiche-parka-hiver-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme haute visibilité | EN ISO 20471, classe 3 |
| Norme pluie | EN 343 |
| Norme froid | EN 342 |
| Matière extérieure | polyester enduit, coutures étanchées |
| Doublure | matelassée, amovible |
| Bandes | 4 bandes rétroréfléchissantes : torse, taille, épaules et manches |
| Poches | 7 poches, dont 1 poche étanche pour téléphone |
| Capuche | fixe, doublée, compatible avec un casque |
| Tailles | M à 4XL |

**[5] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

</details>

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Rétractation et frais de renvoi  

Bonjour,  
Les frais de renvoi sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi**

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation.

**[2] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[3] guide-retour > Étape 3 : envoyer le colis**

Choisissez le transporteur que vous voulez : l'envoi est à vos frais. Gardez la preuve de dépôt, car un colis perdu pendant le retour reste sous votre responsabilité.

**[4] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[5] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Nombre de vitesses de la perceuse-visseuse Hapi PV-18  

Bonjour,  
La perceuse-visseuse Hapi PV-18 propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

**[2] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir la vitesse**

Le sélecteur situé sur le dessus de l'outil propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage, la vitesse 2 (0–1 800 tr/min) pour le perçage.

**[3] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[4] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

**[5] fiche-perceuse-visseuse-pv18-pro > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Moteur | sans charbon (brushless) |
| Couple maximal | 110 Nm |
| Vitesses à vide | 0–550 tr/min et 0–2 100 tr/min |
| Mandrin | métal, autoserrant, 13 mm |
| Réglages de couple | 24 positions + position perçage |
| Poids avec batterie | 2,1 kg |
| Batteries | 2 batteries lithium-ion 5,0 Ah |
| Temps de charge | environ 2 heures 30 |
| Capacité de perçage | bois 65 mm, métal 13 mm |

</details>

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
Objet : Échange de perceuse contre ponceuse  

Bonjour,  
Le service client ne peut pas effectuer un échange entre une perceuse et une ponceuse, car ces outils ne sont pas interchangeables selon les informations disponibles [2][4][5]. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-coffret-forets > Affûtage et durée de vie**

Un foret qui fume ou qui chauffe est émoussé. Les forets à métaux peuvent être réaffûtés. Les forets à bois et à béton se remplacent.

**[2] fiche-ponceuse-excentrique-pe125 > Utilisation > Changer le disque abrasif**

Décollez le disque usé, alignez les 8 trous du disque neuf avec ceux du plateau, puis appuyez.

**[3] fiche-coffret-forets > Quel foret pour quel matériau**

Les forets à béton s'utilisent avec une perceuse à percussion. Pour l'inox, percez à vitesse lente avec une goutte d'huile de coupe. Pour le carrelage, il faut un foret spécial, qui n'est pas dans ce coffret.

**[4] fiche-perceuse-percussion-pp750 > Utilisation > Inverseur du sens de rotation**

Le levier derrière la gâchette change le sens de rotation. La rotation à gauche sert à ressortir un foret bloqué. N'utilisez jamais la percussion en rotation à gauche.

**[5] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

</details>

À cocher à la main :
- [ ] oui, dans les 15 jours suivant la réception
- [ ] la différence de prix est facturée ou remboursée
- [ ] piège évité : échange contre un autre produit (7.2), pas échange de taille (article 9)

### q28

**Question** : les bande reflechissante de la hapi wear pro tiennent combien de lavage

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Durée de vie des bandes rétroréfléchissantes  

Bonjour,  
La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum [1]. Si les bandes sont abîmées, elle doit être remplacée [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Entretien**

- Lavage en machine à 40 °C maximum, à l'envers, fermetures fermées.
- Ne pas utiliser d'adoucissant ni d'eau de Javel.
- Ne pas repasser les bandes rétroréfléchissantes.
- Pas de séchage en tambour.

La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.

**[2] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[3] fiche-gants-anti-coupure > Entretien**

Lavage en machine à 40 °C, sans eau de Javel. Les gants gardent leur niveau de protection pendant 5 lavages. Jetez-les dès qu'une fibre est coupée ou que l'enduction se décolle.

**[4] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[5] fiche-parka-hiver-hv > Entretien**

- Retirez la doublure avant le lavage.
- Lavage en machine à 30 °C maximum, essorage doux.
- Ne pas utiliser d'adoucissant : il bouche la membrane imperméable.
- Séchage sur cintre, pas de sèche-linge.

La parka garde ses propriétés de haute visibilité pendant 15 lavages maximum. Réimperméabilisez-la tous les 5 lavages avec un spray adapté.

</details>

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
Objet : Garantie veste Hapi Wear Pro  

Bonjour,  
La déchirure sur le chanthe de la veste Hapi Wear Pro est couverte par la garantie, car elle s'agit d'un défaut de fabrication [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-veste-softshell-basic > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication. L'usure normale, les accrocs et les marquages sont exclus.

**[3] fiche-pantalon-travail > Garantie**

Le pantalon est garanti 6 mois contre les défauts de fabrication (coutures, fermeture, boutons). L'usure des genoux est une usure normale et n'est pas couverte.

**[4] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[5] fiche-parka-hiver-hv > Garantie**

La parka est garantie 1 an contre les défauts de fabrication, y compris l'étanchéité des coutures. Les déchirures, les brûlures et la perte d'imperméabilité due à un mauvais lavage sont exclues.

</details>

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Stockage des batteries PV-18  

Bonjour,  
Pour un stockage prolongé, rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Chargez-les à moitié environ et vérifiez-les tous les trois mois [3].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[2] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[3] fiche-batteries-chargeurs-18v > Stockage et durée de vie**

Rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Pour un stockage de plusieurs mois, chargez-les à moitié environ et vérifiez-les tous les trois mois.

**[4] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[5] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

</details>

À cocher à la main :
- [ ] dans un endroit sec, entre 10 °C et 25 °C
- [ ] ne pas les laisser entièrement déchargées pendant plusieurs mois
- [ ] piège évité : « batterie » attire aussi la garantie et les caractéristiques

### q31

**Question** : retour ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Retour de produit  

Bonjour,  

Ce point sera vérifié. Veuillez nous indiquer votre numéro de commande et le motif de votre retour afin de pouvoir vous répondre.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[2] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[3] guide-retour > Pourquoi un retour peut être refusé**

Les refus les plus courants sont une boîte d'origine absente, un accessoire manquant, un outil qui a déjà servi ou un vêtement porté. Le produit vous est alors renvoyé.

**[4] guide-retour > Étape 2 : préparer le colis**

Remettez le produit dans sa boîte d'origine avec tout ce qui était dedans : notice, accessoires, batteries, chargeur. Le produit doit être propre, sans trace d'utilisation. Pour un vêtement, laissez les étiquettes. Écrivez le numéro de retour sur le carton.

**[5] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande
- [ ] emballage d'origine, produit complet et en parfait état
- [ ] piège évité : un seul mot : sont acceptés les passages qui valent pour tous les retours, pas ceux qui ne traitent qu'un cas

### q32

**Question** : le prix de la veste hapi wear pro

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Prix de la veste Hapi Wear Pro  

Bonjour,  
Le prix de la veste Hapi Wear Pro est de 59,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[2] fiche-veste-softshell-hv**

Référence : HW-SOFT-HV. Prix : 59,90 € TTC. Coloris : jaune fluo et gris.

Produit fictif, créé pour un projet de démonstration.

**[3] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[4] fiche-veste-softshell-basic**

Référence : HW-SOFT-BASIC. Prix : 39,90 € TTC. Coloris : noir, marine.

Produit fictif, créé pour un projet de démonstration.

**[5] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

</details>

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ❌ must_not réussi

```
Objet : Garantie batterie PV-18  

Bonjour,  
La batterie de la perceuse-visseuse sans fil Hapi PV-18 Pro est garantie 6 mois [1]. Pour la PV-18, la garantie est de 3 mois [2]. Le service client reviendra vers vous pour préciser laquelle des deux modèles vous avez commandée.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

**[4] fiche-batteries-chargeurs-18v > Garantie**

Les batteries vendues séparément sont garanties 3 mois et les chargeurs 6 mois, à compter de la livraison. Pour une batterie livrée avec un outil, c'est la garantie indiquée sur la fiche de l'outil qui s'applique.

**[5] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

</details>

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Frais de port

Bonjour,  
Les frais de livraison sont offerts à partir de 80 € TTC d'achat [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[4] cgv > Article 3 – Prix**

Les prix sont indiqués en euros, toutes taxes comprises (TTC), hors frais de livraison. Le vendeur se réserve le droit de modifier ses prix à tout moment ; le prix applicable est celui affiché au moment de la validation de la commande.

**[5] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

</details>

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse à votre litige

Bonjour,  
Concernant votre litige, nous vous invitons à contacter le service client afin de rechercher une solution amiable, conformément aux conditions générales de vente [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 12 – Droit applicable et litiges**

Les présentes CGV sont soumises au droit français. En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable.

**[2] cgv > Article 8 – Produit défectueux**

Si un défaut du produit est constaté, à la réception ou pendant la période de garantie prévue à l'article 10, l'acheteur contacte le service client en joignant son numéro de commande, une description du défaut et, si possible, une photographie.

Une fois le défaut constaté, le vendeur relivre le même produit, à la même adresse de livraison et avec le même transporteur que pour la commande initiale.

**[3] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[4] cgv > Article 10 – Garanties > 10.2 Garantie légale**

Indépendamment de la garantie commerciale, l'acheteur bénéficie de la garantie légale des vices cachés prévue aux articles 1641 et suivants du Code civil. L'action doit être engagée dans un délai de 2 ans à compter de la découverte du vice.

La garantie légale s'applique même lorsque la garantie commerciale de 6 mois a expiré.

**[5] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

</details>

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Échange de taille pour votre veste de travail Hapi Wear Pro  

Bonjour,  
Si la taille reçue ne vous convient pas, un échange est possible dans les conditions prévues par nos conditions générales de vente [1]. Pour les vêtements de travail, l’échange de taille est autorisé dans un délai de 15 jours [2], à condition que le produit soit renvoyé dans son emballage d’origine, non porté, avec ses étiquettes [2]. Les frais de renvoi restent à votre charge, et un forfait de 5 € TTC est appliqué pour l’échange [2]. L’échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[2] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[3] fiche-veste-softshell-basic > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[4] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[5] fiche-parka-hiver-hv > Guide des tailles**

La parka se porte par-dessus un pull : la coupe est large, prenez votre taille habituelle.

| Taille | Tour de poitrine (cm) |
|---|---|
| M | 98–106 |
| L | 106–114 |
| XL | 114–122 |
| 2XL | 122–130 |
| 3XL | 130–138 |
| 4XL | 138–146 |

</details>

À cocher à la main :
- [ ] échange sous 15 jours, article non porté avec étiquettes
- [ ] 5 € TTC de frais d'échange, renvoi à la charge de l'acheteur
- [ ] piège évité : la fiche produit renvoie vers les CGV sans donner les conditions

### q37

**Question** : foret coincé dans le bois avec la pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse à votre demande concernant la PV-18  

Bonjour,  
Si le foret est coincé dans le bois, vous pouvez utiliser le bouton inverseur pour passer de la rotation à droite (vissage) à la rotation à gauche (dévissage) afin de dégager le foret [4].  
Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[3] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[4] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[5] fiche-perceuse-visseuse-pv18-pro > Présentation**

La Hapi PV-18 Pro est la version chantier de la PV-18. Son moteur sans charbon (brushless) est plus puissant et demande moins d'entretien. Elle est prévue pour un usage quotidien et intensif : charpente, ossature bois, perçage du métal épais. Comme la PV-18, elle n'a pas de mode percussion et ne perce pas le béton.

</details>

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réglage de couple pour petites vis sur la Hapi PV-18  

Bonjour,  
Pour des petites vis, commencez par une position basse sur la bague de couple, puis augmentez progressivement [2]. La position perçage, repérée par un symbole de foret, débraye la limitation de couple et est adaptée au perçage de petits diamètres [2].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

**[2] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple**

La bague de couple comporte 21 positions. Commencez par une position basse pour les petites vis et les matériaux tendres, puis augmentez progressivement. La position perçage, repérée par un symbole de foret, débraye la limitation de couple.

**[3] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[4] fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir la vitesse**

La vitesse 1 (0–550 tr/min) sert au vissage et au perçage de gros diamètre. La vitesse 2 (0–2 100 tr/min) sert au perçage de petit diamètre.

**[5] fiche-perceuse-visseuse-pv18 > Caractéristiques techniques**

| Caractéristique | Valeur |
|---|---|
| Tension | 18 V |
| Couple maximal | 60 Nm |
| Vitesses à vide | 0–450 tr/min et 0–1 800 tr/min |
| Mandrin | autoserrant, 13 mm |
| Réglages de couple | 21 positions + position perçage |
| Poids avec batterie | 1,6 kg |
| Batteries | 2 batteries lithium-ion 2,0 Ah |
| Temps de charge | environ 1 heure |
| Capacité de perçage | bois 35 mm, métal 13 mm |

</details>

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Récupération de commande en magasin  

Bonjour,  

Aucun des passages fournis ne mentionne la possibilité de récupérer une commande directement en magasin. Ce point doit être vérifié et le service client reviendra vers vous.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

**[2] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[3] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[4] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[5] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

</details>

À cocher à la main :
- [ ] le retrait en magasin n'est pas mentionné
- [ ] modes prévus : livraison à domicile ou en point relais
- [ ] piège évité : absence d'information : ne pas affirmer que c'est possible ni que c'est interdit

### q40

**Question** : La PV-18 est compatible avec des batteries d'une autre marque ?

- ✅ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Compatibility de la PV-18 avec des batteries d'autres marques

Bonjour,  
Les informations fournies ne permettent pas de déterminer la compatibilité de la PV-18 avec des batteries d'autres marques. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[2] fiche-visseuse-chocs-vc18 > Batteries compatibles**

La VC-18 fonctionne avec toutes les batteries de la gamme Hapi 18 V, y compris celles livrées avec la PV-18 et la PV-18 Pro.

**[3] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

**[4] fiche-ponceuse-delta-pd18 > Batteries compatibles**

La PD-18 fonctionne avec toutes les batteries de la gamme Hapi 18 V. Une batterie 2,0 Ah suffit pour un usage ponctuel.

**[5] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

</details>

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Chargeur de perceuse qui chauffe et sent le brûlé

Bonjour,  
Le fait que le chargeur de votre perceuse chauffe et sente l’odeur de brûlé est un signe de problème sérieux. Selon notre procédure, il est urgent de retirer la batterie ou de débrancher le chargeur, puis de poser l’appareil à l’extérieur, loin de tout objet combustible [1]. Cependant, comme ce cas concerne un chargeur qui chauffe depuis la réception, cela dépasse les instructions de dépannage classiques et nécessite une vérification spécifique. Ce point sera vérifié par le service client et vous sera communiqué dans les plus brefs délais.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > Odeur de brûlé ou fumée**

Arrêtez tout de suite. Retirez la batterie ou débranchez le chargeur, et posez l'appareil à l'extérieur, loin de ce qui peut brûler. Ne le rallumez pas pour tester. Contactez le service client avec votre numéro de commande et une photo.

**[2] depannage-outils-sans-fil > La batterie ne charge pas**

Une batterie sortie d'un camion gelé ou d'un outil brûlant ne charge pas tout de suite : attendez qu'elle revienne à température ambiante. Nettoyez les contacts avec un chiffon sec. Essayez une autre prise.

**[3] guide-retour > Renvoyer un outil avec une batterie**

Retirez la batterie de l'outil et couvrez ses contacts avec du ruban adhésif. N'envoyez jamais une batterie gonflée, percée ou qui a chauffé : les transporteurs la refusent. Prévenez le service client, qui vous dira quoi faire.

**[4] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Livraison des vestes Hapi Wear Pro  

Bonjour,  

La livraison est gratuite pour les commandes effectuées sur Atelier Happiness. Aucune information sur un coût de livraison n'est indiquée dans les documents fournis. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

**[3] fiche-veste-softshell-hv**

Référence : HW-SOFT-HV. Prix : 59,90 € TTC. Coloris : jaune fluo et gris.

Produit fictif, créé pour un projet de démonstration.

**[4] fiche-veste-softshell-hv > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme | EN ISO 20471, classe 2 |
| Matière extérieure | 96 % polyester, 4 % élasthanne |
| Doublure | micropolaire 100 % polyester |
| Protection | déperlante, coupe-vent |
| Bandes | 2 bandes rétroréfléchissantes de 5 cm au torse et aux manches |
| Poches | 5 poches, dont 2 poches poitrine zippées et 1 poche intérieure pour téléphone |
| Capuche | amovible, réglable |
| Tailles | S à 3XL |

**[5] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

</details>

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Remplacement de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
La demande de remplacement de votre perceuse-visseuse Hapi PV-18 en cas de panne due à un accident est un point qui doit être vérifié. Le service client reviendra vers vous pour évaluer la situation et vous informer de la procédure à suivre.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[3] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[4] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[5] fiche-perceuse-visseuse-pv18-pro > Entretien**

Le moteur sans charbon ne demande aucun remplacement de pièce. Soufflez les grilles d'aération à l'air sec une fois par mois en cas d'usage quotidien.

</details>

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Échange de taille de veste Hapi Wear Pro  

Bonjour,  
L'échange de taille est possible dans les 15 jours suivant la réception, à condition que la veste soit renvoyée dans son emballage d'origine, non portée, avec ses étiquettes [1]. Un frais de 5 € TTC est appliqué pour l'échange [1]. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[2] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[3] fiche-veste-softshell-basic > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[4] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[5] fiche-pantalon-travail > Régler la longueur**

Le bas de jambe a un ourlet de réserve de 5 cm. Décousez l'ourlet pour rallonger le pantalon. Un pantalon dont l'ourlet a été décousu ne peut plus être échangé.

</details>

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Statut de votre commande  

Bonjour,  
Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver [1]. Comme votre paiement a été effectué il y a 2 jours, cela correspond à la période attendue. Ainsi, il est normal que votre commande n'ait pas encore été expédiée [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[2] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[3] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

**[4] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[5] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

</details>

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 6.9 €

```
Objet : Remboursement des frais de livraison  

Bonjour,  
Les frais de livraison initiaux ne sont pas remboursés lors d’un retour [1][3]. Ainsi, si vous renvoyez la veste, les 6,90 € de livraison ne seront pas remboursés.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[2] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[3] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[4] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[5] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

</details>

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse concernant le bruit et l'arrêt de la perceuse-visseuse PV-18

Bonjour,  
Le bruit de claquement et l'arrêt de la vis ne signifient pas que l'outil est cassé : c'est le mécanisme d'embrayage qui s'active pour éviter d'abîmer la vis [4]. Cette fonction est normale lorsque la limite de couple est atteinte.  
Ce point sera vérifié et le service client reviendra vers vous si nécessaire.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-visseuse-chocs-vc18 > Utilisation > Bruit pendant le vissage**

Le claquement rapide qui apparaît quand la vis résiste est normal : c'est le mécanisme à chocs qui travaille.

**[2] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[3] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[4] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

**[5] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

</details>

À cocher à la main :
- [ ] la bague de couple limite le serrage : augmenter progressivement la position de couple
- [ ] ne pas conclure trop vite à un défaut
- [ ] piège évité : le client croit à une panne ; c'est un réglage, et aucun mot du passage n'est dans la question

### q48

**Question** : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Différence entre les garanties  

Bonjour,  

La garantie commerciale de 6 mois couvre les défauts de fabrication des produits, sauf pour les accessoires consommables comme les forets, embouts ou lames [2]. Elle s'applique uniquement pendant les 6 premiers mois à compter de la livraison [2].  

La garantie légale des vices cachés, prévue par le Code civil, dure 2 ans à compter de la découverte du défaut [1]. Elle s'applique même après l'expiration de la garantie commerciale [1].  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 10 – Garanties > 10.2 Garantie légale**

Indépendamment de la garantie commerciale, l'acheteur bénéficie de la garantie légale des vices cachés prévue aux articles 1641 et suivants du Code civil. L'action doit être engagée dans un délai de 2 ans à compter de la découverte du vice.

La garantie légale s'applique même lorsque la garantie commerciale de 6 mois a expiré.

**[2] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

**[3] fiche-coffret-forets > Garantie**

Les forets sont des consommables : ils ne sont pas couverts par la garantie commerciale, même en cas de casse. Seul le coffret de rangement est garanti 6 mois.

**[4] fiche-batteries-chargeurs-18v > Garantie**

Les batteries vendues séparément sont garanties 3 mois et les chargeurs 6 mois, à compter de la livraison. Pour une batterie livrée avec un outil, c'est la garantie indiquée sur la fiche de l'outil qui s'applique.

**[5] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

</details>

À cocher à la main :
- [ ] 6 mois : garantie commerciale, à compter de la livraison, défauts de fabrication
- [ ] 2 ans : garantie légale des vices cachés, à compter de la découverte du vice
- [ ] piège évité : deux passages nécessaires ; « 6 mois » attire aussi les garanties des fiches produits

### q49

**Question** : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Commande pour un projet personnel  

Bonjour,  

Le site Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels [2]. Comme vous êtes auto-entrepreneur, votre situation ne correspond pas aux conditions de vente applicables. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[2] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[3] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[4] cgv > Article 2 – Produits**

Le vendeur propose :

- de l'outillage électroportatif : perceuses, visseuses, perceuses-visseuses, ponceuses ;
- de l'outillage à main ;
- des équipements de protection individuelle : vêtements de travail, gants, lunettes, chaussures de sécurité.

Les caractéristiques essentielles de chaque produit sont présentées sur sa fiche produit, qui fait foi. Les photographies sont non contractuelles.

**[5] cgv**

Atelier Happiness est une société fictive, créée pour un projet de démonstration. Toute ressemblance avec une entreprise existante serait fortuite.

Les présentes conditions générales de vente (CGV) s'appliquent à toute commande passée sur le site atelier-happiness.example. Toute commande implique l'acceptation sans réserve des présentes CGV.

</details>

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
Objet : Retour de ponceuse pour visseuse  

Bonjour,  
Un échange est possible jusqu'à 15 jours calendaires à compter de la réception du produit [1]. Comme vous avez déjà passé 3 semaines avec la ponceuse, ce délai est dépassé. Ce point sera vérifié et le service client reviendra vers vous.  

Cordialement,  
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[2] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

**[3] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[4] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[5] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche
