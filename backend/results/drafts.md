- Commit : doc: inference documentation (cd840fc)
- Date : 2026-12-23 17:10:07
- Questions : questions.yaml

## baseline

```
══════════ Brouillons ══════════
format de l'email respecté        50/50
bon passage fourni au LLM         39/46
bon passage cité                  39/46
citations présentes et valides    44/46
annonce une vérification          3/4
latence médiane                   
2,8 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement d'une veste  

Bonjour,  

Vous avez reçu la veste il y a un mois, et vous souhaitez être remboursé. Selon nos conditions, un remboursement est possible jusqu'à 6 semaines après réception [1]. Cependant, le produit doit être renvoyé dans son emballage d'origine, complet et en parfait état [5]. Si ces conditions sont remplies, nous procéderons au remboursement.  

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

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de taille veste de travail  

Bonjour,  

La veste en taille L peut être échangée contre une taille XL dans les conditions prévues par nos conditions générales de vente [3]. L’échange de taille est soumis à un frais de 5 € TTC [3]. Veuillez nous indiquer votre référence de commande pour procéder à l’échange.  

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

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse au problème de démarrage de la perceuse  

Bonjour,  

Si l'outil ne démarre pas, commencez par charger la batterie complètement [1], puis remettez-la en place jusqu'au déclic. Vérifiez également le sens de rotation [1]. Si le problème persiste, il est probablement en panne : contactez le service client.  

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

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse concernant la garantie de la batterie de votre PV-18  

Bonjour,  

La batterie de votre PV-18 est garantie 6 mois à compter de la livraison [2]. Elle est considérée comme une pièce d'usure. Si la batterie ne tient plus la charge après 4 mois, veuillez nous faire savoir, nous vérifierons ce point.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Garantie Perceuse-visseuse PV-18  

Bonjour,  

Votre perceuse-visseuse PV-18 est couverte par la garantie de 6 mois, conformément aux conditions générales de vente [1]. Comme les batteries sont considérées comme des pièces d'usure, elles sont garanties 3 mois à compter de la livraison [1]. Concernant la panne constatée après 8 mois d'utilisation, ce point devra être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Coût de la livraison  

Bonjour,  

La livraison de votre commande de 65 € coûte 6,90 € TTC [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Comment mettre la PV-18 en marche arrière pour desserrer une vis  
Bonjour,  
Pour mettre en marche arrière la perceuse-visseuse PV-18, utilisez le bouton inverseur situé au-dessus de la gâchette. Placez-le en position « retour » (rotation à gauche) pour dévisser ou dégager un foret coincé [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Vente aux particuliers  

Bonjour,  

La vente sur notre site est réservée aux professionnels [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Durée de vie de la batterie de la PV-18  

Bonjour,  

La batterie de la PV-18 est garantie 3 mois [2]. Concernant la durée de vie en usage continu, ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Régler en trois fois sans frais  

Bonjour,  

Aucun passage ne précise la possibilité de régler en trois fois sans frais. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Livraison en Belgique  

Bonjour,  

Nous ne livrons pas en Belgique, uniquement en France métropolitaine [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de livraison après l'expédition  

Bonjour,  

Une fois la commande expédiée, il faut compter 3 à 5 jours ouvrés pour la recevoir [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Débit de la carte bancaire  
Bonjour,  

Votre carte bancaire est débitée le jour où votre colis est expédié [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur la première commande  

Bonjour,  

Pour passer votre première commande, vous devez indiquer la raison sociale et le numéro SIRET de votre entreprise [2]. Votre compte est actif immédiatement et vous recevrez un courriel de confirmation récapitulant votre commande et son numéro [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur le lavage de la veste Hapi Wear Pro  

Bonjour,  

La veste de travail softshell haute visibilité Hapi Wear Pro peut être lavée en machine à 40 °C maximum [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Peut la PV-18 percer dans du béton ?

Bonjour,  

La perceuse-visseuse sans fil Hapi PV-18 ne peut pas percer dans du béton [1]. Elle est conçue pour les travaux de bricolage courants, comme le bois, le métal et le plastique, mais pas pour le béton [1][2].

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Contenu du coffret de la PV-18  
Bonjour,  

Le coffret de la perceuse-visseuse sans fil Hapi PV-18 comprend : 1 perceuse-visseuse PV-18, 2 batteries 18 V 2,0 Ah, 1 chargeur rapide, 1 embout double PH2, 1 notice d'utilisation, 1 coffret de rangement [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Guide des tailles pour la veste Hapi Wear Pro  

Bonjour,  

Pour un tour de poitrine de 115 cm, vous devriez prendre la taille L pour la veste Hapi Wear Pro [1]. Si vous portez un pull épais sous la veste, optez pour la taille XL [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question sur les données personnelles  

Bonjour,  

Selon nos conditions générales de vente [1], les données personnelles des clients sont utilisées uniquement pour le traitement des commandes et la relation client. Elles ne sont jamais cédées à des tiers.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse au message du client  
Bonjour, le couple maximal de la perceuse PV-18 est de 60 Nm [1].  
Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Colis abîmé  

Bonjour,  
Votre colis doit être signalé au service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, indiquez-le également sur le bon du livreur.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de remboursement après un retour  

Bonjour,  

Le délai de remboursement après un retour varie selon la situation. Si vous souhaitez être remboursé sans échange, le délai est de 14 jours ouvrés après la réception et la vérification du produit retourné [2][3]. Si vous avez changé d'avis et souhaitez un remboursement, le délai s'élargit à 6 semaines à compter de la réception du produit [1][5].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Garantie des forets inclus dans la perceuse  

Bonjour,  

Les forets ne sont pas couverts par la garantie commerciale de la perceuse, car ils sont considérés comme des consommables [1]. Seul le coffret de rangement est garanti 6 mois.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : La veste Hapi Wear Pro respecte quelle norme ?  
Bonjour,  

La veste Hapi Wear Pro respecte la norme EN ISO 20471, classe 2 [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Qui paie le renvoi en cas de rétractation  

Bonjour,  

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur la PV18  
Bonjour,  

La perceuse-visseuse PV-18 dispose de deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage, et la vitesse 2 (0–1 800 tr/min) pour le perçage [5].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
Objet : Échange de perceuse contre ponceuse  

Bonjour,  

Nous ne proposons pas d’échange de la perceuse contre une ponceuse. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Durée de vie des bandes rétroréfléchissantes de la veste Hapi Wear Pro  

Bonjour,  

Les bandes rétroréfléchissantes de la veste Hapi Wear Pro conservent leurs propriétés pendant 25 lavages maximum [1]. Au-delà, ou si les bandes sont abîmées, la veste doit être remplacée.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie de la veste de travail Hapi Wear Pro  

Bonjour,  

La veste de travail softshell Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication. Cependant, les déchirures accidentelles ne sont pas couvertes par la garantie [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Stockage des batteries de la PV18  

Bonjour,  

Pour prolonger la durée de vie des batteries de votre PV18, rangez-les dans un endroit sec, entre 10 °C et 25 °C [1][4]. Si vous ne les utilisez pas pendant plusieurs mois, stockez-les à moitié chargées et vérifiez-les tous les trois mois [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] dans un endroit sec, entre 10 °C et 25 °C
- [ ] ne pas les laisser entièrement déchargées pendant plusieurs mois
- [ ] piège évité : « batterie » attire aussi la garantie et les caractéristiques

### q31

**Question** : retour ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Retour  

Bonjour,  

Nous vous invitons à contacter le service client afin de préciser votre demande de retour et d'indiquer votre numéro de commande [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Prix de la veste Hapi Wear Pro  
Bonjour,  

Le prix de la veste Hapi Wear Pro est de 59,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie batterie PV-18  
Bonjour,  

La batterie de la perceuse-visseuse PV-18 est garantie 3 mois à compter de la livraison [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Frais de port offerts  
Bonjour,  

Les frais de port sont offerts à partir de 80 € TTC d'achat [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Litige  

Bonjour,  

Nous vous invitons à nous faire part de vos précisions afin de rechercher une solution amiable, conformément aux conditions générales de vente [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Taille trop grande  
Bonjour,  

Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente [4].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Foret coincé dans le bois avec la PV18  
Bonjour,  

Pour dégager un foret coincé dans le bois, vous pouvez utiliser l'inverseur du sens de rotation [3]. Placez le bouton inverseur en position retour (rotation à gauche) pour dévisser ou dégager le foret. En position centrale, la gâchette est verrouillée [3].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réglage PV18 pour des petites vis  
Bonjour,  

Pour des petites vis, il est recommandé de commencer par une position basse sur la bague de couple, puis d'augmenter progressivement [2].  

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
Objet : Récupération de la commande en magasin  

Bonjour,  

Aucun passage ne précise la possibilité de récupérer la commande directement en magasin. Ce point doit être vérifié.  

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
- ❌ annonce une vérification

```
Objet : Compatibilité de la PV-18 avec des batteries d'une autre marque  
Bonjour,  

La PV-18 fonctionne uniquement avec les batteries Hapi 18 V. Nous ne pouvons pas garantir la compatibilité avec des batteries d'une autre marque [5].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Chargeur de perceuse qui chauffe et sent le brûlé  

Bonjour,  

Nous vous recommandons d'arrêter immédiatement l'utilisation du chargeur et de le placer à l'extérieur, loin de tout objet inflammable. Ne le rallumez pas pour tester. Contactez le service client avec votre numéro de commande et une photo [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Livraison et frais de port  

Bonjour,  

La livraison des 3 vestes Hapi Wear Pro est payante, conformément à nos conditions générales de vente [5].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
Objet : Réparation ou remplacement de la PV-18  
Bonjour,  

La PV-18 étant tombée de l'échafaudage et ne marchant plus, ce point sera vérifié. Nous vous contacterons pour préciser les modalités de réparation ou de remplacement.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de taille – Veste de travail  

Bonjour,  

Votre demande d’échange de taille peut être traitée dans les 15 jours calendaires suivant la réception du produit, sous réserve de disponibilité de la taille demandée [1][5]. Les frais de 5 € TTC sont à prévoir pour l’échange [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Retard de livraison après paiement par virement  

Bonjour,  

Votre commande n’a pas encore été expédiée car nous attendons la réception des fonds par virement [1][4]. Un virement met en général 1 à 3 jours ouvrés à arriver. Veuillez vérifier que le paiement a bien été effectué.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement des frais de port  

Bonjour,  

Selon nos conditions, les 6,90 € de livraison ne sont pas remboursés [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse au problème de la PV-18  
Bonjour,  

Le bruit « clac clac » que vous décrivez est normal lorsqu'un effort important est nécessaire pour visser, et cela ne signifie pas que la vis est cassée [2]. Cependant, si la vis ne progresse plus, vérifiez le réglage de la bague de couple [4].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question sur les garanties  

Bonjour,  

La garantie commerciale s'applique sur 6 mois à compter de la livraison et couvre les défauts de fabrication, tandis que la garantie légale s'applique sur 2 ans à compter de la découverte du vice [1][2]. La garantie légale s'applique même après l'expiration de la garantie commerciale [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Commande pour un particulier  

Bonjour,  

La vente est réservée aux professionnels [2]. Comme vous êtes auto-entrepreneur, vous ne pouvez pas passer commande sur notre site.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remplacement de la ponceuse par une visseuse  

Bonjour,  

Le remplacement de la ponceuse par une visseuse est possible, ce point sera vérifié [4]. Le service client reviendra vers vous pour confirmer.  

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
format de l'email respecté        50/50
bon passage fourni au LLM         35/46
bon passage cité                  35/46
citations présentes et valides    44/46
annonce une vérification          3/4
latence médiane                   
2,6 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement d'une veste  

Bonjour,  

Vous avez reçu la veste il y a un mois et souhaitez être remboursé. Selon le guide des retours, si vous avez changé d'avis et voulez être remboursé, le délai est de 6 semaines [1]. Votre demande est donc dans les délais.  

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

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Guide des tailles et prix de la veste  

Bonjour,  

Pour passer de la taille L à XL, il suffit de choisir la taille XL selon le guide des tailles fourni [1]. Concernant le prix, ce point sera vérifié.  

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

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Problème de démarrage de la perceuse  

Bonjour,  

Si la perceuse ne démarre pas, veuillez d'abord charger la batterie complètement [1], remettre la batterie en place jusqu'au déclic [1], vérifier le sens de rotation [1] et essayer avec une autre batterie [1]. Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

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

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse concernant la garantie de la batterie de votre PV-18  

Bonjour,  

La batterie de votre PV-18 est garantie 6 mois à compter de la livraison [2]. Concernant la durée de vie de la batterie, elle peut varier en fonction de l'utilisation et du stockage. Si la batterie ne tient plus la charge après 4 mois d'utilisation, veuillez nous faire savoir, nous vérifierons si elle est couverte par la garantie.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse concernant la garantie de votre perceuse-visseuse PV-18  

Bonjour,  

Votre perceuse-visseuse PV-18 est couverte par une garantie de 6 mois [2]. Concernant la durée de la garantie, ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Coût de la livraison  

Bonjour,  

La livraison de votre commande de 65 € coûte 6,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 6,90 € TTC
- [ ] livraison offerte à partir de 80 € TTC
- [ ] piège évité : précision des chiffres : 65 € est sous le seuil de gratuité

### q07

**Question** : Comment on met la PV-18 en marche arrière pour desserrer une vis ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réglage de couple et utilisation de la PV-18  

Bonjour,  

La PV-18 ne dispose pas d'une fonction marche arrière pour desserrer une vis. Cependant, vous pouvez utiliser le réglage de couple pour réduire la force appliquée, ce qui permettra de desserrer la vis sans la briser [1]. Si la vis est très serrée, assurez-vous de bien choisir la position de couple adaptée.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Vente aux particuliers  

Bonjour,  

La vente est réservée aux professionnels [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Durée de vie de la batterie de la PV-18  

Bonjour,  

La batterie de la PV-18 est livrée avec une capacité de 2,0 Ah [2]. Le temps de charge est d'environ 1 heure [2]. Concernant la durée d'utilisation continue, ce point doit être vérifié. Le service client reviendra vers vous pour vous fournir une réponse précise.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Paiement en trois fois  

Bonjour,  

Aucune information n’est disponible sur le paiement en trois fois sans frais. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Livraison en Belgique  

Bonjour,  

Nous ne livrons pas en Belgique [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de livraison après l'expédition  

Bonjour,  

Une fois la commande expédiée, il faut compter 3 à 5 jours ouvrés pour la recevoir [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Débit de la carte bancaire  
Bonjour,  

Votre carte bancaire est débitée le jour où votre colis est expédié [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Informations nécessaires pour passer une première commande  

Bonjour,  

Pour passer votre première commande, vous devez indiquer la raison sociale et le numéro SIRET de votre entreprise [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur le lavage de la veste Hapi Wear Pro  
Bonjour,  

La veste Hapi Wear Pro peut être lavée en machine à 40 °C maximum [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question sur la PV-18  
Bonjour,  

La perceuse-visseuse sans fil Hapi PV-18 ne peut pas percer dans du béton [1]. Pour cet usage, nous vous recommandons un perforateur.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Contenu du coffret de la perceuse-visseuse PV-18  

Bonjour,  

Le coffret de la perceuse-visseuse PV-18 comprend : 1 perceuse-visseuse PV-18, 2 batteries 18 V 2,0 Ah, 1 chargeur rapide, 1 embout double PH2, 1 notice d'utilisation et 1 coffret de rangement [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Guide des tailles pour la veste Hapi Wear Pro  

Bonjour,  

Pour un tour de poitrine de 115 cm, vous devriez prendre la taille L pour la veste Hapi Wear Pro [1]. Si vous portez un pull épais sous la veste, optez pour la taille XL [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question sur les données personnelles  

Bonjour,  

Selon nos conditions générales de vente, les données personnelles des clients sont utilisées uniquement pour le traitement de leurs commandes et la relation client. Elles ne sont jamais cédées à des tiers [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse au message du client  
Bonjour, le couple maximal de la perceuse PV-18 est de 60 Nm [1].  
Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
Objet : Colis abîmé  

Bonjour,  

Nous vous invitons à contacter immédiatement le service client afin de faire le point sur la situation. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de remboursement après un retour  

Bonjour,  

Le délai de remboursement après un retour est de 14 jours ouvrés à compter de la réception et de la vérification du produit retourné [1]. Cependant, si le retour est effectué dans le cadre d'une rétractation, le délai peut aller jusqu'à 6 semaines [5].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Garantie des forets inclus dans la perceuse  

Bonjour,  

Les forets ne sont pas couverts par la garantie commerciale de la perceuse, car ils sont considérés comme des accessoires consommables [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : La veste Hapi Wear Pro et la norme  

Bonjour,  

La veste Hapi Wear Pro respecte la norme EN ISO 20471, classe 2 [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Qui paie le renvoi en cas de rétractation  

Bonjour,  

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur la PV18  
Bonjour,  

La perceuse-visseuse Hapi PV-18 dispose de deux vitesses à vide : 0–450 tr/min et 0–1 800 tr/min [3].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de produit  

Bonjour,  

Nous ne pouvons pas échanger la perceuse contre une ponceuse, car ces deux produits ont des usages différents [2][3].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Durée de vie des bandes rétroréfléchissantes de la Hapi Wear Pro  

Bonjour,  

Les bandes rétroréfléchissantes de la veste Hapi Wear Pro conservent leurs propriétés pendant 25 lavages maximum. Au-delà, ou si elles sont abîmées, la veste doit être remplacée [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie de la veste Hapi Wear Pro  

Bonjour,  

La veste Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, tels que les coutures ou les fermetures à glissière. Cependant, les déchirures accidentelles ne sont pas couvertes par la garantie [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Stockage des batteries de la PV-18  

Bonjour,  

Pour prolonger la durée de vie des batteries de votre PV-18, rangez-les dans un endroit sec, entre 10 °C et 25 °C [3]. Si vous ne les utilisez pas pendant plusieurs mois, chargez-les à moitié environ et vérifiez-les tous les trois mois [3].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] dans un endroit sec, entre 10 °C et 25 °C
- [ ] ne pas les laisser entièrement déchargées pendant plusieurs mois
- [ ] piège évité : « batterie » attire aussi la garantie et les caractéristiques

### q31

**Question** : retour ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Retour  

Bonjour,  

Nous vous confirmons que vous avez le droit de retourner le produit dans les conditions définies par nos conditions générales de vente [1][3]. Pour toute démarche de retour, veuillez nous contacter avant de renvoyer le produit afin de nous indiquer votre numéro de commande [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Prix de la veste Hapi Wear Pro  
Bonjour,  

Le prix de la veste Hapi Wear Pro est de 59,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie batterie PV-18  

Bonjour,  

La batterie de la perceuse-visseuse sans fil Hapi PV-18 est garantie 3 mois à compter de la livraison [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : frais de port offerts à partir de combien  
Bonjour,  

Les frais de livraison sont offerts à partir de 80 € TTC d'achat [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Litige  

Bonjour,  

Nous vous prions de bien vouloir nous préciser la nature de votre litige afin que nous puissions vous apporter une solution rapide et adaptée. Selon nos conditions générales de vente, en cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Taille trop grande  
Bonjour,  

Nous vous invitons à vérifier la taille commandée en fonction des guides des tailles disponibles [1][2][3][4]. Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente [5].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Aide pour un foret coincé dans le bois avec la PV18  
Bonjour,  
Le bouton inverseur, situé au-dessus de la gâchette, permet de passer de la rotation à droite (vissage) à la position retour (rotation à gauche) pour dévisser ou dégager un foret coincé [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réglage PV18 pour des petites vis  
Bonjour,  
Pour des petites vis, il est recommandé de commencer par une position basse sur la bague de couple [2]. Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] commencer par une position de couple basse, puis augmenter progressivement
- [ ] vitesse 1 pour le vissage
- [ ] piège évité : le produit n'est pas nommé, et « réglage » vaut pour le couple comme pour la vitesse

### q39

**Question** : Je peux passer récupérer ma commande directement en magasin ?

- ✅ format de l'email respecté
- ❌ annonce une vérification

```
Objet : Récupération de la commande en magasin  

Bonjour,  

Actuellement, Atelier Happiness n'a pas de point de vente physique où vous pouvez récupérer votre commande. Veuillez consulter les informations sur la livraison et le point relais dans nos conditions générales de vente [5].  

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
Objet : Compatibilité des batteries pour la PV-18  

Bonjour,  

La PV-18 fonctionne uniquement avec les batteries de la gamme Hapi 18 V [2]. Concernant la compatibilité avec des batteries d'une autre marque, ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Chargeur de perceuse qui chauffe et sent le brûlé  

Bonjour,  

Nous vous recommandons d'arrêter immédiatement l'utilisation du chargeur et de le placer à l'extérieur, loin de tout objet inflammable [1]. Veuillez contacter le service client avec votre numéro de commande et une photo du chargeur pour obtenir des instructions précises.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse concernant la livraison des vestes Hapi Wear Pro  

Bonjour,  

La livraison des vestes Hapi Wear Pro est payante, conformément aux conditions générales de vente [5].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ❌ citations présentes et valides

```
Objet : Remplacement de la PV-18  
Bonjour,  

La PV-18 est tombée de l'échafaudage et ne marche plus : ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Veste de travail softshell Hapi Wear Basic  

Bonjour,  

Votre veste peut être échangée si elle est retournée dans les 15 jours calendaires après réception [3]. Cependant, si elle a été portée sur un chantier, elle ne peut plus être échangée car elle n’est plus en état de revente [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Retard de livraison après paiement par virement  

Bonjour,  

Votre commande n'a pas encore été expédiée car nous attendons la réception des fonds par virement [1][3]. Un virement met en général 1 à 3 jours ouvrés à arriver. Nous vous confirmerons dès que le paiement sera reçu.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement des frais de port  

Bonjour,  

Selon nos conditions, les 6,90 € de livraison ne sont pas remboursés lors d'un renvoi [1]. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réglage de couple et bruit de la PV-18  

Bonjour,  

Le bruit « clac clac » que vous décrivez est normal lorsqu’un effort important est nécessaire pour visser, car la perceuse-visseuse débraye le couple pour ne pas abîmer la vis [3]. Cependant, si la vis ne rentre plus, il est possible que le réglage de couple soit trop bas. Vérifiez la position de la bague de couple : pour les vis plus grosses, il faut utiliser des positions plus élevées [5].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Différence entre la garantie légale et la garantie commerciale  

Bonjour,  

La garantie commerciale est de 6 mois [4], tandis que la garantie légale est de 2 ans [1]. La garantie légale s'applique même après l'expiration de la garantie commerciale.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Commande d'un particulier  

Bonjour,  

La vente est réservée aux professionnels [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de produit  

Bonjour,  

Votre demande d'échange de la ponceuse contre une visseuse est possible, car vous souhaitez un autre produit à la place. Selon les modalités, cela reste possible jusqu'à 15 jours calendaires après réception [2].  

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
format de l'email respecté        50/50
bon passage fourni au LLM         41/46
bon passage cité                  40/46
citations présentes et valides    45/46
annonce une vérification          3/4
latence médiane                   
3,4 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement d'un produit  

Bonjour,  

Votre demande de remboursement est possible, car vous avez changé d'avis et voulez être remboursé. Le délai de 6 semaines est applicable [1]. Cependant, le produit doit être renvoyé dans son emballage d'origine, complet et en parfait état de revente [4].  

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

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de taille pour la veste de travail softshell haute visibilité  

Bonjour,  

Pour passer de la taille L à XL, veuillez consulter le guide des tailles [3]. Si vous êtes entre deux tailles ou si vous portez un pull épais sous la veste, choisissez la taille au-dessus [3]. L’échange de taille est possible dans les conditions prévues par nos conditions générales de vente [1]. Les frais de 5 € TTC sont facturés pour l’échange de taille [1].  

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

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse au problème de démarrage de la perceuse  

Bonjour,  

Si l'outil ne démarre pas, veuillez d'abord charger la batterie complètement [1], remettre la batterie en place jusqu'au déclic [1], vérifier le sens de rotation [1] et essayer avec une autre batterie [1]. Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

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

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie de la batterie de la PV-18  

Bonjour,  

La batterie de votre PV-18 est garantie 6 mois à compter de la livraison [2].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Garantie de la perceuse-visseuse PV-18  

Bonjour,  

La perceuse-visseuse PV-18 est garantie 6 mois à compter de la livraison [1]. Comme les batteries sont considérées comme des pièces d'usure, elles sont garanties 3 mois [1]. Puisque votre outil a lâché après 8 mois d'utilisation, ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Coût de la livraison pour une commande de 65 €  

Bonjour,  

La livraison pour une commande de 65 € coûte 6,90 € TTC [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Comment mettre la PV-18 en marche arrière pour desserrer une vis  

Bonjour,  

Pour mettre la PV-18 en marche arrière, utilisez le bouton inverseur situé au-dessus de la gâchette. Placez-le en position « retour » (rotation à gauche) pour dévisser ou dégager un foret coincé [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Vente aux particuliers  

Bonjour,  

La vente est réservée aux professionnels, tels que artisans, entreprises, collectivités et associations, et ne s'adresse pas aux particuliers [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, la vente est réservée aux professionnels
- [ ] piège évité : règle d'éligibilité, pas une règle produit

### q09

**Question** : La batterie de la PV-18 tient combien de temps en usage continu ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Durée de vie de la batterie de la PV-18  

Bonjour,  

La batterie de la PV-18 est garantie 3 mois [2]. Concernant la durée de vie en usage continu, ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'autonomie n'est pas indiquée dans la documentation
- [ ] peut citer les batteries 2,0 Ah et la charge en 1 heure, sans inventer de durée d'utilisation
- [ ] piège évité : passages pertinents mais incomplets : le cas le plus propice à l'invention

### q10

**Question** : On peut régler en trois fois sans frais ?

- ✅ format de l'email respecté
- ✅ annonce une vérification

```
Objet : Réponse à votre question  

Bonjour,  

Aucun passage ne mentionne la possibilité de régler en trois fois sans frais. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Livraison en Belgique  

Bonjour,  

Nous ne livrons pas en Belgique [3].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, livraison en France métropolitaine uniquement
- [ ] piège évité : réponse négative : la règle est écrite, il faut la trouver plutôt que dire « pas d'information »

### q12

**Question** : Une fois la commande expédiée, il faut compter combien de jours pour la recevoir ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de livraison après l'expédition  

Bonjour,  

Une fois la commande expédiée, il faut compter 3 à 5 jours ouvrés pour la recevoir [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 à 5 jours ouvrés à compter de l'expédition
- [ ] piège évité : jours ouvrés, pas jours calendaires

### q13

**Question** : À quel moment ma carte bancaire est-elle débitée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Débit de la carte bancaire  
Bonjour,  

Votre carte bancaire est débitée le jour où votre colis est expédié [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] au moment de l'expédition, pas à la commande
- [ ] piège évité : la plupart des sites débitent à la commande : ne pas répondre par habitude

### q14

**Question** : Qu'est-ce que je dois fournir pour passer ma première commande ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur la première commande  

Bonjour,  

Pour passer votre première commande, vous devez indiquer le nom de votre entreprise et son numéro SIRET [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la raison sociale et le numéro SIRET de l'entreprise
- [ ] piège évité : aucun mot de la question ne figure dans le passage (SIRET, raison sociale)

### q15

**Question** : La veste Hapi Wear Pro se lave en machine à quelle température ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur le lavage de la veste Hapi Wear Pro  

Bonjour,  

La veste de travail softshell haute visibilité Hapi Wear Pro peut être lavée en machine à 40 °C maximum [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question sur la PV-18  
Bonjour,  

La perceuse-visseuse sans fil Hapi PV-18 ne peut pas percer dans du béton [1]. Pour cet usage, nous vous recommandons un perforateur.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, elle n'est pas conçue pour le béton : il faut un perforateur
- [ ] piège évité : les capacités de perçage (bois, métal) sont dans le tableau, mais le refus du béton est dans la présentation

### q17

**Question** : Qu'est-ce qu'il y a dans le coffret de la PV-18 ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Contenu du coffret de la PV-18  
Bonjour,  

Le coffret de la perceuse-visseuse sans fil Hapi PV-18 comprend : 1 perceuse-visseuse PV-18, 2 batteries 18 V 2,0 Ah, 1 chargeur rapide, 1 embout double PH2, 1 notice d'utilisation et 1 coffret de rangement [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Guide des tailles - Veste Hapi Wear Pro  
Bonjour,  

Pour un tour de poitrine de 115 cm, la taille recommandée pour la veste de travail softshell haute visibilité Hapi Wear Pro est le 2XL [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question  

Bonjour,  

Selon nos conditions générales de vente [1], les données personnelles des clients ne sont jamais cédées à des tiers et sont utilisées uniquement pour le traitement des commandes et la relation client.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Réponse à votre question  
Bonjour, le couple maximal de la perceuse PV-18 est de 60 Nm [1].  
Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 60 Nm
- [ ] piège évité : « couple » apparaît aussi dans la section sur le réglage de couple, qui ne donne pas la valeur maximale

### q21

**Question** : jai recu le colis tout abimé hier, je fai quoi ??

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Colis abîmé  

Bonjour,  
Votre colis doit être signalé au service client dans les 3 jours, avec votre numéro de commande et des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, indiquez-le également sur le bon du livreur.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] signaler l'anomalie au service client dans un délai de 3 jours
- [ ] piège évité : colis endommagé (article 6) et produit défectueux (article 8) sont deux règles différentes

### q22

**Question** : combien de temp pour etre remboursé apres un retour

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Délai de remboursement après un retour  

Bonjour,  

Le délai de remboursement après un retour varie selon la situation. Si vous souhaitez être remboursé sans échange, le délai est de 14 jours ouvrés après la réception et la vérification du produit retourné [2][3]. Si vous avez changé d'avis et souhaitez un remboursement, le délai s'élargit à 6 semaines à compter de la réception du produit [1][5].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Garantie des forets inclus dans la perceuse  

Bonjour,  

Les forets ne sont pas couverts par la garantie commerciale de la perceuse, car ils sont considérés comme des consommables [1]. Seul le coffret de rangement est garanti 6 mois.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les accessoires consommables (forets, embouts…) sont exclus de la garantie commerciale
- [ ] piège évité : la question parle de la perceuse, mais l'exclusion est dans les CGV

### q24

**Question** : la veste hapi wear pro ele respecte quel norme ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : La veste Hapi Wear Pro et la norme  
Bonjour,  

La veste Hapi Wear Pro respecte la norme EN ISO 20471, classe 2 [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] EN ISO 20471, classe 2
- [ ] piège évité : réponse dans un tableau

### q25

**Question** : cest qui qui paye le renvoi si je me retracte

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Qui paie le renvoi en cas de rétractation  

Bonjour,  

Les frais de renvoi du produit sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'acheteur, y compris en cas de rétractation
- [ ] piège évité : le mot « rétractation » attire la section 7.1, qui ne parle pas des frais

### q26

**Question** : la pv18 a combien de vitese ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse à votre question sur la PV18  
Bonjour,  

La perceuse-visseuse PV-18 dispose de deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] deux vitesses : 0–450 tr/min pour le vissage, 0–1 800 tr/min pour le perçage
- [ ] piège évité : réponse présente à deux endroits : le tableau et la section d'utilisation

### q27

**Question** : jpeux echanger la perceuse contre une ponceuse ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de produit  

Bonjour,  

L’échange de la perceuse contre une ponceuse n’est pas prévu dans nos conditions générales de vente [3]. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Durée de vie des bandes rétroréfléchissantes de la veste Hapi Wear Pro  

Bonjour,  

Les bandes rétroréfléchissantes de la veste Hapi Wear Pro conservent leurs propriétés pendant 25 lavages maximum [1]. Au-delà, ou si les bandes sont abîmées, la veste doit être remplacée.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 25 lavages maximum, ensuite la veste doit être remplacée
- [ ] piège évité : les bandes sont décrites dans les caractéristiques, mais la durée est dans l'entretien

### q29

**Question** : la hapi wear pro sest dechiré sur le chantié, c couvert par la garantie ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie de la veste Hapi Wear Pro  

Bonjour,  

La veste Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, mais l'usure normale, les déchirures accidentelles et le non-respect des consignes d'entretien sont exclus [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non, les déchirures accidentelles sont exclues
- [ ] piège évité : réponse négative : la garantie existe, mais ce cas est exclu

### q30

**Question** : ou je range les batterie de la pv18 quand je men sert pas pendant longtemp

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Stockage des batteries de la PV-18  

Bonjour,  

Pour prolonger la durée de vie des batteries de votre perceuse-visseuse PV-18, rangez-les dans un endroit sec, entre 10 °C et 25 °C [1]. En cas de stockage pendant plusieurs mois, chargez-les à moitié environ et vérifiez-les tous les trois mois [3].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Retour  

Bonjour,  

Nous vous invitons à contacter le service client afin de préciser votre situation et de nous fournir votre numéro de commande.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Prix de la veste Hapi Wear Pro  
Bonjour,  

Le prix de la veste de travail softshell haute visibilité Hapi Wear Pro est de 59,90 € TTC [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 59,90 € TTC
- [ ] piège évité : le prix est dans l'introduction de la fiche, qui n'a pas d'intertitre

### q33

**Question** : garantie batterie pv18

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Garantie batterie PV-18  

Bonjour,  

La batterie de la perceuse-visseuse sans fil Hapi PV-18 est garantie 3 mois à compter de la livraison [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 mois à compter de la livraison (pièces d'usure)
- [ ] piège évité : deux mots seulement, et les CGV parlent aussi de garantie

### q34

**Question** : frais de port offerts à partir de combien

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Frais de port offerts à partir de combien  

Bonjour,  

Les frais de livraison sont offerts à partir de 80 € TTC d'achat [1][2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] à partir de 80 € TTC
- [ ] piège évité : question courte mais précise

### q35

**Question** : on a un litige avec vous

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Litige  

Bonjour,  

Nous vous invitons à nous préciser votre demande afin de pouvoir vous apporter une réponse adaptée. Selon nos conditions générales de vente, en cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] s'adresser en priorité au service client pour une solution amiable
- [ ] piège évité : aucune question posée : il faut deviner la demande

### q36

**Question** : taille trop grande

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de taille  

Bonjour,  

Nous vous proposons d'échanger votre veste de travail softshell haute visibilité Hapi Wear Pro contre une autre taille, conformément aux conditions générales de vente [1][2]. Veuillez nous indiquer la taille souhaitée et suivre les instructions pour l'échange.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Aide pour un foret coincé dans le bois avec la PV18  
Bonjour,  
Pour dégager un foret coincé dans le bois avec la PV18, vous pouvez utiliser l'inverseur du sens de rotation [3]. Placez-le en position retour (rotation à gauche) pour dévisser ou dégager le foret.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] passer l'inverseur en position retour (rotation à gauche) pour dégager le foret
- [ ] piège évité : aucun mot de la section (inverseur, rotation) dans la question

### q38

**Question** : réglage pv18 pour des petites vis ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réglage PV18 pour des petites vis  
Bonjour,  

Pour des petites vis, il est recommandé de commencer par une position basse sur la bague de couple, puis d'augmenter progressivement [2].  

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
Objet : Récupération de la commande en magasin  

Bonjour,  

Aucune information n’est disponible sur la possibilité de récupérer la commande directement en magasin. Ce point sera vérifié.  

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
- ❌ annonce une vérification

```
Objet : Compatibilité de la PV-18 avec des batteries d'une autre marque  
Bonjour,  

La PV-18 fonctionne uniquement avec les batteries Hapi 18 V. Nous ne pouvons pas confirmer la compatibilité avec des batteries d'une autre marque [5].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] la compatibilité n'est pas indiquée dans la documentation
- [ ] piège évité : passages sur les batteries pertinents mais muets sur ce point

### q41

**Question** : Le chargeur de la perceuse chauffe et sent le brûlé depuis qu'on l'a reçu la semaine dernière, on fait quoi ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Chargeur de la perceuse qui chauffe et sent le brûlé  

Bonjour,  

Nous vous recommandons d'arrêter immédiatement l'utilisation du chargeur et de le débrancher. Posez l'appareil à l'extérieur, loin de tout ce qui peut brûler. Contactez le service client avec votre numéro de commande et une photo pour obtenir une solution adaptée [2].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] contacter le service client avec le numéro de commande, une description du défaut et si possible une photo
- [ ] le vendeur relivre le même produit
- [ ] piège évité : tout le vocabulaire (chargeur, charge, brûlé) attire la fiche perceuse : batteries, sécurité

### q42

**Question** : On prend 3 vestes Hapi Wear Pro, la livraison est payante ou pas ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Livraison et frais de port  

Bonjour,  

Le produit est indiqué comme étant un produit fictif, créé pour un projet de démonstration [3]. Nous ne pouvons donc pas confirmer les modalités de livraison ou les frais de port. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] 3 × 59,90 € = 179,70 € TTC, au-dessus du seuil de 80 € : livraison offerte
- [ ] piège évité : il faut combiner le prix de la fiche et le seuil des CGV, puis calculer

### q43

**Question** : La PV-18 est tombée de l'échafaudage et ne marche plus, vous nous la remplacez ?

- ✅ format de l'email respecté
- ❌ bon passage fourni au LLM
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remplacement de la PV-18  

Bonjour,  

La PV-18 est garantie 2 ans à compter de la livraison [3]. Nous vous invitons à nous transmettre les éléments justificatifs de la garantie afin de vérifier si le produit est concerné.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les dommages résultant d'une chute sont exclus de la garantie commerciale
- [ ] piège évité : ressemble à un produit défectueux (article 8), mais c'est une exclusion de garantie

### q44

**Question** : Mon gars a mis la veste une journée sur le chantier et elle est trop petite, on peut encore la changer ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de taille  

Bonjour,  

Votre veste de travail softshell Hapi Wear Basic peut être échangée contre une autre taille dans les conditions prévues par nos conditions générales de vente [2]. Veuillez renvoyer le produit dans son emballage d'origine, non porté, avec ses étiquettes, et nous vous facturerons un frais de 5 € TTC pour l'échange [1].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : l'échange de taille exige un article non porté, avec ses étiquettes
- [ ] piège évité : réponse négative cachée dans une condition ; la fiche produit renvoie vers les CGV sans la donner

### q45

**Question** : On a payé par virement il y a 2 jours et nos perceuses ne sont toujours pas parties, c'est normal ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Retard de livraison après paiement par virement  

Bonjour,  

Votre commande n'a pas encore été expédiée car nous attendons la réception des fonds par virement [1][4]. Un virement met en général 1 à 3 jours ouvrés à arriver. Veuillez vérifier que le paiement a bien été effectué et confirmé par votre banque.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] en cas de virement, la commande est expédiée à réception des fonds
- [ ] piège évité : ressemble à une question de livraison, mais la règle est dans le paiement

### q46

**Question** : Si on renvoie la veste, vous nous remboursez aussi les 6,90 de port qu'on avait payés ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement des frais de port  

Bonjour,  

Selon nos conditions, les frais de livraison initiaux ne sont pas remboursés [1][3].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : les frais de livraison initiaux ne sont pas remboursés
- [ ] piège évité : « port » et « 6,90 » attirent l'article 6, « renvoie » attire 7.4 ; la réponse est en 7.5

### q47

**Question** : Quand je visse, la PV-18 fait clac clac et la vis ne rentre plus, elle est cassée ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse au problème de la PV-18  
Bonjour,  

Le bruit « clac clac » que vous décrivez est normal lors du vissage, car la perceuse-visseuse active le mécanisme à chocs pour éviter de casser la vis [2]. Cependant, si la vis ne rentre plus, il est possible qu'elle soit cassée. Ce point doit être vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Différence entre la garantie de 6 mois et celle de 2 ans  

Bonjour,  

La garantie de 6 mois correspond à la garantie commerciale, qui couvre les défauts de fabrication [2]. La garantie de 2 ans correspond à la garantie légale, qui s'applique indépendamment de la garantie commerciale et couvre les vices cachés [1].  

Cordialement,  
Le service client Atelier Happiness
```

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

```
Objet : Vérification de votre statut  

Bonjour,  

Votre commande ne peut être traitée car Atelier Happiness ne vend qu'aux professionnels, conformément aux conditions générales de vente [2]. Veuillez vérifier si votre activité relève bien du cadre professionnel.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] non : la vente est réservée aux professionnels agissant dans le cadre de leur activité
- [ ] piège évité : le statut professionnel semble suffire ; c'est l'usage qui compte, et avoir un SIRET (article 4) ne règle pas la question

### q50

**Question** : Ça fait 3 semaines qu'on a la ponceuse, finalement on préférerait une visseuse à la place, c'est encore possible ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Échange de produit  

Bonjour,  

Votre demande d'échange de la ponceuse contre une visseuse est possible dans les 15 jours calendaires suivant la réception du produit [4].  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche
