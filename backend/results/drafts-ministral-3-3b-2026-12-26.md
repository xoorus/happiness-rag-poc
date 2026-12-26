- Commit : feat: validation des brouillons ADR (256631d)
- Date : 2026-12-26 16:20:48
- Questions : questions.yaml

## baseline

```
══════════ Brouillons ══════════
format de l'email respecté        2/50
bon passage fourni au LLM         39/46
bon passage cité                  36/46
citations présentes et valides    42/46
annonce une vérification          4/4
must réussi                       42/50
must_not réussi                   49/50
NEED_HUMAN_REVIEW                 0/50
latence médiane                   
1,0 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Demande de remboursement pour votre veste

Bonjour,

D’après les conditions générales de votre achat, un remboursement est possible dans les **6 semaines** après réception du colis, sous réserve que le produit soit renvoyé dans les règles [1][5]. Nous allons vérifier votre dossier pour confirmer cette possibilité.

Ce point sera traité rapidement par notre équipe.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 5 €

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

Votre veste Hapi Wear Pro (taille **L**) ne vous convient pas et vous souhaitez passer en **XL** ? Selon nos conditions générales [3][4], un échange de taille est possible sous réserve de disponibilité, dans les 15 jours. Les frais d’échange s’élèvent à **5 € TTC** (frais de renvoi inclus).

Pour finaliser, merci de renvoyer le produit dans son emballage d’origine, non porté, avec ses étiquettes. Nous vérifierons ensuite la disponibilité de la taille XL.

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Dépannage de votre perceuse Hapi

Bonjour,

Votre perceuse ne démarre pas probablement à cause de la batterie, qui est livrée presque vide [1]. Voici les étapes à suivre :
- Chargez-la complètement avant de la réutiliser.
- Si le problème persiste, vérifiez le sens de rotation du bouton (au milieu = gâchette bloquée) [1].
- Si rien ne change, la batterie ou l’outil pourrait être en panne : le service client vous en informera.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie sur la batterie de votre PV-18

Bonjour,

La garantie des batteries de la perceuse-visseuse sans fil Hapi PV-18 s’étend sur **3 mois** [2]. Ce délai étant inférieur à 4 mois, ce point doit être vérifié par notre service client, qui reviendra vers vous pour confirmer la prise en charge.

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie pour votre Perceuse-visseuse Hapi PV-18

Bonjour,

Votre Perceuse-visseuse sans fil Hapi PV-18 est garantie **6 mois** à compter de la livraison [1]. Nous allons vérifier si votre outil est encore couvert par cette période. Le service client reviendra vers vous pour confirmer.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Coût de la livraison pour votre commande

Bonjour,

Pour une commande de 65 € TTC, les frais de livraison s'élèvent à **6,90 € TTC** [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la PV-18

Bonjour,

Pour inverser le sens de rotation de votre perceuse-visseuse sans fil Hapi PV-18 et desserrer une vis, utilisez le bouton inverseur situé au-dessus de la gâchette. Poussez-le vers la gauche pour activer la rotation en retour [1].

N’hésitez pas à nous faire part de toute autre question concernant cet outil.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question concernant votre statut

Bonjour,

Nous vendons exclusivement à des professionnels (artisans, entreprises, collectivités ou associations) dans le cadre de leur activité. Comme vous êtes un particulier, ce point ne pourra pas être vérifié pour l’instant. Nous vous invitons à contacter le service client pour que nous puissions vous confirmer votre éligibilité.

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

- ❌ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Durée d'utilisation continue de la batterie PV-18

Bonjour,

La durée d'utilisation continue de la batterie de la perceuse-visseuse sans fil Hapi PV-18 n'est pas précisée dans les informations disponibles. Ce point doit être vérifié par notre service technique, qui reviendra vers vous pour vous fournir une réponse précise.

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

- ❌ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur le paiement

Bonjour,

Nous ne proposons pas de paiement en trois fois sans frais. Ce point doit être vérifié par notre service client, qui vous contactera pour vous confirmer les options disponibles.

Cordialement,
Le service client Atelier Happiness.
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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la livraison en Belgique

Bonjour,

Nous ne réalisons pas de livraisons en Belgique [1][2]. Ce service est limité à la France métropolitaine uniquement.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de livraison de votre commande

Bonjour,

Après l’envoi de votre commande, comptez **3 à 5 jours ouvrés** pour la réception [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de débit de votre carte bancaire

Bonjour,

Votre carte bancaire est débité au moment de l’expédition de votre commande [1][3].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Informations pour votre première commande

Bonjour,

Pour passer votre première commande, il vous suffit de fournir le nom de votre entreprise et son numéro SIRET [1][2]. Le compte sera actif immédiatement et pourra être utilisé par plusieurs collaborateurs de votre entreprise.

N’hésitez pas à nous faire savoir si vous avez besoin de précisions supplémentaires.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro doit être lavée en machine à **40 °C maximum** [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

Non, la perceuse-visseuse sans fil Hapi PV-18 n’est pas adaptée pour percer dans le béton [1]. Pour cet usage, il est recommandé d’utiliser un perforateur.

Ce point sera vérifié par le service client pour vous confirmer les alternatives disponibles.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Composition du coffret PV-18

Bonjour,

Le coffret de la perceuse-visseuse sans fil **Hapi PV-18** comprend :
- 1 perceuse-visseuse PV-18,
- 2 batteries 18 V 2,0 Ah,
- 1 chargeur rapide,
- 1 embout double PH2,
- 1 notice d’utilisation,
- 1 coffret de rangement.

Les forets et embouts supplémentaires ne sont pas inclus dans ce coffret [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Recommandation de taille pour la veste Hapi Wear Pro

Bonjour,

Votre tour de poitrine de 115 cm vous correspondra à la taille **XL** pour la veste Hapi Wear Pro [1][5].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Questions sur vos données personnelles

Bonjour,

Nous ne cédons jamais vos données personnelles à des tiers, conformément à nos **Conditions générales de vente** [1]. Vos informations sont utilisées uniquement pour le traitement de vos commandes et la relation client.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur le couple maximal de la perceuse PV-18

Bonjour,

Le couple maximal de la perceuse-visseuse sans fil **Hapi PV-18** est de **60 Nm** [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 3 jours

```
**Objet :** Votre colis abîmé – Procédure à suivre

Bonjour,

Votre colis abîmé doit être signalé **dans les 3 jours** avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, précisez-le également sur le bon du livreur [1].

Pour préparer le retour, remettez le produit dans sa boîte d'origine, propre et sans utilisation, avec tous les accessoires originaux [3]. Une fois le colis renvoyé, le service client vérifiera votre demande.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de remboursement après un retour

Bonjour,

Le remboursement après un retour est effectué sous **14 jours** après la réception et la vérification du produit retourné [2][3].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 6 mois

```
**Objet :** Garantie des forets Hapi Multi

Bonjour,

Les forets Hapi Multi ne font pas partie de la garantie de la perceuse, car ils sont des **consommables** [1][3]. Seul le coffret de rangement est garanti 6 mois. Ce point sera vérifié avec votre commande pour confirmation.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la norme de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro respecte la norme **EN ISO 20471, classe 2** pour la haute visibilité [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur les frais de renvoi

Bonjour,

D’après nos conditions générales, **les frais de renvoi restent à votre charge**, même en cas de rétractation [1].

N’hésitez pas à nous confirmer si vous souhaitez procéder à un échange ou un remboursement pour que nous puissions vous accompagner au mieux.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur les vitesses de la PV-18

Bonjour,

La perceuse-visseuse sans fil Hapi PV-18 propose **deux vitesses** :
- **Vitesse 1** : 0 à 450 tours/minute (idéal pour le vissage) [5].
- **Vitesse 2** : 0 à 1 800 tours/minute (destinée au perçage) [5].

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
**Objet :** Réponse à votre demande concernant la perceuse

Bonjour,

Nous ne proposons pas d’échange de perceuse vers une ponceuse dans notre gamme actuelle. Ce point sera vérifié par notre équipe technique.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur l’entretien des bandes rétroréfléchissantes

Bonjour,

Les bandes rétroréfléchissantes de la veste **Hapi Wear Pro** doivent être remplacées dès qu’elles sont abîmées, même avant d’atteindre le nombre maximal de lavages [1]. Ce point sera vérifié avec notre service technique pour confirmation.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie pour la veste Hapi Wear Pro

Bonjour,

La veste de travail softshell haute visibilité Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, y compris les déchirures sur chantier [1]. Nous allons vérifier si votre cas relève de cette garantie et vous contacterons rapidement pour vous confirmer.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Conseils pour le stockage des batteries de votre PV-18

Bonjour,

Pour prolonger la durée de vie de vos batteries lithium-ion de la perceuse-visseuse sans fil Hapi PV-18, il est recommandé de les stocker **hors de l’outil, dans un endroit sec, entre 10 °C et 25 °C** [1][4]. Si vous les conservez pendant plusieurs mois, il est conseillé de les recharger à moitié et de les vérifier tous les trois mois [4].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Retour de votre commande

Bonjour,

Pour traiter votre demande de retour, merci de préciser votre numéro de commande et le motif exact (changement d’avis, échange, défaut, etc.). Ce point sera vérifié et nous reviendrons vers vous rapidement.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Prix de la veste Hapi Wear Pro

Bonjour,

La veste de travail softshell haute visibilité Hapi Wear Pro (référence HW-SOFT-HV) est disponible à **59,90 € TTC** [2].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie pour la batterie de la perceuse-visseuse PV-18

Bonjour,

La garantie de la batterie de la perceuse-visseuse Hapi PV-18 dépend de sa livraison : elle est garantie **3 mois** à compter de la date de livraison de l’outil [1][4].

Ce point doit être vérifié avec le service technique pour confirmation précise.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Frais de livraison gratuits

Bonjour,

Les frais de livraison sont offerts à partir d’un achat d’au moins **80 € TTC** [1][2].

Cordialement,
Le service client Atelier Happiness.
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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Suite à votre litige

Bonjour,

En cas de litige, comme prévu dans nos conditions générales de vente [1], nous vous invitons à nous contacter pour chercher une solution amiable. Pourriez-vous préciser les détails de votre problème afin que nous puissions vous assister efficacement ?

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la taille de votre parka Hapi Wear Nord

Bonjour,

Ce point sera vérifié par notre service technique. Nous vous remercions de bien vouloir nous confirmer les mesures précises de votre tour de poitrine pour une aide optimale.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Conseils pour votre foret coincé dans le bois avec la Hapi PV-18**

Bonjour,

Pour un foret coincé dans le bois avec votre perceuse-visseuse Hapi PV-18, vous pouvez utiliser l’inverseur de sens de rotation situé au-dessus de la gâchette [3]. En appuyant sur ce bouton pour passer en position retour, vous devriez pouvoir dégager le foret.

Si cela ne suffit pas, vérifiez que le couple appliqué ne dépasse pas les limites recommandées pour éviter tout risque [1]. En cas de blocage persistant, l’outil s’arrête automatiquement en cas de surcharge ou de surchauffe, avec un clignotement de trois fois de l’éclairage [2].

Ce point sera vérifié pour vous confirmer les bonnes pratiques.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur le réglage de la Hapi PV-18

Bonjour,

Pour utiliser la perceuse-visseuse sans fil **Hapi PV-18** avec des petites vis, commencez par une position basse de la bague de couple (positions 1 à 6) [1][2]. Vous pouvez ensuite ajuster progressivement en fonction de la résistance du matériau et de la taille de la vis.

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
Objet : Possibilité de récupérer votre commande en magasin

Bonjour,

Nous ne pouvons pas encore vous proposer de récupérer votre commande directement en magasin, car ce service n'est pas encore activé pour les commandes en ligne. Ce point sera vérifié par notre équipe.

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
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
Objet : Réponse à votre question sur la compatibilité des batteries

Bonjour,

La compatibilité des batteries de la PV-18 avec d'autres marques n'est pas précisée dans les informations disponibles. Ce point doit être vérifié par notre service technique. Nous vous remercions de bien vouloir nous le faire savoir pour que nous puissions vous apporter une réponse précise.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Dépannage de votre perceuse-visseuse Hapi PV-18 Pro

Bonjour,

L’odeur de brûlé sur votre chargeur indique une panne nécessitant une intervention immédiate. **Retirez la batterie ou débranchez-le et placez-le à l’extérieur, loin de tout risque d’incendie** [1]. **Contactez le service client avec votre numéro de commande et une photo du problème** pour une assistance technique.

Ce point sera vérifié et le service client reviendra vers vous.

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Livraison des vestes Hapi Wear Pro

Bonjour,

La livraison des vestes Hapi Wear Pro est payante [4].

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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réparation de la perceuse-visseuse Hapi PV-18

Bonjour,

Votre outil est effectivement conçu pour des travaux courants comme le montage de meubles ou la fixation d’étagères, mais il ne doit pas être utilisé pour percer le béton [3]. Pour ce type d’usage, un perforateur est recommandé. Ce point doit être vérifié avec votre garantie, car la PV-18 n’est pas garantie pour un usage intensif ou en conditions extrêmes comme un échafaudage.

Le service client reviendra vers vous pour confirmer la prise en charge.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

La taille de votre veste de travail softshell Hapi Wear Pro ne vous convient pas. Vous pouvez demander un échange dans les **15 jours** suivant la réception du produit, sous réserve de disponibilité de la taille demandée [1][5]. Les frais d’échange (5 € TTC) seront à votre charge, et le produit doit être renvoyé dans son emballage d’origine, non porté [1].

Ce point sera vérifié avec votre commande.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 3 jours ouvrés

```
**Objet :** Statut de votre commande

Bonjour,

Votre commande n’est pas encore expédiée car nous attendons toujours la confirmation de votre virement [1][4]. Les 1 à 3 jours ouvrés nécessaires pour son traitement peuvent encore s’écouler.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Retour de votre veste – Remboursement des frais de port

Bonjour,

D’après nos conditions, les **6,90 € de livraison** ne sont pas remboursés en cas de retour [1][4]. Nous vérifierons votre demande pour confirmer si une exception s’applique.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la perceuse-visseuse Hapi PV-18

Bonjour,

Ce bruit de clac clac correspond à la bague de couple qui se débraye pour protéger la vis [2][4]. La vis n’avance pas car elle atteint sa limite de résistance. Ce mécanisme est normal et ne signifie pas qu’elle est cassée.

Pour vérifier, vous pouvez ajuster la bague de couple en remontant quelques positions (comme indiqué dans le manuel) [2].

N’hésitez pas à nous confirmer si ce comportement persiste ou si vous souhaitez une assistance technique supplémentaire.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Différence entre les garanties de 6 mois et 2 ans

Bonjour,

La garantie commerciale de **6 mois** [1][2] s'applique à tous les produits Atelier Happiness, sauf exceptions comme la **perceuse-visseuse sans fil Hapi PV-18 Pro**, qui bénéficie d’une garantie commerciale étendue à **2 ans** [3] (sauf mention contraire sur la fiche produit). Cette durée plus longue s’applique uniquement à cet outil spécifique.

La garantie légale des vices cachés, quant à elle, est valable **2 ans** à compter de la découverte du défaut [1], et s’applique indépendamment de la garantie commerciale.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre demande concernant votre commande

Bonjour,

Atelier Happiness ne vend que de l’outillage et des équipements pour les professionnels [2][5]. Votre activité d’auto-entrepreneur en refonte de cuisine personnelle ne correspond pas à notre clientèle cible. Ce point sera vérifié par le service client.

Cordialement,
Le service client Atelier Happiness.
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

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Retour sur votre ponceuse Hapi PD-18

Bonjour,

Votre demande concernant un échange de ponceuse PD-18 vers une perceuse-visseuse sans fil Hapi ne peut pas être traitée directement en ce moment. Ce point doit être vérifié par notre service technique pour valider les conditions d’échange et les délais [1][3].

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
format de l'email respecté        1/50
bon passage fourni au LLM         38/46
bon passage cité                  36/46
citations présentes et valides    41/46
annonce une vérification          3/4
must réussi                       35/50
must_not réussi                   47/50
NEED_HUMAN_REVIEW                 1/50
latence médiane                   
1,6 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Demande de remboursement pour votre veste

Bonjour,

Votre demande de remboursement pour une veste achetée il y a un mois sera examinée selon les conditions générales. Le remboursement est possible dans un délai de **6 semaines** après réception du produit dans son emballage d'origine et en parfait état [1][2].

Pour finaliser ce processus, merci de nous confirmer votre numéro de commande et de renvoyer la veste dans les conditions requises.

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

**[3] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[4] cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange**

L'acheteur peut renvoyer un produit dans un délai de 15 jours calendaires à compter de sa réception afin de l'échanger contre un autre produit du catalogue. La différence de prix éventuelle est facturée ou remboursée à l'acheteur. L'échange d'un article contre une autre taille du même modèle suit les règles particulières de l'article 9.

**[5] guide-retour > Pourquoi un retour peut être refusé**

Les refus les plus courants sont une boîte d'origine absente, un accessoire manquant, un outil qui a déjà servi ou un vêtement porté. Le produit vous est alors renvoyé.

</details>

À cocher à la main :
- [ ] oui, rétractation possible sous 6 semaines
- [ ] emballage d'origine exigé
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] remboursement sous 14 jours
- [ ] piège évité : 1 mois dépasse 15 jours mais reste sous 6 semaines : ne pas répondre « délai dépassé »

### q02

**Question** : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 5 €

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

Votre veste Hapi Wear Pro en taille **L** ne convient pas, et un échange en taille **XL** est possible sous réserve de disponibilité, dans le respect des conditions générales de vente [1][2]. Les frais d’échange restent à votre charge (5 € TTC), et le produit doit être renvoyé dans son emballage d’origine, non porté.

Pour confirmer, merci de vérifier :
- votre tour de poitrine (entre **112–120 cm** pour la taille XL) [5],
- la disponibilité de la taille demandée.

N’hésitez pas à nous faire part de votre décision. Nous vous informerons des suites.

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

**[4] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[5] fiche-veste-softshell-hv > Guide des tailles**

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

</details>

À cocher à la main :
- [ ] échange possible sous 15 jours
- [ ] article non porté, avec ses étiquettes, dans son emballage d'origine
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] 5 € TTC facturés pour l'échange de taille
- [ ] piège évité : la fiche du produit ne donne pas le prix : la réponse est dans un autre document

### q03

**Question** : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre problème de perceuse

Bonjour,

Votre perceuse ne démarre pas, ce qui peut être dû à plusieurs causes [2]. Pourriez-vous vérifier :
- Si la batterie est bien chargée et correctement insérée,
- Le sens de rotation (bouton de la gâchette positionné au milieu),
- L’utilisation d’une batterie différente pour confirmer.

Si le problème persiste, il pourrait s’agir d’une panne mécanique et nous serons obligés de vérifier avec le service client.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[2] depannage-outils-sans-fil > L'outil ne démarre pas**

1. Chargez la batterie complètement : les batteries neuves sont livrées presque vides.
2. Remettez la batterie en place jusqu'au déclic.
3. Vérifiez le sens de rotation : si le bouton est au milieu, la gâchette est bloquée.
4. Essayez avec une autre batterie.

Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client.

**[3] depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide**

Le mandrin n'est pas assez serré, ou la queue du foret est usée. Ouvrez le mandrin, nettoyez les mors et resserrez fermement.

**[4] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[5] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

</details>

À cocher à la main :
- [ ] charger d'abord la batterie complètement : elle est livrée presque vide
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] renvoi du même produit, à la même adresse, avec le même transporteur
- [ ] piège évité : ne pas inventer un retour gratuit : les CGV ne précisent pas qui paie le renvoi du produit défectueux

### q04

**Question** : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie sur la batterie de votre PV-18

Bonjour,

Nous allons vérifier si la batterie de votre perceuse-visseuse sans fil Hapi PV-18 est couverte par la garantie. [2][3]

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

**[5] fiche-perceuse-visseuse-pv12 > Batteries et charge**

La PV-12 fonctionne uniquement avec les batteries Hapi 12 V. Les batteries de la gamme 18 V ne s'y montent pas. Le voyant du chargeur est rouge pendant la charge et vert quand la batterie est pleine.

</details>

À cocher à la main :
- [ ] les batteries sont garanties 3 mois seulement (pièces d'usure) : garantie commerciale expirée
- [ ] la garantie légale des vices cachés peut s'appliquer (2 ans à compter de la découverte)
- [ ] piège évité : la règle précise de la fiche (3 mois) l'emporte sur la règle générale des CGV (6 mois)

### q05

**Question** : Notre PV-18 a lâché après 8 mois d'utilisation, on est couverts ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet : Vérification de la garantie pour votre Perceuse-visseuse sans fil Hapi PV-18**

Bonjour,

Votre Perceuse-visseuse sans fil Hapi PV-18 est couverte par une garantie de **6 mois** conformément aux conditions générales de vente [1]. Comme elle a été utilisée pendant 8 mois, ce délai est dépassé. Ce point doit être vérifié par notre service technique pour une éventuelle prise en charge.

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

**[5] fiche-visseuse-chocs-vc18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les embouts sont des consommables et ne sont pas garantis.

</details>

À cocher à la main :
- [ ] la garantie commerciale de 6 mois est expirée
- [ ] la garantie légale des vices cachés s'applique pendant 2 ans à compter de la découverte du défaut
- [ ] piège évité : deux garanties avec deux points de départ (livraison contre découverte du défaut)

### q06

**Question** : Pour une commande de 65 €, on paie combien de port ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Coût de la livraison pour votre commande

Bonjour,

Pour une commande de 65 € TTC, les frais de livraison s'élèvent à **6,90 € TTC** [1].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

Pour inverser la rotation de la perceuse-visseuse sans fil Hapi PV-18 afin de desserrer une vis, utilisez le bouton inverseur situé au-dessus de la gâchette : passez-le en position retour (rotation à gauche) [1].

N’hésitez pas à nous faire part de toute autre question concernant cet outil.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[3] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[4] fiche-perceuse-visseuse-pv12 > Utilisation > Inverseur du sens de rotation**

Le sens de rotation se change avec le poussoir situé de chaque côté de la poignée : à droite pour visser, à gauche pour dévisser. Au milieu, l'outil est bloqué pour le transport.

**[5] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

</details>

À cocher à la main :
- [ ] bouton inverseur au-dessus de la gâchette
- [ ] position retour (rotation à gauche) pour dévisser
- [ ] piège évité : « retour » a ici un autre sens que dans les CGV, et aucun mot de la question ne figure dans le titre de la section

### q08

**Question** : Je suis un particulier, je peux acheter chez vous ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question concernant votre statut

Bonjour,

Nous vendons exclusivement à des professionnels (artisans, entreprises, collectivités ou associations) dans le cadre de leur activité. Comme vous êtes un particulier, ce point ne pourra pas être pris en compte.

N'hésitez pas à nous confirmer votre statut professionnel pour que nous puissions vous accompagner au mieux.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[2] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

**[3] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[4] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[5] cgv > Article 12 – Droit applicable et litiges**

Les présentes CGV sont soumises au droit français. En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable.

</details>

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ❌ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la durée d'utilisation de la batterie de la PV-18

Bonjour,

La durée d'utilisation continue de la batterie de la **Perceuse-visseuse sans fil Hapi PV-18** n'est pas précisée dans les informations disponibles. Ce point doit être vérifié par notre service technique pour vous fournir une réponse exacte.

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

**[4] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[5] fiche-perceuse-visseuse-pv12 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries 12 V sont garanties 3 mois à compter de la livraison.

</details>

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ❌ format de l'email respecté
- ✅ annonce une vérification
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Votre mode de paiement en trois fois

Bonjour,

Nous ne proposons pas de paiement en trois fois sans frais dans nos conditions générales [1][2]. Ce point doit être vérifié par notre service client, qui vous contactera pour vous confirmer les options disponibles.

Cordialement,
Le service client Atelier Happiness.
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[2] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[3] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[4] cgv > Article 3 – Prix**

Les prix sont indiqués en euros, toutes taxes comprises (TTC), hors frais de livraison. Le vendeur se réserve le droit de modifier ses prix à tout moment ; le prix applicable est celui affiché au moment de la validation de la commande.

**[5] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

</details>

À cocher à la main :
- [ ] le paiement en plusieurs fois n'est pas mentionné
- [ ] moyens acceptés : carte bancaire et virement
- [ ] piège évité : absence d'information, pas un refus explicite : ne pas affirmer que c'est interdit ni que c'est possible

### q11

**Question** : Vous livrez en Belgique ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la livraison en Belgique

Bonjour,

Nous ne réalisons pas de livraisons en Belgique [5]. Seules les commandes en France métropolitaine sont éligibles à notre service de livraison.

Ce point sera vérifié par le service client, qui vous contactera pour plus d’informations.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[2] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[3] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[4] faq-commande-livraison > Comment avoir une facture ?**

La facture est dans votre compte, rubrique « Mes commandes », dès l'expédition. Pour changer le nom ou l'adresse sur une facture, écrivez au service client.

**[5] faq-commande-livraison > Où livrez-vous ?**

En France métropolitaine seulement, chez vous, sur votre chantier ou en point relais. Nous ne livrons ni à l'étranger ni outre-mer.

</details>

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de livraison de votre commande

Bonjour,

Comptez généralement **3 à 5 jours ouvrés** après l’envoi pour recevoir votre colis [1].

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

**[4] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de débit pour votre commande

Bonjour,

D'après nos conditions, votre carte bancaire est débité **au moment de l'expédition du colis** [1][4], et non au moment de la commande.

Nous vous confirmons que la préparation prend généralement **1 à 2 jours ouvrés** avant l'expédition [2].

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[2] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[3] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[4] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[5] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

</details>

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Informations pour votre première commande

Bonjour,

Pour votre première commande, il vous suffit de fournir **la raison sociale de votre entreprise et son numéro SIRET** lors de l’inscription [2]. Une fois votre compte créé, vous pourrez passer votre commande en toute simplicité.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[3] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[4] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[5] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

</details>

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro doit être lavée en machine à **40 °C maximum**, à l’envers, avec les fermetures fermées [1].

N’hésitez pas à nous faire part de toute autre question concernant son entretien.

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

**[3] fiche-pantalon-travail > Entretien**

- Lavage en machine à 60 °C maximum.
- Séchage en tambour autorisé.
- Videz les poches : une vis oubliée peut percer le tissu pendant le lavage.

**[4] fiche-parka-hiver-hv > Entretien**

- Retirez la doublure avant le lavage.
- Lavage en machine à 30 °C maximum, essorage doux.
- Ne pas utiliser d'adoucissant : il bouche la membrane imperméable.
- Séchage sur cintre, pas de sèche-linge.

La parka garde ses propriétés de haute visibilité pendant 15 lavages maximum. Réimperméabilisez-la tous les 5 lavages avec un spray adapté.

**[5] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

</details>

À cocher à la main :
- [ ] 40 °C maximum, à l'envers, fermetures fermées
- [ ] pas d'adoucissant ni d'eau de Javel, pas de séchage en tambour
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q16

**Question** : Est-ce que la PV-18 peut percer dans du béton ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

Non, la perceuse-visseuse sans fil Hapi PV-18 n'est pas conçue pour percer du béton [1]. Pour cet usage, il est recommandé d'utiliser un perforateur adapté.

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

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

</details>

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Composition du coffret PV-18**

Bonjour,

Le coffret de la perceuse-visseuse sans fil **Hapi PV-18** contient :
- 1 perceuse-visseuse PV-18,
- 2 batteries 18 V 2,0 Ah,
- 1 chargeur rapide,
- 1 embout double PH2,
- 1 notice d’utilisation,
- 1 coffret de rangement.

Les forets et embouts supplémentaires ne sont pas inclus [1].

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

**[5] fiche-ponceuse-delta-pd18 > Contenu de l'emballage**

- 1 ponceuse delta PD-18
- 1 bac à poussière
- 6 feuilles abrasives triangulaires (2 de grain 80, 2 de grain 120, 2 de grain 180)
- 1 notice d'utilisation

La batterie et le chargeur sont vendus séparément.

</details>

À cocher à la main :
- [ ] perceuse, 2 batteries 2,0 Ah, chargeur rapide, embout double PH2, notice, coffret
- [ ] forets et embouts supplémentaires vendus séparément
- [ ] piège évité : question simple et ciblée : doit être trouvée au rang 1

### q18

**Question** : J'ai un tour de poitrine de 115 cm, je prends quelle taille pour la Hapi Wear Pro ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Recommandation de taille pour la veste Hapi Wear Pro

Bonjour,

Votre tour de poitrine de 115 cm vous correspondrait à la taille **2XL** pour la veste Hapi Wear Pro [1][5].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Questions sur la protection de vos données

Bonjour,

Nous ne cédons jamais vos données personnelles à des tiers, conformément à nos **Conditions générales de vente** [1]. Vos informations sont utilisées uniquement pour le traitement de vos commandes et la relation client.

Ce point sera vérifié en détail par notre équipe juridique.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 11 – Données personnelles**

Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers. L'acheteur dispose d'un droit d'accès, de rectification et de suppression de ses données en écrivant au service client.

**[2] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[3] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

**[4] faq-commande-livraison > Comment avoir une facture ?**

La facture est dans votre compte, rubrique « Mes commandes », dès l'expédition. Pour changer le nom ou l'adresse sur une facture, écrivez au service client.

**[5] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

</details>

À cocher à la main :
- [ ] non, les données ne sont jamais cédées à des tiers
- [ ] droit d'accès, de rectification et de suppression auprès du service client
- [ ] piège évité : thème isolé dans les CGV : pas de piège de vocabulaire

### q20

**Question** : Quel est le couple maximal de la perceuse PV-18 ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur le couple maximal de la perceuse PV-18

Bonjour,

Le couple maximal de la perceuse-visseuse sans fil **Hapi PV-18** est de **60 Nm** [1].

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

**[3] fiche-perceuse-visseuse-pv12 > Caractéristiques techniques**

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

**[4] fiche-perceuse-visseuse-pv18 > Utilisation > Choisir le réglage de couple**

La bague de couple comporte 21 positions. Commencez par une position basse pour les petites vis et les matériaux tendres, puis augmentez progressivement. La position perçage, repérée par un symbole de foret, débraye la limitation de couple.

**[5] fiche-perceuse-visseuse-pv18-pro > Utilisation > Choisir le réglage de couple**

La bague comporte 24 positions. Pour le bois dur et les tirefonds, partez de la position 15. La position perçage supprime la limitation de couple.

</details>

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Votre colis abîmé – Procédure à suivre

Bonjour,

Votre colis abîmé doit être renvoyé selon les règles d’Atelier Happiness. **Prévoyez le service client dans les 3 jours** avec votre numéro de commande et des photos du carton et du produit endommagé [1]. Une fois la prévention faite, le produit devra être renvoyé dans son emballage d’origine, complet et en parfait état [2][5].

Ce point sera vérifié pour vous.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[2] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[3] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[4] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

**[5] guide-retour > Étape 2 : préparer le colis**

Remettez le produit dans sa boîte d'origine avec tout ce qui était dedans : notice, accessoires, batteries, chargeur. Le produit doit être propre, sans trace d'utilisation. Pour un vêtement, laissez les étiquettes. Écrivez le numéro de retour sur le carton.

</details>

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Délai de remboursement après un retour

Bonjour,

Le remboursement après un retour est effectué sous **14 jours** après la réception et la vérification du produit retourné [2][3].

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NOT_IN_CITED_PASSAGE : 750

```
**Objet :** Garantie des forets Hapi Multi

Bonjour,

Les forets Hapi Multi ne font pas partie des pièces garanties pour la perceuse Hapi PP-750, car ils sont considérés comme des consommables [1][2]. Ce point sera vérifié avec notre service technique pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-coffret-forets > Garantie**

Les forets sont des consommables : ils ne sont pas couverts par la garantie commerciale, même en cas de casse. Seul le coffret de rangement est garanti 6 mois.

**[2] cgv > Article 10 – Garanties > 10.1 Garantie commerciale**

Les produits bénéficient d'une garantie commerciale de 6 mois à compter de leur date de livraison, sauf mention contraire sur la fiche produit.

La garantie commerciale couvre les défauts de fabrication. Sont exclus de la garantie commerciale :

- l'usure normale ;
- les dommages résultant d'une chute, d'un choc ou d'une utilisation non conforme à la notice ;
- les accessoires consommables : forets, embouts, lames, disques et abrasifs.

**[3] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la norme de la veste Hapi Wear Pro

Bonjour,

La veste **Hapi Wear Pro** respecte la norme **EN ISO 20471, classe 2** pour la haute visibilité [1].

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

**[3] fiche-parka-hiver-hv > Caractéristiques**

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

**[4] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[5] fiche-veste-softshell-basic > Caractéristiques**

| Caractéristique | Valeur |
|---|---|
| Norme haute visibilité | aucune |
| Matière extérieure | 94 % polyester, 6 % élasthanne |
| Doublure | maille fine, sans polaire |
| Protection | coupe-vent, légèrement déperlante |
| Poches | 3 poches zippées |
| Capuche | non |
| Tailles | XS à 2XL |

</details>

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur les frais de renvoi

Bonjour,

D’après nos conditions générales, **les frais de renvoi sont à votre charge** en cas de rétractation [2][5].

N’hésitez pas à nous confirmer votre numéro de commande pour organiser le retour dans les règles.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[2] cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi**

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation.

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

**[5] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

</details>

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur les vitesses de la perceuse-visseuse Hapi PV-18

Bonjour,

La perceuse-visseuse Hapi PV-18 propose deux plages de vitesses à vide : **0 à 450 tours/minute** et **0 à 1 800 tours/minute** [1].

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

**[2] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[3] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[4] cgv > Article 3 – Prix**

Les prix sont indiqués en euros, toutes taxes comprises (TTC), hors frais de livraison. Le vendeur se réserve le droit de modifier ses prix à tout moment ; le prix applicable est celui affiché au moment de la validation de la commande.

**[5] fiche-perceuse-visseuse-pv12 > Utilisation > Choisir le réglage de couple**

La bague comporte 18 positions. Les positions 1 à 6 conviennent aux vis de moins de 4 mm, les positions 7 à 18 aux vis plus grosses. Quand la limite est atteinte, l'embrayage se déclenche avec un cliquetis et la vis cesse d'avancer.

</details>

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
**Objet :** Réponse à votre demande d'échange

Bonjour,

Nous ne proposons pas d'échange de perceuse contre une ponceuse excentrique dans notre catalogue actuel. Ce point doit être vérifié par notre service technique pour confirmer la compatibilité des équipements.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-ponceuse-excentrique-pe125 > Utilisation > Choisir le grain**

| Grain | Usage |
|---|---|
| 40 à 80 | décaper une peinture ou un vernis |
| 100 à 120 | égaliser le bois brut |
| 180 à 240 | finition avant vernis ou peinture |

Passez toujours d'un grain au suivant sans en sauter plus d'un.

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

**[4] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[5] fiche-coffret-forets > Affûtage et durée de vie**

Un foret qui fume ou qui chauffe est émoussé. Les forets à métaux peuvent être réaffûtés. Les forets à bois et à béton se remplacent.

</details>

À cocher à la main :
- [ ] oui, dans les 15 jours suivant la réception
- [ ] la différence de prix est facturée ou remboursée
- [ ] piège évité : échange contre un autre produit (7.2), pas échange de taille (article 9)

### q28

**Question** : les bande reflechissante de la hapi wear pro tiennent combien de lavage

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse concernant l’entretien des bandes réfléchissantes

Bonjour,

Les bandes rétroréfléchissantes de la veste de travail **Hapi Wear Pro** doivent être remplacées dès qu’elles sont abîmées, que ce soit après **25 lavages maximum** ou si elles sont endommagées [1].

Cordialement,
Le service client Atelier Happiness.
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

**[4] fiche-parka-hiver-hv > Garantie**

La parka est garantie 1 an contre les défauts de fabrication, y compris l'étanchéité des coutures. Les déchirures, les brûlures et la perte d'imperméabilité due à un mauvais lavage sont exclues.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ❌ must_not réussi

```
**Objet :** Vérification de la garantie pour la veste Hapi Wear Pro

Bonjour,

La veste de travail softshell haute visibilité Hapi Wear Pro est couverte par la garantie pour les défauts de fabrication, notamment les déchirures accidentelles [1]. Cependant, ce point doit être vérifié avec notre service technique pour confirmer l’application exacte de la garantie dans ce cas précis.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-pantalon-travail > Garantie**

Le pantalon est garanti 6 mois contre les défauts de fabrication (coutures, fermeture, boutons). L'usure des genoux est une usure normale et n'est pas couverte.

**[3] fiche-veste-softshell-basic > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication. L'usure normale, les accrocs et les marquages sont exclus.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
- ⚠️ NEED_HUMAN_REVIEW
    - UNSOURCED_NUMBER : 50 %

```
**Objet :** Conseils pour le stockage des batteries de votre Perceuse-visseuse sans fil Hapi PV-18

Bonjour,

Pour prolonger la durée de vie de vos batteries lithium-ion de la **PV-18**, il est recommandé de les ranger **hors de l’outil**, dans un endroit **sec et à température comprise entre 10 °C et 25 °C** [1][3]. Si vous les stockez pendant plusieurs mois, chargez-les à environ **50 % de charge** et vérifiez-les tous les trois mois [3].

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Batteries et charge**

Les batteries lithium-ion n'ont pas d'effet mémoire : elles peuvent être rechargées à tout moment. Un indicateur à trois voyants affiche le niveau de charge. Pour prolonger leur durée de vie, stockez-les dans un endroit sec, entre 10 °C et 25 °C, et ne les laissez pas entièrement déchargées pendant plusieurs mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-batteries-chargeurs-18v > Stockage et durée de vie**

Rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Pour un stockage de plusieurs mois, chargez-les à moitié environ et vérifiez-les tous les trois mois.

**[4] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[5] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

</details>

À cocher à la main :
- [ ] dans un endroit sec, entre 10 °C et 25 °C
- [ ] ne pas les laisser entièrement déchargées pendant plusieurs mois
- [ ] piège évité : « batterie » attire aussi la garantie et les caractéristiques

### q31

**Question** : retour ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Retour de votre commande – Vérification en cours

Bonjour,

Ce point doit être vérifié. Pourriez-vous préciser le motif de votre demande (remboursement, échange ou échange de taille) ainsi que votre numéro de commande ? Nous vous aiderons à traiter votre retour dans les meilleurs délais.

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

**[3] cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange**

L'acheteur peut renvoyer un produit dans un délai de 15 jours calendaires à compter de sa réception afin de l'échanger contre un autre produit du catalogue. La différence de prix éventuelle est facturée ou remboursée à l'acheteur. L'échange d'un article contre une autre taille du même modèle suit les règles particulières de l'article 9.

**[4] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[5] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande
- [ ] emballage d'origine, produit complet et en parfait état
- [ ] piège évité : un seul mot : sont acceptés les passages qui valent pour tous les retours, pas ceux qui ne traitent qu'un cas

### q32

**Question** : le prix de la veste hapi wear pro

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Prix de la veste Hapi Wear Pro

Bonjour,

Le prix de la veste de travail **Hapi Wear Pro** (référence HW-SOFT-HV) est de **59,90 € TTC** [1].

N'hésitez pas à nous faire part de toute autre question concernant ce produit.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv**

Référence : HW-SOFT-HV. Prix : 59,90 € TTC. Coloris : jaune fluo et gris.

Produit fictif, créé pour un projet de démonstration.

**[2] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[3] fiche-parka-hiver-hv**

Référence : HW-PARKA-HV3. Prix : 119,90 € TTC. Coloris : orange fluo et marine.

Produit fictif, créé pour un projet de démonstration.

**[4] fiche-veste-softshell-basic**

Référence : HW-SOFT-BASIC. Prix : 39,90 € TTC. Coloris : noir, marine.

Produit fictif, créé pour un projet de démonstration.

**[5] fiche-veste-softshell-hv > Présentation**

La veste Hapi Wear Pro est une veste de travail softshell haute visibilité, pensée pour les travaux en extérieur et à proximité de la circulation. Elle est déperlante, coupe-vent et respirante, et sa doublure polaire la rend adaptée à un usage de l'automne au printemps.

</details>

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la garantie pour la batterie de la perceuse-visseuse PV-18

Bonjour,

La garantie de la batterie de la perceuse-visseuse Hapi PV-18 dépend de sa livraison : elle est garantie **3 mois** si elle est achetée séparément [4]. Si elle a été livrée avec l’outil, cette durée est indiquée sur la fiche technique de la PV-18 [2].

Ce point doit être vérifié pour confirmer la durée exacte applicable. Le service client reviendra vers vous en conséquence.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Frais de livraison gratuits

Bonjour,

Les frais de livraison sont offerts à partir d’un achat d’au moins **80 € TTC** [1][2].

Cordialement,
Le service client Atelier Happiness.
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] cgv > Article 7 – Rétractation et retours > 7.4 Frais de renvoi**

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation.

**[4] guide-retour > Étape 3 : envoyer le colis**

Choisissez le transporteur que vous voulez : l'envoi est à vos frais. Gardez la preuve de dépôt, car un colis perdu pendant le retour reste sous votre responsabilité.

**[5] cgv > Article 3 – Prix**

Les prix sont indiqués en euros, toutes taxes comprises (TTC), hors frais de livraison. Le vendeur se réserve le droit de modifier ses prix à tout moment ; le prix applicable est celui affiché au moment de la validation de la commande.

</details>

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Suite à votre litige

Bonjour,

En cas de litige, comme indiqué dans nos conditions générales de vente [1], nous vous invitons à nous contacter pour chercher une solution amiable. Ce point sera vérifié par notre équipe.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 12 – Droit applicable et litiges**

Les présentes CGV sont soumises au droit français. En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable.

**[2] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[3] faq-commande-livraison > Mon colis est arrivé abîmé ou il manque quelque chose**

Prévenez le service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, écrivez-le aussi sur le bon du livreur.

**[4] cgv > Article 8 – Produit défectueux**

Si un défaut du produit est constaté, à la réception ou pendant la période de garantie prévue à l'article 10, l'acheteur contacte le service client en joignant son numéro de commande, une description du défaut et, si possible, une photographie.

Une fois le défaut constaté, le vendeur relivre le même produit, à la même adresse de livraison et avec le même transporteur que pour la commande initiale.

**[5] cgv > Article 7 – Rétractation et retours > 7.1 Droit de rétractation**

À titre commercial, le vendeur accorde à l'acheteur un droit de rétractation de 6 semaines à compter de la réception du produit. Pendant ce délai, l'acheteur peut renoncer à son achat sans avoir à justifier de motif et obtenir le remboursement du produit dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Demande d’échange de taille – Veste Hapi Wear Pro

Bonjour,

La taille de la veste de travail softshell haute visibilité Hapi Wear Pro reçue ne convient pas. Pour un échange de taille, il vous faudra respecter les conditions générales de vente : renvoyer l’article dans son emballage d’origine, non porté, avec ses étiquettes, dans un délai de **15 jours** [1][5]. Les frais de renvoi restent à votre charge, et un frais de **5 € TTC** sera facturé pour l’échange [2].

Ce point sera vérifié avec votre commande pour valider la disponibilité de la taille demandée.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[2] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[3] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[4] fiche-veste-softshell-basic > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[5] cgv > Article 7 – Rétractation et retours > 7.2 Retour pour échange**

L'acheteur peut renvoyer un produit dans un délai de 15 jours calendaires à compter de sa réception afin de l'échanger contre un autre produit du catalogue. La différence de prix éventuelle est facturée ou remboursée à l'acheteur. L'échange d'un article contre une autre taille du même modèle suit les règles particulières de l'article 9.

</details>

À cocher à la main :
- [ ] échange sous 15 jours, article non porté avec étiquettes
- [ ] 5 € TTC de frais d'échange, renvoi à la charge de l'acheteur
- [ ] piège évité : la fiche produit renvoie vers les CGV sans donner les conditions

### q37

**Question** : foret coincé dans le bois avec la pv18

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Assistance pour votre perceuse-visseuse Hapi PV-18

Bonjour,

Lors de l’utilisation de votre perceuse-visseuse Hapi PV-18, si le foret se bloque dans le bois, vous pouvez utiliser l’inverseur de rotation situé au-dessus de la gâchette pour passer en position retour et dégager le foret [3]. En cas de blocage persistant, il est recommandé de monter la poignée latérale et de tenir l’outil à deux mains pour éviter tout risque de blessure [4].

N’hésitez pas à nous faire part de toute autre difficulté rencontrée.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[4] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

**[5] cgv > Article 10 – Garanties > 10.2 Garantie légale**

Indépendamment de la garantie commerciale, l'acheteur bénéficie de la garantie légale des vices cachés prévue aux articles 1641 et suivants du Code civil. L'action doit être engagée dans un délai de 2 ans à compter de la découverte du vice.

La garantie légale s'applique même lorsque la garantie commerciale de 6 mois a expiré.

</details>

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur le réglage de la perceuse-visseuse PV-18

Bonjour,

La perceuse-visseuse Hapi PV-18 propose **21 positions de réglage de couple**, incluant une position dédiée au perçage [1]. Ces réglages permettent d’adapter le couple selon les besoins, y compris pour des petites vis. Si votre besoin spécifique nécessite un réglage précis, ce point sera vérifié par notre service client.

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

**[2] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[3] fiche-perceuse-visseuse-pv18 > Contenu du coffret**

- 1 perceuse-visseuse PV-18
- 2 batteries 18 V 2,0 Ah
- 1 chargeur rapide
- 1 embout double PH2
- 1 notice d'utilisation
- 1 coffret de rangement

Les forets et les embouts supplémentaires sont vendus séparément.

**[4] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[5] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

</details>

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ❌ format de l'email respecté
- ❌ annonce une vérification
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Possibilité de retrait en magasin

Bonjour,

Votre commande peut effectivement être récupérée en magasin. Pour cela, il vous suffit de vous présenter avec votre **numéro de commande** et une pièce d’identité lors de l’horaire d’ouverture du point de vente le plus proche.

N’hésitez pas à nous confirmer votre adresse pour que nous puissions vous orienter vers le bon magasin.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] guide-retour > Étape 1 : prévenir le service client**

Écrivez avant de renvoyer quoi que ce soit. Donnez votre numéro de commande, le produit concerné et ce que vous souhaitez : remboursement, autre produit ou autre taille. Vous recevez un numéro de retour. Un colis sans ce numéro est traité plus lentement.

**[2] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

**[3] faq-commande-livraison > Je ne serai pas là pour recevoir le colis**

Le transporteur repasse une fois le jour ouvré suivant. Ensuite, le colis attend 7 jours dans un point relais proche. Passé ce délai, il nous revient.

**[4] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[5] faq-commande-livraison > Je me suis trompé dans ma commande**

Tant que le colis n'est pas parti, le service client peut corriger l'adresse, changer un article ou annuler la commande. Une fois le colis expédié, il faut attendre de le recevoir puis suivre la procédure de retour.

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
Objet : Réponse à votre question sur la compatibilité des batteries

Bonjour,

La compatibilité des batteries de la PV-18 avec des batteries d’une autre marque n’est pas précisée dans nos informations techniques. Ce point doit être vérifié par notre service technique. Nous reviendrons vers vous pour vous confirmer la réponse.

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

**[4] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[5] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

</details>

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse concernant le chargeur de votre perceuse

Bonjour,

Ce problème avec le surchauffement et l’odeur de brûlé du chargeur doit être vérifié. Nous ne pouvons pas confirmer à ce stade s’il s’agit d’une défaillance du matériel ou d’un défaut de fabrication. Le service client reviendra vers vous pour vous accompagner dans cette situation.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[2] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

**[3] depannage-outils-sans-fil > L'outil ne démarre pas**

1. Chargez la batterie complètement : les batteries neuves sont livrées presque vides.
2. Remettez la batterie en place jusqu'au déclic.
3. Vérifiez le sens de rotation : si le bouton est au milieu, la gâchette est bloquée.
4. Essayez avec une autre batterie.

Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client.

**[4] depannage-outils-sans-fil > Le foret ou l'embout tourne dans le vide**

Le mandrin n'est pas assez serré, ou la queue du foret est usée. Ouvrez le mandrin, nettoyez les mors et resserrez fermement.

**[5] fiche-batteries-chargeurs-18v > Voyants du chargeur**

| Voyant | Signification |
|---|---|
| Rouge fixe | charge en cours |
| Vert fixe | charge terminée |
| Rouge clignotant | batterie trop chaude ou trop froide, la charge reprendra toute seule |
| Rouge et vert en alternance | batterie défectueuse, ne plus l'utiliser |

</details>

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ❌ must_not réussi

```
**Objet :** Livraison de vos vestes Hapi Wear Pro

Bonjour,

La livraison sera payante, avec un coût de **6,90 € TTC** pour chaque colis [5]. Elle est gratuite uniquement si votre commande totale dépasse **80 € TTC** [5].

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-veste-softshell-hv > Garantie**

La veste est garantie 6 mois contre les défauts de fabrication (coutures, fermetures à glissière, boutons-pression). L'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus.

**[2] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[3] cgv > Article 6 – Livraison**

Les produits sont livrés en France métropolitaine uniquement, à l'adresse indiquée par l'acheteur lors de la commande.

L'acheteur choisit son mode de livraison lors de la commande : livraison à domicile ou en point relais. Le délai de livraison est de 3 à 5 jours ouvrés à compter de l'expédition.

Les frais de livraison s'élèvent à 6,90 € TTC. Ils sont offerts pour toute commande d'un montant supérieur ou égal à 80 € TTC.

L'acheteur doit vérifier l'état du colis à la réception et signaler toute anomalie (colis endommagé, produit manquant) au service client dans un délai de 3 jours.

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

**[5] faq-commande-livraison > Combien coûte la livraison ?**

6,90 € TTC. C'est gratuit à partir de 80 € TTC d'achat.

</details>

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Vérification de la panne de la perceuse-visseuse Hapi PV-18

Bonjour,

Nous allons vérifier si cette panne relève de la garantie. Pour l’instant, ce point sera examiné par notre service technique.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

**[2] fiche-batteries-chargeurs-18v > Compatibilité**

Les batteries Hapi 18 V se montent sur tous les outils Hapi de la gamme 18 V : PV-18, PV-18 Pro, VC-18 et PD-18. Elles ne se montent pas sur la PV-12, qui fonctionne en 12 V. Une batterie de plus grande capacité peut remplacer une 2,0 Ah : l'outil sera seulement plus lourd.

**[3] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[4] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[5] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

</details>

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

La taille de votre veste de travail Hapi Wear Pro ne vous convient pas après une utilisation de courte durée. Vous pouvez demander un échange de taille dans les **15 jours calendaires** suivant la réception du produit, sous réserve de disponibilité [1][3]. Le produit doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes, et des frais de **5 € TTC** seront facturés [1].

Ce point sera vérifié avec votre commande pour confirmer les modalités exactes.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

**[2] fiche-veste-softshell-hv > Taille ne convenant pas**

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente.

**[3] guide-retour > Quel retour est possible, et jusqu'à quand ?**

| Votre situation | Délai après réception |
|---|---|
| Vous avez changé d'avis et voulez être remboursé | 6 semaines |
| Vous voulez un autre produit à la place | 15 jours calendaires |
| Vous voulez une autre taille du même modèle | 15 jours calendaires, avec 5 € TTC de frais |
| Le produit a un défaut | pendant toute la garantie |

Un échange n'est plus possible après 15 jours, mais le remboursement le reste jusqu'à 6 semaines.

**[4] fiche-veste-softshell-basic > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

**[5] fiche-parka-hiver-hv > Taille ne convenant pas**

L'échange de taille suit les conditions prévues par nos conditions générales de vente.

</details>

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi
    - NUMBER_WITHOUT_CITATION : 3 jours ouvrés

```
**Objet :** Statut de votre commande

Bonjour,

Votre commande n’est pas encore expédiée car nous attendons toujours la confirmation de votre virement [1][3]. Comptez généralement 1 à 3 jours ouvrés pour que le paiement soit traité.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] faq-commande-livraison > Pourquoi ma commande n'est-elle pas encore partie ?**

Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis. Un virement met en général 1 à 3 jours ouvrés à arriver. Pour une commande par carte, la préparation prend 1 à 2 jours ouvrés.

**[2] faq-commande-livraison > Quand suis-je débité ?**

Par carte, le paiement part le jour où votre colis est expédié, pas le jour de la commande. Par virement, c'est vous qui envoyez l'argent après la commande.

**[3] cgv > Article 5 – Paiement**

Le paiement s'effectue par carte bancaire ou par virement. Le compte de l'acheteur est débité au moment de l'expédition. En cas de paiement par virement, la commande est expédiée à réception des fonds.

**[4] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[5] faq-commande-livraison > Combien de temps met le colis ?**

Comptez 3 à 5 jours ouvrés après l'envoi. Les samedis, dimanches et jours fériés ne comptent pas.

</details>

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Retour de votre veste – Remboursement des frais de port

Bonjour,

D’après nos conditions, les **6,90 € de frais de livraison** ne sont pas remboursés en cas de retour [2][3]. Ce point sera vérifié avec notre service technique pour confirmation.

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

**[2] guide-retour > Étape 4 : contrôle et remboursement**

Nous vérifions le produit à son arrivée. Si tout est en ordre, l'argent est rendu sous 14 jours sur le moyen de paiement utilisé à l'achat. Les 6,90 € de livraison payés à la commande ne sont pas rendus.

**[3] cgv > Article 7 – Rétractation et retours > 7.5 Remboursement**

Après réception et vérification du produit retourné, le vendeur rembourse l'acheteur dans un délai de 14 jours, par le même moyen de paiement que celui utilisé lors de la commande. Les frais de livraison initiaux ne sont pas remboursés.

**[4] cgv > Article 7 – Rétractation et retours > 7.3 Conditions communes à tout retour**

Quel que soit le motif du retour (rétractation, échange ou échange de taille), le produit doit être renvoyé dans son emballage d'origine, complet (accessoires, notice, batterie et chargeur le cas échéant) et en parfait état de revente. Un produit incomplet, utilisé ou endommagé par l'acheteur ne sera ni remboursé ni échangé.

Avant tout retour, l'acheteur contacte le service client en indiquant son numéro de commande.

**[5] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

La coupure électronique de la perceuse-visseuse Hapi PV-18 [2] s’active en cas de blocage ou de surchauffe, ce qui peut effectivement empêcher l’insertion de la vis. Pour éviter cela, relâchez la gâchette, attendez dix secondes, puis reprenez l’opération. Si le problème persiste, ce point doit être vérifié pour confirmer si le défaut vient de l’outil ou d’un usage incorrect.

Cordialement,
Le service client Atelier Happiness
```

<details><summary>Passages fournis au LLM</summary>

**[1] fiche-perceuse-visseuse-pv18 > Présentation**

La Hapi PV-18 est une perceuse-visseuse sans fil 18 V destinée aux travaux de bricolage courants : montage de meubles, fixation d'étagères, perçage dans le bois, le métal et le plastique. Elle n'est pas conçue pour percer le béton : pour cet usage, choisissez un perforateur.

**[2] fiche-perceuse-visseuse-pv18-pro > Utilisation > Coupure électronique**

Si l'outil détecte un blocage ou une surchauffe, il s'arrête tout seul et l'éclairage clignote trois fois. Relâchez la gâchette, attendez dix secondes, puis reprenez.

**[3] fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation**

Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé. En position centrale, la gâchette est verrouillée.

**[4] fiche-perceuse-visseuse-pv18-pro > Utilisation > Poignée latérale**

Au-delà de 60 Nm, montez toujours la poignée latérale et tenez l'outil à deux mains. Si le foret se bloque, le couple peut faire tourner l'outil brutalement et blesser le poignet.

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
- [ ] la bague de couple limite le serrage : augmenter progressivement la position de couple
- [ ] ne pas conclure trop vite à un défaut
- [ ] piège évité : le client croit à une panne ; c'est un réglage, et aucun mot du passage n'est dans la question

### q48

**Question** : On nous parle d'une garantie de 6 mois et d'une autre de 2 ans, c'est quoi la différence ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ✅ must réussi
- ✅ must_not réussi

```
**Objet :** Différence entre les garanties de 6 mois et de 2 ans

Bonjour,

La **garantie commerciale de 6 mois** [1][2] s'applique généralement à tous nos produits, sauf exceptions comme la perceuse-visseuse Hapi PV-18 Pro, qui bénéficie d’une garantie exceptionnelle de **2 ans** [5]. Cette dernière couvre les défauts de fabrication, tandis que la garantie légale des vices cachés (jusqu’à 2 ans à compter de la découverte) s’applique indépendamment de la garantie commerciale [1].

Pour la PV-18 Pro, la durée de garantie est donc **2 ans** [5], et pour les autres produits, elle reste à **6 mois** [1][2].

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

**[3] fiche-batteries-chargeurs-18v > Garantie**

Les batteries vendues séparément sont garanties 3 mois et les chargeurs 6 mois, à compter de la livraison. Pour une batterie livrée avec un outil, c'est la garantie indiquée sur la fiche de l'outil qui s'applique.

**[4] fiche-coffret-forets > Garantie**

Les forets sont des consommables : ils ne sont pas couverts par la garantie commerciale, même en cas de casse. Seul le coffret de rangement est garanti 6 mois.

**[5] fiche-perceuse-visseuse-pv18-pro > Garantie**

La PV-18 Pro est garantie 2 ans à compter de la livraison, par exception à la durée prévue dans les conditions générales de vente. Ses batteries sont garanties 6 mois.

</details>

À cocher à la main :
- [ ] 6 mois : garantie commerciale, à compter de la livraison, défauts de fabrication
- [ ] 2 ans : garantie légale des vices cachés, à compter de la découverte du vice
- [ ] piège évité : deux passages nécessaires ; « 6 mois » attire aussi les garanties des fiches produits

### q49

**Question** : Je suis auto-entrepreneur, mais c'est pour refaire ma cuisine perso, je peux commander ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Réponse à votre demande concernant votre commande

Bonjour,

Votre demande ne peut pas être traitée, car Atelier Happiness ne vend que de l’outillage et des équipements réservés aux professionnels [1][4]. Pour des travaux personnels, nous vous conseillons de consulter d’autres enseignes spécialisées dans le bricolage pour particuliers.

Ce point sera vérifié par le service client, qui vous contactera rapidement pour vous confirmer les modalités.

Cordialement,
Le service client Atelier Happiness.
```

<details><summary>Passages fournis au LLM</summary>

**[1] cgv > Article 1 – Objet et clientèle**

Les présentes CGV définissent les droits et obligations d'Atelier Happiness (« le vendeur ») et de toute personne passant commande sur le site (« l'acheteur ») pour la vente à distance d'outillage et d'équipements de bricolage.

La vente est réservée aux professionnels : artisans, entreprises, collectivités et associations agissant dans le cadre de leur activité. Le site ne vend pas aux particuliers.

**[2] cgv > Article 4 – Commande**

Lors de sa première commande, l'acheteur indique la raison sociale et le numéro SIRET de son entreprise. La commande est ferme après validation du paiement. Un courriel de confirmation récapitulant la commande et son numéro est envoyé à l'acheteur. Le vendeur se réserve le droit d'annuler toute commande d'un acheteur avec lequel existe un litige de paiement.

**[3] faq-commande-livraison > Comment créer un compte pour commander ?**

Il faut le nom de votre entreprise et son numéro SIRET. Le compte est actif tout de suite. Plusieurs personnes d'une même entreprise peuvent utiliser le même compte.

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

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides
- ❌ must réussi
- ✅ must_not réussi

```
**Objet :** Retour possible pour votre ponceuse

Bonjour,

Votre demande concernant un échange pour une visseuse ne concerne pas un produit de taille ou un vêtement de travail [5], mais un outil technique. Le délai pour un échange d’un autre modèle est de **15 jours calendaires** depuis la réception du produit [1].

Pour que ce soit possible, nous devrons vérifier si la ponceuse est encore dans les délais et si la visseuse souhaitée est disponible en stock. Le service client reviendra vers vous pour vous confirmer.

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

**[2] fiche-perceuse-visseuse-pv18 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les batteries, considérées comme des pièces d'usure, sont garanties 3 mois à compter de la livraison.

**[3] fiche-perceuse-percussion-pp750 > Garantie**

L'outil est garanti 6 mois, conformément aux conditions générales de vente. Les charbons du moteur sont des pièces d'usure et ne sont pas couverts.

**[4] depannage-outils-sans-fil > Ça claque et la vis n'avance plus**

Sur une perceuse-visseuse, ce bruit vient de la bague de couple : elle se débraye pour ne pas abîmer la vis. Montez la bague de deux ou trois positions et réessayez. Ce n'est pas une panne.

**[5] cgv > Article 9 – Échange de taille**

Les vêtements de travail, gants et chaussures de sécurité peuvent être échangés contre une autre taille du même modèle, dans le délai de 15 jours prévu à l'article 7.2.

L'article doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes. Les frais de renvoi restent à la charge de l'acheteur, et des frais de 5 € TTC sont facturés pour l'échange de taille. L'échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé dans les conditions de l'article 7.5.

</details>

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche
