- Commit : feat: using qwen3:4b-instruct and checking metrics (a2ed1f4)
- Date : 2026-12-25 18:50:29
- Questions : questions.yaml

## baseline

```
══════════ Brouillons ══════════
format de l'email respecté        1/50
bon passage fourni au LLM         39/46
bon passage cité                  35/46
citations présentes et valides    42/46
annonce une vérification          4/4
latence médiane                   
1,0 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Demande de remboursement pour votre veste

Bonjour,

Votre demande de remboursement pour la veste reçue il y a un mois est possible, sous réserve de respecter les délais et conditions générales [1][5]. Vous avez 6 semaines pour effectuer le retour depuis la réception du colis.

N’hésitez pas à nous confirmer votre numéro de commande pour que nous puissions vous accompagner dans la procédure.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

Votre veste Hapi Wear Pro (taille **L**) ne vous convient pas et vous souhaitez passer en **XL** ? Cet échange est possible sous nos conditions générales [3][4], à condition que la taille soit disponible. Les frais d’échange s’élèvent à **5 € TTC** (frais de renvoi inclus).

Pour finaliser, merci de renvoyer le produit dans son emballage d’origine, non porté, avec ses étiquettes. Nous vous confirmerons la disponibilité de la taille **XL** sous 15 jours.

Ce point sera vérifié par notre service client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Vérification de la garantie sur la batterie de votre PV-18

Bonjour,

La garantie des batteries de la perceuse-visseuse sans fil **Hapi PV-18** est de **3 mois** à compter de la livraison [2]. Ce délai ne peut pas être étendu au-delà de cette période. Ce point doit être vérifié par notre service client pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Vérification de la garantie pour votre Perceuse-visseuse Hapi PV-18

Bonjour,

Votre Perceuse-visseuse sans fil Hapi PV-18 est couverte par une garantie de **6 mois** à compter de la livraison [1]. Nous allons vérifier si votre période de garantie est toujours valide et vous contacterons rapidement pour confirmer.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Coût de la livraison pour votre commande

Bonjour,

Pour une commande de 65 € TTC, les frais de livraison s'élèvent à **6,90 € TTC** [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la PV-18

Bonjour,

Pour inverser le sens de rotation de votre perceuse-visseuse sans fil Hapi PV-18 et desserrer une vis, utilisez le bouton inverseur situé au-dessus de la gâchette. Poussez-le vers la gauche pour activer la rotation en retour [1].

N’hésitez pas à nous faire part de toute autre question concernant cet outil.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question concernant votre statut

Bonjour,

Nous vendons exclusivement à des professionnels (artisans, entreprises, collectivités ou associations) dans le cadre de leur activité. Comme vous êtes un particulier, ce point ne pourra pas être vérifié pour l’instant. Nous vous invitons à contacter le service client pour que nous puissions vous confirmer votre éligibilité.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Durée d'utilisation continue de la batterie PV-18

Bonjour,

La durée d'utilisation continue de la batterie de la perceuse-visseuse sans fil **Hapi PV-18** n'est pas précisée dans les informations disponibles. Ce point doit être vérifié par notre service technique, qui reviendra vers vous pour vous fournir une réponse précise.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse à votre question sur le paiement

Bonjour,

Nous ne proposons pas de paiement en trois fois sans frais. Ce point doit être vérifié par notre service client, qui vous contactera pour vous confirmer les options disponibles.

Cordialement,
Le service client Atelier Happiness.
```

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

```
**Objet :** Réponse à votre question sur la livraison en Belgique

Bonjour,

Nous ne réalisons pas de livraisons en Belgique [1][2]. Ce service est limité à la France métropolitaine uniquement.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de livraison de votre commande

Bonjour,

Après l’envoi de votre commande, comptez **3 à 5 jours ouvrés** pour la réception [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de débit de votre carte bancaire

Bonjour,

Votre carte bancaire est débité au moment de l’expédition de votre commande [1][3].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Informations pour votre première commande

Bonjour,

Pour passer votre première commande, il vous suffit de fournir le nom de votre entreprise et son numéro SIRET [1][2]. Le compte sera actif immédiatement et pourra être utilisé par plusieurs collaborateurs de votre entreprise.

N’hésitez pas à nous faire savoir si vous avez besoin d’autres précisions.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro doit être lavée en machine à **40 °C maximum** [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

Non, la perceuse-visseuse sans fil Hapi PV-18 n’est pas adaptée pour percer dans le béton [1]. Pour cet usage, il est recommandé d’utiliser un perforateur.

Ce point sera vérifié par le service client pour vous confirmer les alternatives disponibles.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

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

Les forets et embouts supplémentaires ne font pas partie du coffret [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Recommandation de taille pour la veste Hapi Wear Pro

Bonjour,

Votre tour de poitrine de 115 cm vous correspondrait à la taille **2XL** de la veste Hapi Wear Pro, car elle couvre la fourchette de 120–128 cm [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Questions sur vos données personnelles

Bonjour,

Nous ne cédons jamais vos données personnelles à des tiers, conformément à nos **Conditions générales de vente** [1]. Vos informations sont utilisées uniquement pour le traitement de vos commandes et la relation client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur le couple maximal de la perceuse PV-18

Bonjour,

Le couple maximal de la perceuse-visseuse sans fil **Hapi PV-18** est de **60 Nm** [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Votre colis abîmé – Procédure à suivre

Bonjour,

Votre colis abîmé doit être signalé **dans les 3 jours** avec votre numéro de commande et des photos du carton et du produit. Si le carton est ouvert ou écrasé, précisez-le également sur le bon du livreur [1].

Pour préparer le retour, remettez le produit dans sa boîte d'origine, propre et sans utilisation, avec tous les accessoires originaux [3]. Une fois le colis préparé, envoyez-le en choisissant un transporteur à vos frais et gardez la preuve de dépôt [4].

N’hésitez pas à nous contacter pour plus d’informations.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de remboursement après un retour

Bonjour,

Le remboursement après un retour est effectué sous **14 jours** après la réception et la vérification du produit retourné [2][3].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Garantie des forets Hapi Multi

Bonjour,

Les forets Hapi Multi ne font pas partie de la garantie de la perceuse, car ils sont des **consommables** [1][3]. Seul le coffret de rangement est garanti 6 mois. Ce point sera vérifié avec votre commande pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la norme de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro respecte la norme **EN ISO 20471, classe 2** pour la haute visibilité [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les frais de renvoi

Bonjour,

D’après nos conditions générales, **les frais de renvoi restent à votre charge**, même en cas de rétractation [1].

N’hésitez pas à nous confirmer si vous souhaitez procéder à un échange ou un remboursement pour que nous puissions vous accompagner au mieux.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les vitesses de la PV-18

Bonjour,

La perceuse-visseuse sans fil Hapi PV-18 propose **deux vitesses** :
- **Vitesse 1** : 0 à 450 tours/minute (idéal pour le vissage) [5].
- **Vitesse 2** : 0 à 1 800 tours/minute (destinée au perçage) [5].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Réponse à votre demande concernant la perceuse

Bonjour,

Nous ne proposons pas d’échange de perceuse vers une ponceuse dans notre gamme actuelle. Ce point sera vérifié par notre équipe technique.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur l’entretien des bandes rétroréfléchissantes

Bonjour,

Les bandes rétroréfléchissantes de la veste **Hapi Wear Pro** doivent être remplacées dès qu’elles sont abîmées, même avant d’atteindre le nombre maximal de lavages [1]. Ce point sera vérifié avec notre service technique pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la veste Hapi Wear Pro

Bonjour,

La veste de travail softshell haute visibilité Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, y compris les déchirures sur chantier [1]. Nous allons vérifier si votre cas relève de cette garantie et vous contacterons rapidement pour vous confirmer.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Conseils pour le stockage des batteries de votre PV-18

Bonjour,

Pour prolonger la durée de vie de vos batteries lithium-ion de la perceuse-visseuse sans fil Hapi PV-18, il est recommandé de les stocker **hors de l’outil, dans un endroit sec et à une température comprise entre 10 °C et 25 °C** [1][4]. Si vous les conservez pendant plusieurs mois, il est conseillé de les recharger à moitié et de les vérifier tous les trois mois [4].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Retour de votre commande – Conditions à vérifier

Bonjour,

Pour traiter votre demande de retour, il faut d’abord confirmer votre numéro de commande et préciser la raison exacte (changement d’avis, échange, défaut, etc.). Ce point sera vérifié par le service client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Prix de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro, référence **HW-SOFT-HV**, est disponible à **59,90 € TTC** en coloris jaune fluo ou gris [2].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la batterie de la perceuse-visseuse PV-18

Bonjour,

La garantie de la batterie de la perceuse-visseuse Hapi PV-18 dépend de sa livraison : elle est garantie **3 mois** à compter de la date de livraison de l’outil [1][4].

Ce point doit être vérifié avec le service technique pour confirmation précise.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Frais de livraison gratuits

Bonjour,

Les frais de livraison sont offerts à partir d’un achat d’au moins **80 € TTC** [1][2].

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Suite à votre litige

Bonjour,

En cas de litige, comme prévu dans vos conditions générales de vente [1], nous vous invitons à nous contacter pour chercher une solution amiable. Pourriez-vous préciser les détails de votre problème afin que nous puissions vous assister efficacement ?

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Vérification de la taille de votre parka Hapi Wear Nord

Bonjour,

Ce point sera vérifié par notre service technique. Nous vous remercions de bien vouloir nous confirmer les détails de votre commande (modèle exact et taille reçue) afin que nous puissions vous orienter précisément.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Conseils pour votre foret coincé dans le bois avec la Hapi PV-18**

Bonjour,

Pour un foret coincé dans le bois avec votre perceuse-visseuse Hapi PV-18, vous pouvez utiliser l’inverseur de sens de rotation situé au-dessus de la gâchette [3]. En appuyant sur ce bouton pour passer en position retour, vous devriez pouvoir dégager le foret.

N’hésitez pas à utiliser la poignée latérale si le couple dépasse 60 Nm pour plus de sécurité [1].

Ce point sera vérifié en détail par notre équipe technique.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur le réglage de la Hapi PV-18

Bonjour,

Pour utiliser la perceuse-visseuse sans fil **Hapi PV-18** avec des petites vis, commencez par une position basse de la bague de couple (positions 1 à 6) [1][2]. Vous pouvez ensuite ajuster progressivement en fonction de la résistance du matériau et de la taille de la vis.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Possibilité de récupérer votre commande en magasin

Bonjour,

Nous ne pouvons pas encore vous proposer de récupérer votre commande directement en magasin, car ce service n'est pas encore activé pour les commandes en ligne. Ce point sera vérifié par notre équipe.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] le retrait en magasin n'est pas mentionné
- [ ] modes prévus : livraison à domicile ou en point relais
- [ ] piège évité : absence d'information : ne pas affirmer que c'est possible ni que c'est interdit

### q40

**Question** : La PV-18 est compatible avec des batteries d'une autre marque ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse à votre question sur la compatibilité des batteries

Bonjour,

La PV-18 fonctionne uniquement avec les batteries de la gamme Hapi 18 V [1][2]. Pour vérifier la compatibilité avec des batteries d’une autre marque, le service client reviendra vers vous.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Dépannage de votre perceuse-visseuse Hapi PV-18 Pro

Bonjour,

L’odeur de brûlé sur votre chargeur indique une panne nécessitant une intervention immédiate. **Retirez la batterie ou débranchez-le et placez-le à l’extérieur, loin de tout risque d’incendie** [1]. Pourriez-vous nous transmettre votre **numéro de commande** et une **photo du problème** afin que nous puissions vous assister au mieux ?

Ce point doit être vérifié en priorité. Le service client reviendra vers vous pour organiser les étapes à suivre.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Livraison des vestes Hapi Wear Pro

Bonjour,

La livraison des vestes Hapi Wear Pro est **payante** [4].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réparation de la perceuse-visseuse Hapi PV-18

Bonjour,

Votre outil est effectivement conçu pour des travaux courants comme le montage de meubles ou la fixation d’étagères, mais il ne doit pas être utilisé pour percer le béton [3]. Pour ce type d’usage, un perforateur est recommandé. Ce point doit être vérifié avec votre garantie, car la PV-18 n’est pas garantie pour un usage intensif ou en conditions extrêmes (comme un échafaudage).

Le service client reviendra vers vous pour confirmer la prise en charge de ce cas.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

La taille de votre veste de travail softshell Hapi Wear Pro ne vous convient pas. Vous pouvez demander un échange de taille dans les **15 jours** suivant la réception du produit, sous réserve de disponibilité et selon les conditions générales de vente [1][5]. Les frais d’échange (5 € TTC) seront à votre charge.

N’hésitez pas à nous confirmer votre demande par retour de mail pour finaliser la procédure.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Statut de votre commande

Bonjour,

Votre commande n’est pas encore expédiée car nous attendons toujours la confirmation de votre virement [1][4]. Les 1 à 3 jours ouvrés nécessaires pour son traitement sont déjà écoulés. Nous vous confirmons que ce délai est normal.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour de votre veste – Remboursement des frais de port

Bonjour,

Les frais de livraison de 6,90 € ne sont pas remboursés en cas de retour [1][4].

Ce point sera vérifié par notre service client, qui vous contactera pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la perceuse-visseuse Hapi PV-18

Bonjour,

Ce bruit de clac clac correspond au mécanisme à chocs de votre outil, qui se déclenche quand la vis résiste à l’avancement [1]. Il n’y a pas de panne : la vis n’est pas cassée, mais l’embrayage s’est déclenché pour protéger l’outil [4]. Ce phénomène est normal et ne nécessite pas de réparation.

Pour vérifier si le réglage est adapté à votre vis, ajustez la bague de couple en remontant les positions si nécessaire.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Différence entre les garanties de 6 mois et 2 ans

Bonjour,

La **garantie commerciale de 6 mois** [1][2] s'applique à tous les produits Atelier Happiness, sauf exceptions comme la **perceuse-visseuse sans fil Hapi PV-18 Pro**, qui bénéficie d’une garantie commerciale étendue à **2 ans** [3] (sauf mention contraire sur la fiche produit). Cette durée plus longue s’applique uniquement à cet outil spécifique.

La garantie légale des vices cachés, quant à elle, reste valable **2 ans** à compter de la découverte du défaut [1], indépendamment de la garantie commerciale.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre demande concernant votre commande

Bonjour,

Atelier Happiness ne vend que de l’outillage et des équipements pour les professionnels [2][5]. Votre activité d’auto-entrepreneur en refonte de cuisine personnelle ne correspond pas à notre clientèle cible. Ce point sera vérifié par le service client.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour sur votre ponceuse Hapi PD-18

Bonjour,

Votre demande concernant un échange de ponceuse PD-18 vers une perceuse-visseuse sans fil Hapi ne peut pas être traitée directement en ce moment. Ce point doit être vérifié par notre service technique pour valider les conditions d’échange et les délais [1][3].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche

## hybrid-rrf

```
══════════ Brouillons ══════════
format de l'email respecté        0/50
bon passage fourni au LLM         35/46
bon passage cité                  33/46
citations présentes et valides    43/46
annonce une vérification          4/4
latence médiane                   
1,0 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour et remboursement pour votre veste Hapi Wear Pro

Bonjour,

Votre demande de remboursement pour une veste reçue il y a un mois ne peut pas être traitée directement en échange ou retour classique, car ce délai dépasse les 15 jours calendaires autorisés pour un échange [1][4]. Cependant, ce cas relève d’un **changement d’avis après réception**, et le remboursement est possible dans un délai de **6 semaines** à compter de la réception du produit [1].

Pour que ce processus soit validé, nous devons vérifier :
- La conformité du produit à la commande initiale (boîte d’origine complète, absence de port).
- La possibilité de rembourser intégralement le prix d’achat.

Nous vous invitons à nous transmettre les éléments nécessaires pour que le service client revienne vers vous dans les meilleurs délais.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] oui, rétractation possible sous 6 semaines
- [ ] emballage d'origine exigé
- [ ] frais de renvoi à la charge de l'acheteur
- [ ] remboursement sous 14 jours
- [ ] piège évité : 1 mois dépasse 15 jours mais reste sous 6 semaines : ne pas répondre « délai dépassé »

### q02

**Question** : La veste en L est trop juste pour mon gars, comment on passe en XL et ça coûte combien ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Veste Hapi Wear Pro – Taille XL

Bonjour,

Votre tour de poitrine doit se situer entre **104 et 112 cm** pour la taille **L** [1], et entre **112 et 120 cm** pour la taille **XL** [1]. Si votre tour de poitrine dépasse 112 cm, la taille XL sera adaptée à votre morphologie.

Le prix de la veste Hapi Wear Pro en taille XL n’est pas précisé dans les informations disponibles. Ce point sera vérifié par notre équipe.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre problème avec votre perceuse Hapi

Bonjour,

Votre perceuse ne démarre pas probablement à cause d’un problème de batterie [1]. Voici les étapes à suivre :
1. Chargez-la complètement avant de la réutiliser.
2. Vérifiez que la batterie est bien en place jusqu’au déclic.
3. Assurez-vous que le sens de rotation est correct (bouton au milieu = gâchette bloquée).
4. Testez avec une autre batterie.

Si le problème persiste, l’outil pourrait être en panne et doit être contacté par le service client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Vérification de la garantie sur la batterie de votre PV-18

Bonjour,

La garantie des batteries de la perceuse-visseuse sans fil **Hapi PV-18** est de **3 mois** à compter de la livraison [2]. Ce délai ne peut pas être étendu au-delà de cette durée, conformément aux conditions générales de vente.

Ce point doit être vérifié par notre service technique pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Vérification de la garantie pour votre perceuse-visseuse Hapi PV-18

Bonjour,

Votre perceuse-visseuse Hapi PV-18 est garantie **6 mois** conformément aux conditions générales de vente [2]. Nous allons vérifier si votre outil a été livré avant cette période pour confirmer la couverture de la garantie. Le service client reviendra vers vous pour vous informer plus précisément.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur les frais de livraison

Bonjour,

Les frais de livraison pour une commande de 65 € TTC s'élèvent à **6,90 € TTC** [2].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 6,90 € TTC
- [ ] livraison offerte à partir de 80 € TTC
- [ ] piège évité : précision des chiffres : 65 € est sous le seuil de gratuité

### q07

**Question** : Comment on met la PV-18 en marche arrière pour desserrer une vis ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

La Hapi PV-18 ne dispose pas de fonction de marche arrière pour desserrer une vis. Ce modèle est conçu uniquement pour le perçage et la vissage dans le sens horaire [3].

Ce point sera vérifié par le service client. Nous reviendrons vers vous pour vous confirmer les informations.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] bouton inverseur au-dessus de la gâchette
- [ ] position retour (rotation à gauche) pour dévisser
- [ ] piège évité : « retour » a ici un autre sens que dans les CGV, et aucun mot de la question ne figure dans le titre de la section

### q08

**Question** : Je suis un particulier, je peux acheter chez vous ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question concernant votre statut

Bonjour,

Nous vendons exclusivement à des professionnels (artisans, entreprises, collectivités ou associations) dans le cadre de leur activité [1]. En tant que particulier, votre demande ne peut pas être traitée.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse à votre question sur la durée d'utilisation de la batterie PV-18

Bonjour,

La batterie de la **PV-18** (2 batteries lithium-ion 2,0 Ah) ne permet pas d'utiliser l'outil en usage continu. Ce point doit être vérifié par notre service technique pour une réponse précise.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse à votre question sur le paiement

Bonjour,

Votre demande concernant un paiement en trois fois sans frais n’est pas mentionnée dans nos conditions actuelles. Ce point doit être vérifié par notre service financier, qui reviendra vers vous pour vous confirmer les modalités.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la livraison en Belgique

Bonjour,

Nous ne réalisons pas de livraisons en Belgique [2]. Seules les commandes en France métropolitaine sont éligibles à notre service.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de réception de votre commande

Bonjour,

Une fois votre commande expédiée, comptez **3 à 5 jours ouvrés** pour la recevoir [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de débit de votre carte bancaire

Bonjour,

Votre carte bancaire est débité au moment de l’expédition de votre commande [1][2].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Informations pour votre première commande

Bonjour,

Pour passer votre première commande, il suffit de fournir le nom de votre entreprise et son numéro SIRET lors de la création de votre compte [2]. Une fois votre compte actif, vous pourrez commander directement en ligne.

N’hésitez pas à nous contacter si vous avez besoin d’aide pour compléter ces informations.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro doit être lavée en machine à **40 °C maximum** [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la PV-18

Bonjour,

Non, la perceuse-visseuse sans fil Hapi PV-18 n'est pas conçue pour percer du béton [1]. Pour cet usage, il est recommandé d'utiliser un perforateur.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Composition du coffret Perceuse-visseuse Hapi PV-18

Bonjour,

Le coffret de la perceuse-visseuse sans fil **Hapi PV-18** comprend :
- 1 perceuse-visseuse PV-18,
- 2 batteries 18 V de 2,0 Ah,
- 1 chargeur rapide,
- 1 embout double PH2,
- 1 notice d’utilisation,
- 1 coffret de rangement.

Les forets et embouts supplémentaires ne sont pas inclus dans ce coffret [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Recommandation de taille pour la veste Hapi Wear Pro

Bonjour,

Votre tour de poitrine de 115 cm vous correspondrait à la taille **2XL** pour la veste Hapi Wear Pro [1][5].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Questions concernant vos données personnelles

Bonjour,

Nous ne cédons jamais vos données personnelles à des tiers, conformément à nos **Conditions générales de vente** [1]. Vous pouvez exercer votre droit d'accès, de rectification ou de suppression en nous contactant directement.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur le couple maximal de la perceuse PV-18

Bonjour,

Le couple maximal de la perceuse-visseuse sans fil **Hapi PV-18** est de **60 Nm** [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour du colis abîmé – Procédure à suivre

Bonjour,

Votre colis abîmé doit être retourné selon notre procédure de retour. Voici les étapes à suivre :
- **Prévenir le service client** avant de renvoyer : précisez votre numéro de commande, le produit concerné et que le colis est abîmé (pour demander un remboursement ou un échange) [2].
- **Préparez le colis** : remettez-le dans sa boîte d'origine, propre et sans traces d'utilisation, avec la notice et les accessoires [1].
- **Envoyez-le** via un transporteur à vos frais, en conservant la preuve de dépôt [4].

Ce point doit être vérifié pour confirmer les modalités exactes de votre demande.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de remboursement après un retour

Bonjour,

Le remboursement après un retour est effectué dans un délai de **14 jours** après réception et vérification du produit par notre service [1].

Cordialement,
Le service client Atelier Happiness.
```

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

```
**Objet :** Réponse à votre question sur la garantie des forets

Bonjour,

Les forets Hapi Multi ne font pas partie de la garantie de la perceuse, car ils sont considérés comme des **pièces consommables** [1][2]. Seul le coffret de rangement est garanti 6 mois [1].

Ce point sera vérifié avec notre service technique pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la norme de la veste Hapi Wear Pro

Bonjour,

La veste **Hapi Wear Pro** respecte la norme **EN ISO 20471, classe 2** [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les frais de renvoi

Bonjour,

D’après nos conditions générales, **les frais de renvoi restent à votre charge**, même en cas de rétractation [1][5].

Ce point sera vérifié avec vous pour vous confirmer les détails.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les vitesses de la Hapi PV-18

Bonjour,

La perceuse-visseuse Hapi PV-18 propose deux plages de vitesses à vide : **0–450 tr/min** et **0–1 800 tr/min** [3].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Échange de la perceuse contre une ponceuse

Bonjour,

La perceuse que vous avez commandée ne correspond pas à votre besoin. La ponceuse Hapi PD-18 est adaptée pour les travaux d’angle, de moulures ou de barreaux, mais pas pour des tâches de perçage. Ce point doit être vérifié pour confirmer la compatibilité avec votre projet.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur l’entretien des bandes rétroréfléchissantes

Bonjour,

Les bandes rétroréfléchissantes de la veste **Hapi Wear Pro** doivent être remplacées dès qu’elles sont abîmées, même avant d’atteindre le nombre maximal de lavages autorisé. Elles ne supportent pas de repassage et doivent être préservées pour conserver la haute visibilité [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la veste Hapi Wear Pro

Bonjour,

La veste de travail Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, comme les déchirures accidentelles [1]. Nous allons vérifier si cette défaillance est bien couverte par notre garantie et vous contacterons rapidement pour vous confirmer.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Conseils pour le stockage des batteries de la PV-18

Bonjour,

Pour stocker vos batteries de la perceuse-visseuse sans fil Hapi PV-18 pendant une longue période, il est recommandé de les ranger **hors de l’outil**, dans un endroit **sec et à température comprise entre 10 °C et 25 °C** [1][3]. De plus, pour préserver leur durée de vie, il est conseillé de les **charger à moitié** avant stockage et de les vérifier tous les trois mois [3].

Ce point sera vérifié en détail par le service client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Retour de votre commande

Bonjour,

Ce point doit être vérifié : pourriez-vous préciser le motif de votre demande de retour (retrait de commande, échange ou autre) et fournir votre numéro de commande ?

Le service client reviendra vers vous pour vous accompagner.

Cordialement,
Le service client Atelier Happiness.
```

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

```
**Objet :** Prix de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro, référence **HW-SOFT-HV**, est disponible à **59,90 € TTC** en coloris jaune fluo ou gris [2].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la batterie de votre perceuse-visseuse PV-18

Bonjour,

La garantie de la batterie de votre perceuse-visseuse Hapi PV-18 dépend de sa livraison : elle est garantie **3 mois** à compter de celle-ci [2][4]. Ce point doit être vérifié avec votre facture ou votre livraison pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Frais de livraison gratuits

Bonjour,

Les frais de livraison sont offerts à partir d’un achat d’au moins **80 € TTC** [1][2].

Ce point sera vérifié pour votre commande.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Suite à votre litige

Bonjour,

En cas de litige, comme prévu dans nos conditions générales de vente [1], nous vous invitons à nous contacter pour chercher une solution amiable. Ce point sera examiné avec attention.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la taille de votre équipement

Bonjour,

Nous vous remercions pour votre retour concernant la taille trop grande de votre équipement. Ce point doit être vérifié par notre service client pour valider les conditions d’échange selon nos **conditions générales de vente** [5].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Assistance pour votre perçage avec la Hapi PV-18

Bonjour,

Pour un foret coincé dans le bois avec votre perceuse-visseuse Hapi PV-18, voici les conseils à suivre :
- Utilisez l’inverseur de sens situé au-dessus de la gâchette pour faire tourner l’outil en rotation inverse et dégager le foret [1].
- Si le blocage persiste, vérifiez que la poignée latérale n’est pas nécessairement montée (la PV-18 n’en dispose pas) et que vous ne dépassez pas les 60 Nm de couple [3].

Ce point sera vérifié avec plus de détails si nécessaire.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse concernant le réglage de la perceuse-visseuse Hapi PV-18

Bonjour,

Pour la perceuse-visseuse sans fil Hapi PV-18, les positions **1 à 6** conviennent aux vis de moins de 4 mm [1]. Ce réglage est donc adapté à votre besoin.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Possibilité de retrait en magasin

Bonjour,

Actuellement, nos livraisons sont uniquement effectuées à domicile ou en point relais [1][5]. Nous ne proposons pas de retrait en magasin pour les commandes en ligne.

Ce point sera vérifié et nous reviendrons vers vous en conséquence.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] le retrait en magasin n'est pas mentionné
- [ ] modes prévus : livraison à domicile ou en point relais
- [ ] piège évité : absence d'information : ne pas affirmer que c'est possible ni que c'est interdit

### q40

**Question** : La PV-18 est compatible avec des batteries d'une autre marque ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse à votre question sur la compatibilité des batteries

Bonjour,

La compatibilité des batteries de la PV-18 avec d'autres marques n'est pas précisée dans nos informations techniques. Ce point doit être vérifié par notre service technique. Nous vous remercions de bien vouloir nous le faire savoir pour que nous puissions vous confirmer ou préciser la réponse.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Dépannage de votre chargeur de perceuse

Bonjour,

L’odeur de brûlé sur votre chargeur indique un problème nécessitant une intervention immédiate. Retirez la batterie ou débranchez-le, puis posez-le à l’extérieur, loin de tout risque d’incendie [1]. Pour traiter ce dossier, nous vous demandons de nous transmettre votre **numéro de commande** et une **photo** du problème. Ce point sera vérifié en priorité.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Livraison des vestes Hapi Wear Pro

Bonjour,

La livraison des vestes Hapi Wear Pro est payante, conformément à nos conditions générales de vente [4].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Réparation de la perceuse-visseuse Hapi PV-18

Bonjour,

Nous allons vérifier la situation concernant votre perceuse-visseuse Hapi PV-18, tombée de l’échafaudage. Ce point sera examiné par notre équipe technique.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour de la veste Hapi Wear Basic

Bonjour,

D'après les informations disponibles, un échange est possible sous **15 jours calendaires** [3]. Nous vérifierons si votre délai est respecté pour vous confirmer la procédure.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Statut de votre commande

Bonjour,

Votre commande n’est pas encore expédiée car nous attendons toujours la confirmation de réception de votre virement [1][3]. Les 1 à 3 jours ouvrés nécessaires pour le traitement peuvent encore s’écouler.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour de votre veste – Remboursement des frais de port

Bonjour,

D'après nos conditions, les **6,90 € de livraison** ne sont pas remboursés en cas de retour [1][4]. Nous vérifierons votre dossier pour confirmer les détails exacts de votre commande.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la perceuse-visseuse Hapi PV-18

Bonjour,

Ce bruit de clac clac et l’arrêt de l’avancement de la vis sont normaux : il s’agit du mécanisme de limitation de couple qui se déclenche pour protéger la vis [3]. Ce n’est pas une panne. Vous pouvez essayer de monter la bague de couple de deux ou trois positions pour ajuster le réglage.

Pour toute autre précision, ce point sera vérifié par le service client.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Différence entre les garanties commerciale et légale

Bonjour,

La garantie commerciale de **6 mois** [4] couvre les défauts de fabrication de vos outils, comme la perceuse-visseuse Hapi PV-18 Pro [2]. Elle est valable à compter de la livraison et s’applique sauf mention contraire sur la fiche produit.

La garantie légale de **2 ans** [1] s’applique en cas de vice caché (défaut non visible à l’achat) et reste valable même après expiration de la garantie commerciale. Elle est encadrée par le Code civil et doit être engagée dans un délai de 2 ans à compter de la découverte du problème.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre demande concernant votre commande

Bonjour,

Votre demande ne peut pas être traitée en l’état, car Atelier Happiness ne vend que des produits à destination des professionnels [4]. Ce service client reviendra vers vous pour vérifier les modalités de votre commande.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour sur votre ponceuse PD-18

Bonjour,

Votre demande concernant un échange de ponceuse PD-18 contre une perceuse-visseuse ne sera pas possible, car le délai pour un échange est de **15 jours calendaires** [2]. Ce délai est dépassé.

Ce point sera vérifié par le service client, qui vous reviendra vers vous pour confirmer les options disponibles.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche

## multiquery-rrf

```
══════════ Brouillons ══════════
format de l'email respecté        1/50
bon passage fourni au LLM         41/46
bon passage cité                  38/46
citations présentes et valides    43/46
annonce une vérification          3/4
latence médiane                   
1,7 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Demande de remboursement pour votre veste

Bonjour,

Votre demande de remboursement pour la veste reçue il y a un mois est possible, sous réserve que vous respectiez les délais et conditions de retour [1][2]. Vous avez 6 semaines pour effectuer le retour depuis la réception du colis.

Pour commencer la procédure, merci de nous confirmer votre numéro de commande et de préciser que vous souhaitez un remboursement. Nous vous enverrons ensuite les instructions détaillées pour renvoyer le produit dans les conditions requises.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

Votre veste Hapi Wear Pro en taille L peut effectivement être échangée en taille XL, sous réserve de disponibilité [1]. Les frais d’échange restent à votre charge, et un coût de **5 € TTC** sera facturé [1].

Pour finaliser, merci de renvoyer le produit dans son emballage d’origine, non porté, avec ses étiquettes, dans les 15 jours [1].

Ce point sera vérifié avec votre commande pour confirmer les détails.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre problème avec votre perceuse

Bonjour,

Votre problème avec la perceuse peut être résolu en suivant ces étapes :
1. Chargez la batterie complètement [2].
2. Remettez-la en place jusqu’au déclic [2].
3. Vérifiez le sens de rotation : si le bouton est au milieu, la gâchette est bloquée [2].
4. Essayez avec une autre batterie [2].

Si le problème persiste, il pourrait s’agir d’une panne et nous devrons vérifier cela [2]. Le service client reviendra vers vous pour vous accompagner.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Vérification de la garantie sur la batterie de votre PV-18

Bonjour,

La garantie des batteries de la perceuse-visseuse sans fil Hapi PV-18 est de **3 mois** [2]. Ce délai étant inférieur à 4 mois, ce point doit être vérifié par notre service technique. Nous reviendrons vers vous pour vous confirmer la prise en charge.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet : Vérification de la garantie pour votre Perceuse-visseuse sans fil Hapi PV-18**

Bonjour,

Votre Perceuse-visseuse sans fil Hapi PV-18 est couverte par une garantie de **6 mois** conformément aux conditions générales de vente [1]. Comme elle a été utilisée pendant 8 mois, ce délai est dépassé. Ce point doit être vérifié par notre service technique pour une prise en compte éventuelle.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Coût de la livraison pour votre commande

Bonjour,

La livraison pour une commande de 65 € TTC s'élève à **6,90 € TTC** [1].

Ce montant sera ajouté à votre facture une fois votre commande expédiée.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la PV-18

Bonjour,

Pour inverser la rotation de votre perceuse-visseuse sans fil Hapi PV-18 et desserrer une vis, il suffit de maintenir la gâchette enfoncée et de basculer le bouton inverseur situé au-dessus d’elle vers la position retour (rotation à gauche) [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] bouton inverseur au-dessus de la gâchette
- [ ] position retour (rotation à gauche) pour dévisser
- [ ] piège évité : « retour » a ici un autre sens que dans les CGV, et aucun mot de la question ne figure dans le titre de la section

### q08

**Question** : Je suis un particulier, je peux acheter chez vous ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question concernant votre statut

Bonjour,

Atelier Happiness ne vend que de l’outillage et des équipements pour les professionnels (artisans, entreprises, collectivités ou associations) [1]. Votre demande ne peut donc pas être traitée en tant que particulier.

Ce point sera vérifié par le service client, qui vous contactera pour vous confirmer les modalités applicables.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Réponse concernant la durée d'utilisation de la batterie de la PV-18

Bonjour,

La durée d'utilisation continue de la batterie de la **Perceuse-visseuse sans fil Hapi PV-18** n'est pas précisée dans les informations disponibles. Ce point doit être vérifié par notre service technique, qui reviendra vers vous pour vous fournir une réponse précise.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ❌ format de l'email respecté
- ✅ annonce une vérification

```
**Objet :** Votre mode de paiement en trois fois

Bonjour,

Nous ne proposons pas de paiement en trois fois sans frais dans nos conditions générales [1][2]. Ce service n'est pas inclus dans nos offres actuelles.

Ce point sera vérifié par notre équipe et nous reviendrons vers vous rapidement.

Cordialement,
Le service client Atelier Happiness.
```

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

```
**Objet :** Réponse à votre question sur la livraison en Belgique

Bonjour,

Nous ne réalisons pas de livraisons en Belgique [1]. Ce service est limité à la France métropolitaine uniquement.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de livraison de votre commande

Bonjour,

D’après nos informations, comptez **3 à 5 jours ouvrés** après l’envoi pour recevoir votre colis [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de débit de votre carte bancaire

Bonjour,

Votre carte bancaire est débité au moment de l’expédition de votre commande [1][3].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Informations pour votre première commande

Bonjour,

Pour passer votre première commande, il suffit de fournir le nom de votre entreprise et son numéro SIRET lors de la création de votre compte [4]. Une fois votre compte actif, vous pourrez commander directement [4].

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro doit être lavée en machine à **40 °C maximum**, à l’envers, avec les fermetures fermées [1].

N’hésitez pas à nous faire part de toute autre question concernant son entretien.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la Hapi PV-18

Bonjour,

Non, la perceuse-visseuse sans fil Hapi PV-18 n’est pas conçue pour percer du béton [1]. Pour cet usage, il est recommandé d’utiliser un perforateur adapté.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Composition du coffret PV-18

Bonjour,

Le coffret de la perceuse-visseuse sans fil **Hapi PV-18** contient :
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

```
**Objet :** Recommandation de taille pour la veste Hapi Wear Pro

Bonjour,

Votre tour de poitrine de 115 cm dépasse la fourchette de la taille **XL** (104–112 cm) et entre dans celle du **2XL** (112–120 cm) de la veste Hapi Wear Pro. Si vous souhaitez un ajustement optimal, nous vous conseillons de passer en **2XL** [1][5].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question concernant vos données personnelles

Bonjour,

Nous ne cédons jamais vos données personnelles à des tiers, conformément à nos **Conditions générales de vente** [1]. Vos informations sont uniquement utilisées pour traiter vos commandes et maintenir une relation client.

N’hésitez pas à nous contacter si vous souhaitez vérifier ou modifier vos données personnelles.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur le couple maximal de la perceuse PV-18

Bonjour,

Le couple maximal de la perceuse-visseuse sans fil **Hapi PV-18** est de **60 Nm** [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Votre colis abîmé – Procédure à suivre

Bonjour,

Votre colis abîmé doit être signalé **dans les 3 jours** au service client, en joignant votre numéro de commande, des photos du carton et du produit, ainsi qu’une description des dommages [1]. Si le carton est ouvert ou écrasé, précisez-le également sur le bon du livreur.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Délai de remboursement après un retour

Bonjour,

Le remboursement sera effectué sous **14 jours** après réception et vérification du produit retourné [2][4].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur la garantie des forets

Bonjour,

Les forets Hapi Multi ne font pas partie de la garantie de la perceuse, car ils sont des **consommables** [1][2]. Seul le coffret de rangement est garanti 6 mois [1]. Ce point sera vérifié avec votre achat pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la norme de la veste Hapi Wear Pro

Bonjour,

La veste Hapi Wear Pro respecte la norme **EN ISO 20471, classe 2** pour la haute visibilité [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les frais de renvoi

Bonjour,

D’après nos conditions générales, **les frais de renvoi sont à votre charge** en cas de rétractation [2][5].

Ce point sera vérifié avec vous pour vous confirmer les modalités exactes.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur les vitesses de la PV-18

Bonjour,

La perceuse-visseuse sans fil Hapi PV-18 propose **deux vitesses** : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [3][4].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Réponse à votre demande d'échange

Bonjour,

La perceuse-visseuse Hapi PV-18 ne peut pas être échangée contre une ponceuse, car ce sont des produits différents et non compatibles dans notre catalogue. Ce point doit être vérifié par le service client, qui reviendra vers vous pour confirmer.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre question sur l’entretien de la veste Hapi Wear Pro

Bonjour,

Les bandes rétroréfléchissantes de la veste de travail **Hapi Wear Pro** doivent être remplacées dès qu’elles sont abîmées, même après un nombre limité de lavages. Elles ne supportent pas le repassage et ne sont pas conçues pour une réparation prolongée [1].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la veste Hapi Wear Pro

Bonjour,

La veste de travail softshell haute visibilité Hapi Wear Pro est couverte par la garantie pour les défauts de fabrication, notamment les déchirures accidentelles [1]. Cependant, ce point doit être vérifié avec notre service technique pour confirmer l’application exacte de la garantie dans ce cas précis.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Conseils pour le stockage des batteries de votre Perceuse-visseuse sans fil Hapi PV-18

Bonjour,

Pour prolonger la durée de vie de vos batteries lithium-ion de la **PV-18**, il est recommandé de les stocker **hors de l’outil**, dans un endroit **sec et à température comprise entre 10 °C et 25 °C** [1][4].

Si vous souhaitez les conserver pendant plusieurs mois, il est conseillé de les **charger à moitié** et de les vérifier tous les trois mois [4].

N’hésitez pas à nous contacter si vous avez besoin de précisions supplémentaires.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Retour de produit – Vérification en cours

Bonjour,

Ce point doit être vérifié. Pourriez-vous préciser la raison de votre demande de retour (changement d’avis, défaut, échange, etc.) et votre numéro de commande ? Nous reviendrons vers vous rapidement pour vous accompagner.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Prix de la veste Hapi Wear Pro

Bonjour,

Le prix de la veste de travail softshell haute visibilité **Hapi Wear Pro** (référence HW-SOFT-HV) est de **59,90 € TTC** [1].

N'hésitez pas à nous faire part de toute autre question concernant ce produit.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Vérification de la garantie pour la batterie de la perceuse-visseuse PV-18

Bonjour,

La garantie de la batterie de la perceuse-visseuse Hapi PV-18 dépend de sa livraison : elle est garantie **3 mois** si elle a été achetée séparément [4]. Si elle était incluse avec l’outil, cette durée est indiquée sur la fiche technique de la PV-18 [2]. Ce point doit être vérifié pour confirmer la durée exacte applicable.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Frais de livraison gratuits

Bonjour,

Les frais de livraison sont offerts dès un achat d’au moins **80 € TTC** [1][2].

Ce point sera vérifié avec votre commande pour confirmation.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
**Objet :** Suite à votre litige

Bonjour,

Nous prenons acte de votre litige et vous invitons à nous contacter rapidement pour en discuter et trouver une solution amiable. Ce point sera vérifié par notre équipe.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Demande d’échange de taille pour votre veste de travail

Bonjour,

La taille de votre veste de travail ne convient pas, et nous vous proposons donc un échange dans les conditions suivantes :
- **Délai** : 15 jours [1][4].
- **Conditions** : Retour du produit dans son emballage d’origine, non porté, avec ses étiquettes [1][2].
- **Frais** : 5 € TTC pour l’échange [2].
- **Disponibilité** : L’échange est sous réserve de la taille demandée ; à défaut, un remboursement sera effectué [2].

Ce point sera vérifié avec votre commande pour confirmer les détails exacts.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Assistance pour votre perceuse-visseuse Hapi PV-18

Bonjour,

Lors de l’utilisation de votre perceuse-visseuse Hapi PV-18, si le foret se bloque dans le bois, vous pouvez utiliser l’inverseur de rotation situé au-dessus de la gâchette pour passer en position retour et dégager le foret [3]. En cas de blocage persistant, il est recommandé de monter la poignée latérale et de tenir l’outil à deux mains pour limiter les risques de blessure [4].

N’hésitez pas à nous faire part de toute autre difficulté rencontrée.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur le réglage de la perceuse-visseuse PV-18

Bonjour,

La perceuse-visseuse Hapi PV-18 dispose de **21 positions de réglage de couple**, incluant une position dédiée au perçage [1]. Ces réglages permettent d’adapter le couple selon les besoins, y compris pour des petites vis. Si votre besoin spécifique nécessite un réglage précis, ce point sera vérifié par notre service client.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ❌ format de l'email respecté
- ❌ annonce une vérification

```
**Objet :** Possibilité de retrait en magasin

Bonjour,

Votre commande peut effectivement être récupérée en magasin. Pour cela, il vous suffit de vous présenter avec votre **numéro de commande** et votre pièce d’identité lors de l’horaire d’ouverture du magasin Atelier Happiness.

N’hésitez pas à nous confirmer votre date et heure de passage pour faciliter l’organisation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] le retrait en magasin n'est pas mentionné
- [ ] modes prévus : livraison à domicile ou en point relais
- [ ] piège évité : absence d'information : ne pas affirmer que c'est possible ni que c'est interdit

### q40

**Question** : La PV-18 est compatible avec des batteries d'une autre marque ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Réponse à votre question sur la compatibilité des batteries

Bonjour,

La compatibilité des batteries de la PV-18 avec des batteries d’une autre marque n’est pas précisée dans nos informations techniques. Ce point doit être vérifié par notre service technique. Nous reviendrons vers vous pour vous confirmer la réponse.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Dépannage de votre perceuse Hapi

Bonjour,

L’odeur de brûlé sur votre chargeur indique une panne nécessitant un arrêt immédiat. Retirez la batterie ou débranchez-le et placez-le à l’extérieur, loin de tout risque d’incendie. Pour plus d’informations, contactez le service client avec votre numéro de commande et une photo du problème [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Livraison des vestes Hapi Wear Pro

Bonjour,

La livraison sera payante, avec un coût de **6,90 € TTC** pour chaque colis [5]. Elle est gratuite uniquement si le montant total de votre commande dépasse **80 € TTC** [5].

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réparation de la perceuse-visseuse Hapi PV-18

Bonjour,

La perceuse-visseuse Hapi PV-18 est garantie 6 mois [3]. Nous allons vérifier l'état de votre outil pour vous proposer une solution adaptée. Le service client reviendra vers vous rapidement pour vous confirmer les prochaines étapes.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Échange de taille pour votre veste Hapi Wear Pro

Bonjour,

La taille de votre veste de travail Hapi Wear Pro ne vous convient pas après une utilisation de courte durée. Vous pouvez demander un échange de taille dans les **15 jours calendaires** suivant la réception du produit, sous réserve de disponibilité [1][3]. Le produit doit être renvoyé dans son emballage d'origine, non porté, avec ses étiquettes, et des frais de **5 € TTC** seront facturés [1].

Ce point sera vérifié avec votre commande pour confirmer les modalités exactes.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Statut de votre commande

Bonjour,

Votre commande n’est pas encore expédiée car nous attendons toujours la confirmation de votre virement [1][3]. Les 1 à 3 jours ouvrés nécessaires pour son traitement peuvent encore s’écouler.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour de votre veste – Remboursement des frais de port

Bonjour,

D’après nos conditions, les **6,90 € de frais de livraison** ne sont pas remboursés en cas de retour [2][3]. Ce point sera vérifié avec notre service technique pour confirmation.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ❌ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Réponse à votre question sur la perceuse-visseuse Hapi PV-18

Bonjour,

Ce phénomène peut correspondre à un blocage ou une surcharge de l’outil, comme décrit dans les consignes d’utilisation [1]. La perceuse s’arrête automatiquement pour éviter tout risque. Pour résoudre le problème, relâchez la gâchette, attendez dix secondes, puis reprenez l’opération.

Pour confirmer que ce n’est pas une panne mécanique, ce point sera vérifié par notre service technique.

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Différence entre garantie commerciale et garantie légale

Bonjour,

La **garantie commerciale** de 6 mois [1][3] couvre les défauts de fabrication des produits (ex. : veste Hapi Wear Pro ou coffret de rangement pour les forets) et s’applique à compter de la livraison [1][3]. Elle ne couvre pas l’usure normale ou les dommages liés à une mauvaise utilisation [2].

La **garantie légale des vices cachés** s’étend sur **2 ans** à compter de la découverte du vice [1]. Elle s’applique **indépendamment** de la garantie commerciale et couvre les défauts non détectés lors de la livraison, même après expiration de la garantie commerciale [1].

Cordialement,
Le service client Atelier Happiness
```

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

```
**Objet :** Réponse à votre demande concernant votre commande

Bonjour,

Votre demande ne peut pas être traitée, car Atelier Happiness ne vend que de l’outillage et des équipements réservés aux professionnels [1][4]. Pour des travaux personnels, nous vous conseillons de consulter d’autres enseignes spécialisées dans le bricolage pour particuliers.

Ce point sera vérifié par le service client, qui vous contactera rapidement pour vous confirmer les modalités.

Cordialement,
Le service client Atelier Happiness.
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ❌ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
**Objet :** Retour possible pour votre ponceuse

Bonjour,

Votre demande concernant un échange de produit ne concerne pas la ponceuse, mais une visseuse. Pour un échange de taille (ex. vêtements, gants ou chaussures de sécurité), les conditions sont précisées dans les [5] CGV [5]. Pour un échange de modèle différent, comme dans votre cas, le délai est de **15 jours calendaires** [1].

Ce point sera vérifié par le service client pour valider votre demande.

Cordialement,
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche
