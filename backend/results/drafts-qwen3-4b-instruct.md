- Commit : feat: fetching metrics with qwen3:8b model (5ae44d9)
- Date : 2026-12-23 18:02:06
- Questions : questions.yaml

## baseline

```
══════════ Brouillons ══════════
format de l'email respecté        50/50
bon passage fourni au LLM         39/46
bon passage cité                  37/46
citations présentes et valides    42/46
annonce une vérification          4/4
latence médiane                   
1,1 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement de votre veste  

Bonjour,  
Vous avez changé d'avis et souhaitez être remboursé pour une veste reçue il y a un mois. Un remboursement est possible jusqu'à 6 semaines après réception [1]. Ce point sera vérifié.  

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
Objet : Échange de taille pour votre veste Hapi Wear Pro  

Bonjour,  
Un échange de taille est possible dans les conditions prévues par nos conditions générales de vente [3]. Si la taille reçue ne vous convient pas, vous pouvez demander un échange dans les 15 jours [4]. L’échange est soumis à la disponibilité de la taille demandée ; à défaut, le produit est remboursé [3]. Un frais de 5 € TTC est facturé pour l’échange de taille [3].  

Ce point sera vérifié.  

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
Objet : Dépannage : perceuse ne démarre pas  

Bonjour,  
Pour une perceuse qui ne démarre pas, commencez par charger la batterie complètement [1]. Remettez-la ensuite en place jusqu'au déclic [1]. Vérifiez aussi le sens de rotation : si le bouton est au milieu, la gâchette est bloquée [1]. Si le problème persiste, essayez une autre batterie [1]. Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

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
Objet : Garantie de la batterie PV-18  

Bonjour,  
La garantie des batteries de la perceuse-visseuse PV-18 est de 3 mois à compter de la livraison [2]. Comme la durée de 4 mois dépasse cette période, la garantie ne s'applique pas dans ce cas. Ce point sera vérifié.  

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
Objet : Garantie de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
Votre perceuse-visseuse Hapi PV-18 est garantie 6 mois à compter de la livraison [1]. Comme l'outil a été utilisé pendant 8 mois, la garantie est expirée. Ce point doit être vérifié et le service client reviendra vers vous.  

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
Pour une commande de 65 €, le coût de la livraison s'élève à 6,90 € TTC, car le transport est offert à partir de 80 € TTC d'achat [1][2].  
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
Objet : Utilisation de la perceuse-visseuse Hapi PV-18  

Bonjour,  
Pour mettre la PV-18 en marche arrière (pour dévisser), utilisez le bouton inverseur situé au-dessus de la gâchette, qui permet de passer de la rotation à droite (vissage) à la rotation à gauche (dévisser) [1].  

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
Le site d'Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels tels que artisans, entreprises, collectivités ou associations agissant dans le cadre de leur activité [1]. Ainsi, vous ne pouvez pas acheter chez nous en tant que particulier.  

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

Le temps de fonctionnement de la batterie de la PV-18 dépend de l'usage et de la charge initiale, ce qui n'est pas précisé dans les conditions de vente. Ce point doit être vérifié.  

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
Aucune information sur le paiement en trois fois n'est fournie dans les documents. Ce point doit être vérifié.  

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

Nous ne livrons pas en Belgique. Notre livraison est limitée à la France métropolitaine [1][2].  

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
Objet : Durée de livraison de votre colis  

Bonjour,  
Comptez 3 à 5 jours ouvrés après l'envoi pour recevoir votre colis [1].  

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
Objet : Date du débit de votre carte bancaire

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
Objet : Informations pour votre première commande

Bonjour,  
Pour passer votre première commande, il faut indiquer la raison sociale et le numéro SIRET de votre entreprise [2].  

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
Objet : Température de lavage pour la veste Hapi Wear Pro

Bonjour,  
La veste Hapi Wear Pro peut être lavée en machine à un maximum de 40 °C [1].  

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
Objet : Réponse sur la capacité de la PV-18 à percer du béton  

Bonjour,  
Non, la PV-18 ne peut pas percer du béton [1]. Elle est conçue pour les travaux de bricolage courants comme le perçage dans le bois, le métal et le plastique, mais n'est pas adaptée au béton [1][2]. Pour percer du béton, il faut utiliser un outil comme un perforateur ou une perceuse à percussion [3].  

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
Objet : Conseil sur la taille pour la Hapi Wear Pro  

Bonjour,  
Avec un tour de poitrine de 115 cm, vous tombez dans la plage de la taille L (104–112 cm) ou XL (112–120 cm) [1]. Puisque 115 cm est supérieur à 112 cm, la taille recommandée est donc XL [1].  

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
Objet : Confidentialité des données personnelles

Bonjour,  
Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers [1].  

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
Objet : Couple maximal de la perceuse PV-18  

Bonjour,  
Le couple maximal de la perceuse-visseuse sans fil Hapi PV-18 est de 60 Nm [1].  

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
Objet : Votre colis abîmé – procédure à suivre

Bonjour,  
Comme votre colis est arrivé abîmé, veuillez prévenir le service client dans les 3 jours, en fournissant votre numéro de commande et des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, n’hésitez pas à l’indiquer sur le bon du livreur [1].  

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
Objet : Délai de remboursement après retour  

Bonjour,  
Le remboursement est effectué dans un délai de 14 jours après vérification du produit retourné [2][3]. Ce délai commence à compter à partir de la réception du produit par Atelier Happiness. Le remboursement est effectué par le même moyen de paiement que celui utilisé lors de la commande [2][3]. Les frais de livraison initiaux ne sont pas remboursés [2][3].  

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
Objet : Réponse sur la garantie de la perceuse  

Bonjour,  
Non, les forets ne sont pas compris dans la garantie de la perceuse, car ils sont des accessoires consommables et sont exclus de la garantie commerciale [3].  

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
Objet : Norme de la veste Hapi Wear Pro  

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
Objet : Frais de renvoi en cas de rétractation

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
Objet : Nombre de vitesses de la perceuse-visseuse Hapi PV-18  

Bonjour,  
La perceuse-visseuse Hapi PV-18 propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [5].  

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
Objet : Échange de perceuse contre ponceuse  

Bonjour,  
Le service client ne peut pas effectuer un échange entre une perceuse et une ponceuse, car ces outils ne sont pas interchangeables selon les informations disponibles [1][4][5]. Ce point doit être vérifié.  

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
Objet : Durée de vie des bandes rétroréfléchissantes  

Bonjour,  
La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum [1]. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée.  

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
Objet : Garantie veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, notamment les coutures ou les fermetures à glissière. Toutefois, les déchirures accidentelles sont exclues de la garantie [1]. Comme votre veste a été déchirée sur le chantier, cette situation relève de l'usure accidentelle et n'est pas couverte par la garantie.  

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
Objet : Stockage des batteries PV-18  

Bonjour,  
Pour un stockage prolongé, rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Chargez-les à moitié environ et vérifiez-les tous les trois mois [4].  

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
Objet : Retour de produit  

Bonjour,  

Ce point sera vérifié. Le service client reviendra vers vous pour vous aider à procéder à votre retour.  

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
La garantie de la batterie de la perceuse-visseuse sans fil Hapi PV-18 Pro est de 6 mois [1]. Pour la PV-18, la garantie est de 3 mois [2]. Le service client reviendra vers vous pour préciser laquelle des deux modèles vous avez commandée.  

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
Objet : Frais de port

Bonjour,  
La livraison est gratuite à partir de 80 € TTC d'achat [1][2].  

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
- ❌ bon passage cité
- ❌ citations présentes et valides

```
Objet : Litige avec Atelier Happiness  

Bonjour,  
Un litige avec vous a été signalé. Ce point sera vérifié et vous sera rapidement répondu.  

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
Objet : Guide des tailles – Veste de travail softshell Hapi Wear Pro  

Bonjour,  
Si la taille reçue ne vous convient pas, vous pouvez demander un échange de taille dans les conditions prévues par nos conditions générales de vente [4]. Cependant, le service client vérifiera si une taille plus petite est disponible ou si un échange est possible dans votre cas.  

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
Objet : Instruction pour sortir un foret coincé dans le bois avec la PV-18  

Bonjour,  
Pour sortir un foret coincé dans le bois avec la perceuse-visseuse Hapi PV-18, utilisez le bouton inverseur situé au-dessus de la gâchette pour passer de la rotation à droite (vissage) à la rotation à gauche (dévissage) [3]. En position centrale, la gâchette est verrouillée [3].  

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
Objet : Réglage de la perceuse-visseuse Hapi PV-18 pour petites vis

Bonjour,  
Pour des petites vis, commencez par une position basse sur la bague de couple, puis augmentez progressivement [2]. La position perçage, repérée par un symbole de foret, débraye la limitation de couple [2]. Vous pouvez également utiliser la vitesse 2 (0–1 800 tr/min) pour le perçage de petit diamètre [3] ou [5].  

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
Objet : Récupération de commande en magasin  

Bonjour,  

Aucun passage ne précise la possibilité de récupérer une commande directement en magasin. Ce point doit être vérifié.  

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
Objet : Compatibility de la PV-18 avec des batteries d'autres marques

Bonjour,  
Les informations fournies ne permettent pas de déterminer la compatibilité de la PV-18 avec des batteries d'autres marques. Ce point doit être vérifié.  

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
Le fait que le chargeur de votre perceuse chauffe et sente l’odeur de brûlé est un signe de problème sérieux. Selon les instructions de dépannage, vous devez arrêter immédiatement l’utilisation de l’appareil, retirer la batterie ou débrancher le chargeur, et poser l’appareil à l’extérieur, loin de tout objet combustible [1]. Ce type de comportement peut indiquer une défaillance de la batterie ou du chargeur, et il est recommandé de contacter le service client avec votre numéro de commande et une photo de l’outil [1].  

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
- ❌ citations présentes et valides

```
Objet : Livraison des vestes Hapi Wear Pro  

Bonjour,  

La livraison est gratuite pour les commandes effectuées sur le site Atelier Happiness. Aucune information sur le coût de livraison n'est indiquée dans les documents fournis. Ce point sera vérifié.  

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
Objet : Remplacement de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
La demande de remplacement de votre perceuse-visseuse Hapi PV-18 en cas de panne ne peut être traitée sur la base des informations disponibles. Ce point doit être vérifié. Le service client reviendra vers vous pour vous proposer une solution adaptée.  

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
Objet : Échange de taille de veste Hapi Wear Pro  

Bonjour,  
L’échange de taille est possible dans les 15 jours suivant la réception, à condition que la veste soit non portée et dans son emballage d’origine [1]. Le produit doit être renvoyé avec ses étiquettes, et des frais de 5 € TTC sont appliqués [1]. L’échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [1].  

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
Objet : Réponse sur l'état de votre commande  

Bonjour,  
Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis [4]. Un virement met en général 1 à 3 jours ouvrés à arriver [1]. Comme votre paiement a été effectué il y a 2 jours, il est possible que la commande n'ait pas encore été expédiée, car nous ne pouvons pas lancer l'expédition avant réception des fonds [4]. Ce délai est normal dans ce cas.  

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
Objet : Remboursement des frais de livraison  

Bonjour,  
Les frais de livraison ne sont pas remboursés lors d’un retour [1][4]. Ainsi, si vous renvoyez la veste, les 6,90 € de livraison payés à la commande ne seront pas remboursés.  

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
Objet : Réponse concernant le bruit et l'arrêt de la perceuse-visseuse PV-18

Bonjour,  
Le bruit de claquement et l'arrêt de la vis ne signifient pas que l'outil est cassé : c'est le mécanisme d'embrayage qui s'active pour éviter de casser la vis [4]. Cette fonction est normale lorsque la limite de couple est atteinte. Il est possible que la bague de couple soit mal réglée. Vous pouvez la monter de deux ou trois positions pour adapter le couple à la vis [2].  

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
Objet : Différence entre les garanties  

Bonjour,  
La garantie commerciale de 6 mois couvre les défauts de fabrication et s'applique sur les produits, sauf pour les accessoires consommables [2]. Elle est indiquée dans les conditions générales de vente [2].  
La garantie légale des vices cachés, prévue par le Code civil, s'applique indépendamment de la garantie commerciale et dure 2 ans à compter de la découverte du défaut [1]. Elle s'applique même après l'expiration de la garantie commerciale [1].  
Pour la perceuse-visseuse Hapi PV-18 Pro, la garantie est de 2 ans à compter de la livraison, par exception [3]. Les batteries sont garanties 6 mois [3].  
Pour les batteries vendues séparément, la garantie est de 3 mois [4].  
La veste de travail Hapi Wear Basic est garantie 6 mois contre les défauts de fabrication [5].  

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
Objet : Commande pour un projet personnel  

Bonjour,  

Le site Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels [2]. Comme vous êtes auto-entrepreneur, votre situation ne correspond pas aux conditions de vente applicables sur le site. Ce point sera vérifié.  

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
Objet : Réponse à votre demande concernant la perceuse-visseuse  

Bonjour,  
La ponceuse Hapi PD-18 que vous avez reçue est une petite ponceuse triangulaire sans fil, conçue pour les angles, les moulures, les persiennes et les barreaux [4]. Elle ne peut pas être utilisée pour poncer des grandes surfaces comme une table ou un parquet [4].  
Concernant votre demande de changer de perceuse-visseuse, il n’est pas mentionné dans les informations fournies qu’un remplacement ou une autre perceuse-visseuse pourrait être proposé ou disponible. Ce point sera vérifié.  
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
bon passage cité                  34/46
citations présentes et valides    42/46
annonce une vérification          3/4
latence médiane                   
1,1 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement pour veste non utilisée

Bonjour,  
Comme vous avez changé d'avis et que vous ne souhaitez plus utiliser la veste, un remboursement est possible jusqu'à 6 semaines après la réception [1]. Ce point sera vérifié.  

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
Objet : Passage en taille XL pour votre veste Hapi Wear Pro  

Bonjour,  
Pour la veste Hapi Wear Pro, si votre tour de poitrine dépasse 112 cm, vous pouvez passer de la taille L à la taille XL [1]. Cependant, le coût de cette modification n’est pas indiqué dans les informations fournies. Ce point sera vérifié.  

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
Objet : Réponse à votre demande concernant la perceuse Hapi  

Bonjour,  
Pour que votre perceuse démarre, veuillez d'abord charger la batterie complètement [1], puis remettre la batterie en place jusqu'au déclic [1]. Vérifiez également que le bouton n'est pas au milieu, car cela bloque la gâchette [1]. Si le problème persiste, essayez avec une autre batterie [1].  
Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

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
Objet : Garantie de la batterie pour votre PV-18  

Bonjour,  
La garantie des batteries de la perceuse-visseuse Hapi PV-18 est de 3 mois à compter de la livraison [2]. Comme la durée de 4 mois dépasse cette période, la garantie ne s'applique pas dans ce cas [2]. Ce point sera vérifié.  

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
Objet : Garantie de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
La perceuse-visseuse Hapi PV-18 est garantie 6 mois conformément aux conditions générales de vente [2]. Comme votre outil a été utilisé pendant 8 mois, la garantie est expirée. Ce point sera vérifié et vous sera confirmé dans les plus brefs délais.  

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
Pour une commande de 65 €, le coût de la livraison s'élève à 6,90 € TTC, car le seuil de gratuité (80 € TTC) n'est pas atteint [2]. Ce point sera vérifié.  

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
Objet : Réponse sur l'utilisation de la PV-18  

Bonjour,  

La perceuse-visseuse Hapi PV-18 ne dispose pas de fonctionnement en marche arrière pour desserrer une vis. Elle ne permet pas de modifier le sens de rotation de l'outil pour desserrer une vis [3][2].  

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
Le site d'Atelier Happiness ne vend pas aux particuliers. La vente est réservée aux professionnels tels que artisans, entreprises, collectivités ou associations agissant dans le cadre de leur activité [1].  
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
La durée d’usage continu de la batterie de la PV-18 n’est pas précisée dans les informations fournies [2]. Ce point doit être vérifié.  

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
Objet : Réponse à votre demande de paiement en trois fois

Bonjour,  
La possibilité de régler en trois fois sans frais n'est pas mentionnée dans nos conditions de vente. Ce point doit être vérifié.  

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

Nous ne livrons pas en Belgique. Notre livraison est limitée à la France métropolitaine [2].  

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
Objet : Durée de livraison après expédition  

Bonjour,  
Comptez 3 à 5 jours ouvrés après l'envoi pour recevoir votre colis [1]. Les samedis, dimanches et jours fériés ne sont pas comptés.  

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
Objet : Date du débit de votre carte bancaire  

Bonjour,  
Le paiement par carte bancaire est débité le jour de l'expédition du colis [1].  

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
Objet : Informations pour votre première commande

Bonjour,  
Pour passer votre première commande, vous devez fournir le nom de votre entreprise et son numéro SIRET [2].  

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
Objet : Température de lavage pour la veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro peut être lavée en machine à un maximum de 40 °C [1].  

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
Objet : Réponse sur la capacité de la PV-18 à percer du béton  

Bonjour,  
Non, la PV-18 ne peut pas percer du béton [1]. Pour cet usage, il faut choisir un perforateur.  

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
Le coffret de la perceuse-visseuse sans fil Hapi PV-18 contient :  
- 1 perceuse-visseuse PV-18  
- 2 batteries 18 V 2,0 Ah  
- 1 chargeur rapide  
- 1 embout double PH2  
- 1 notice d'utilisation  
- 1 coffret de rangement [1].  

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
Objet : Conseil sur la taille pour la Hapi Wear Pro  

Bonjour,  
Avec un tour de poitrine de 115 cm, vous tombez dans la plage de la taille L (104–112 cm) ou XL (112–120 cm) [1]. Puisque 115 cm est supérieur à 112 cm, la taille recommandée est donc XL [1].  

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
Objet : Confidentialité des données

Bonjour,  
Les données personnelles de l'acheteur sont utilisées uniquement pour le traitement de ses commandes et la relation client. Elles ne sont jamais cédées à des tiers [1].  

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
Objet : Couple maximal de la perceuse PV-18  

Bonjour,  
Le couple maximal de la perceuse-visseuse sans fil Hapi PV-18 est de 60 Nm [1].  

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
Objet : Réception abimée du colis  

Bonjour,  
Vous avez reçu un colis abîmé. Le service client va vérifier la situation et vous contacter pour vous proposer une solution adaptée. Ce point sera vérifié.  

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
Objet : Délai de remboursement après retour  

Bonjour,  
Le remboursement est effectué dans un délai de 14 jours après réception et vérification du produit retourné [1]. Cependant, le délai de rétractation pour être remboursé est de 6 semaines à compter de la réception du produit [5]. Ce point sera vérifié selon le motif du retour.  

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
Objet : Garantie des forets pour la perceuse  

Bonjour,  
Non, les forets ne sont pas compris dans la garantie de la perceuse, car ils s'agit de pièces d'usure et sont exclus de la garantie commerciale [2]. Ce point sera vérifié.  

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
Objet : Norme de la veste Hapi Wear Pro  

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
Objet : Frais de renvoi en cas de rétractation

Bonjour,  
Les frais de renvoi sont à la charge de l'acheteur, quel que soit le motif du retour, y compris en cas de rétractation [1].  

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
Objet : Nombre de vitesses de la perceuse-visseuse PV-18  

Bonjour,  
La perceuse-visseuse PV-18 possède deux vitesses à vide : 0–450 tr/min et 0–1 800 tr/min [3].  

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
Objet : Échange de perceuse contre ponceuse  

Bonjour,  
Il n'est pas possible d'échanger une perceuse contre une ponceuse, car ces outils ont des fonctions et des usages distincts [1][2][3]. La perceuse est conçue pour percer du bois, du métal ou du béton, tandis que la ponceuse est destinée au ponçage de surfaces comme les angles, les moulures ou les barreaux [1]. Aucun échange n'est prévu entre ces deux types d'outils. Ce point sera vérifié.  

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
Objet : Durée de vie des bandes rétroréfléchissantes  

Bonjour,  
La veste Hapi Wear Pro conserve ses propriétés de haute visibilité pendant 25 lavages maximum. Au-delà, ou si les bandes sont abîmées, elle doit être remplacée [1].  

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
Objet : Garantie veste Hapi Wear Pro  

Bonjour,  
La déchirure sur le chanterre de la veste Hapi Wear Pro est couverte par la garantie, car elle s'agit d'un défaut de fabrication [1].  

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
Objet : Stockage des batteries PV-18  

Bonjour,  
Pour un stockage prolongé, rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C, et chargez-les à moitié environ [3]. Vérifiez-les tous les trois mois [3].  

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
Objet : Retour de produit  

Bonjour,  

Votre demande de retour sera traitée selon les conditions générales de vente. Pour pouvoir valider votre demande, nous devons d'abord vérifier le motif de votre retour et le délai depuis la réception du produit. Ce point sera vérifié.  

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
La batterie de la perceuse-visseuse sans fil Hapi PV-18 Pro est garantie 6 mois à compter de la livraison [1]. Pour la PV-18, la garantie de la batterie est de 3 mois [4].  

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
Objet : Frais de port

Bonjour,  
La livraison est gratuite à partir de 80 € TTC d'achat [1][2].  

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
Objet : Litige avec Atelier Happiness  

Bonjour,  
En cas de litige, l'acheteur s'adresse en priorité au service client afin de rechercher une solution amiable [1]. Ce point sera vérifié et le service client reviendra vers vous pour vous proposer une solution.  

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
Objet : Guide des tailles pour les gants Hapi Grip C  

Bonjour,  
Pour les gants anti-coupure Hapi Grip C, il est recommandé de mesurer le tour de la paume sans le pouce. Si la taille reçue est trop grande, veuillez noter que les gants trop grands peuvent accrocher et compromettre la précision d'utilisation. En cas de doute, il est conseillé de choisir la taille la plus petite entre deux tailles [1].  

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
Objet : Réponse à votre demande concernant la PV-18  

Bonjour,  
Pour dévisser un foret coincé dans le bois avec la perceuse-visseuse Hapi PV-18, vous pouvez utiliser le bouton inverseur situé au-dessus de la gâchette pour passer de la rotation à droite (vissage) à la rotation à gauche (dévisser) [1].  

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
Objet : Réglage de la perceuse-visseuse Hapi PV-18 pour petites vis

Bonjour,  
Pour les petites vis, commencez par une position basse sur la bague de couple, puis augmentez progressivement [2]. La position perçage, repérée par un symbole de foret, débraye la limitation de couple [2].  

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
- ❌ annonce une vérification

```
Objet : Réponse à votre demande de récupération de commande

Bonjour,  

Le service client ne propose pas la possibilité de récupérer une commande directement en magasin. Cette option n'est pas mentionnée dans les conditions de vente ou dans les FAQ relatives à la livraison.  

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
Objet : Compatibility de la PV-18 avec des batteries d'autres marques

Bonjour,  
Les informations disponibles ne permettent pas de répondre à votre question sur la compatibilité de la PV-18 avec des batteries d'autres marques. Ce point doit être vérifié.  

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
Le fait que le chargeur de votre perceuse chauffe et sente le brûlé depuis sa réception soulève une situation de sécurité. Selon les consignes, si la batterie ou le chargeur chauffe, il est interdit de les utiliser [5]. Le chargeur doit être arrêté immédiatement, la batterie retirée et l’appareil placé à l’extérieur, loin de tout objet combustible [1]. Cependant, ce point doit être vérifié : le service client va examiner votre cas en lien avec votre numéro de commande et une photo de l’appareil, afin de valider la situation et les démarches à suivre.  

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
- ❌ citations présentes et valides

```
Objet : Livraison des vestes Hapi Wear Pro  

Bonjour,  

La livraison est gratuite pour les commandes effectuées sur Atelier Happiness. Aucune information sur un coût de livraison n'est indiquée dans les documents fournis. Ce point sera vérifié.  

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
Objet : Remplacement de la perceuse-visseuse Hapi PV-18  

Bonjour,  

La demande de remplacement de la perceuse-visseuse Hapi PV-18 ne peut être traitée sur la base des informations fournies. Ce point sera vérifié et le service client reviendra vers vous.  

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
Objet : Changement de veste Hapi Wear Basic  

Bonjour,  
Un échange est possible jusqu’à 15 jours calendaires à partir de la réception du produit [3]. Comme votre veste a été portée une journée sur le chantier, elle est trop petite, ce qui justifie un échange. Ce point sera vérifié dans les plus brefs délais.  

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
Objet : Réponse sur l'état de votre commande  

Bonjour,  
Si vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis [1]. Comme votre paiement a été effectué il y a deux jours, il est possible que le virement n'ait pas encore été reçu, ce qui expliquerait pourquoi votre commande n'est pas encore partie [3]. Cela est normal dans ce cas [1].  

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
Objet : Remboursement des frais de livraison  

Bonjour,  
Les frais de livraison ne sont pas remboursés lors d’un retour [1][4]. Ainsi, si vous renvoyez la veste, les 6,90 € de livraison payés à la commande ne seront pas remboursés.  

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
Objet : Réponse concernant le bruit et l'arrêt de la visseuse

Bonjour,  
Le bruit de claquement et l'arrêt de la vis ne signifient pas que l'outil est cassé : c'est le mécanisme de couple de la bague qui se débraye pour éviter d'abîmer la vis [3]. Il suffit de monter la bague de deux ou trois positions et de réessayer. Ce n'est pas une panne.  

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
Objet : Différence entre les garanties  

Bonjour,  
La garantie commerciale de 6 mois couvre les défauts de fabrication et s'applique aux produits conformément aux conditions générales de vente [4]. Elle est exclue pour les usures normales, les dommages dus à une chute ou à une utilisation non conforme, ainsi que pour les accessoires consommables [4].  

La garantie légale des vices cachés, prévue par le Code civil, s'applique indépendamment de la garantie commerciale et dure 2 ans à compter de la découverte du vice [1]. Elle s'applique même après l'expiration de la garantie commerciale [1].  

Pour certains produits comme la perceuse-visseuse Hapi PV-18 Pro, la garantie est de 2 ans à compter de la livraison, par exception [2]. Pour les batteries vendues séparément, la garantie est de 3 mois [3].  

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
Objet : Commande pour un projet personnel  

Bonjour,  

Le site Atelier Happiness ne vend pas aux particuliers et la vente est réservée aux professionnels [4]. Comme vous êtes auto-entrepreneur, vous ne pouvez pas passer une commande sur notre site.  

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
Objet : Réponse à votre demande de remplacement  

Bonjour,  
Concernant votre demande de remplacement de la ponceuse par une perceuse-visseuse, il est possible d'organiser un échange dans les 15 jours calendaires, comme indiqué dans notre guide [2]. Cependant, ce délai s'applique à un autre produit à la place, et il faut vérifier si une autre taille du même modèle ou un autre produit est disponible dans ce cas. Ce point sera vérifié.  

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
bon passage cité                  39/46
citations présentes et valides    44/46
annonce une vérification          4/4
latence médiane                   
1,5 s
```

### q01

**Question** : On a reçu une veste il y a un mois, finalement elle ne nous sert pas. On peut se faire rembourser ?

- ✅ format de l'email respecté
- ✅ bon passage fourni au LLM
- ✅ bon passage cité
- ✅ citations présentes et valides

```
Objet : Remboursement pour veste non utilisée  

Bonjour,  
Vous avez changé d'avis et souhaitez être remboursé pour une veste reçue il y a un mois. Un remboursement est possible jusqu'à 6 semaines après réception [1]. Le produit doit être renvoyé dans son emballage d'origine, complet et en parfait état de revente [2].  

Veuillez nous contacter pour confirmer votre demande de remboursement et nous fournir votre numéro de commande. Une fois le produit reçu, le remboursement sera effectué sous 14 jours sur le moyen de paiement utilisé [5].  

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
Objet : Échange de taille de veste Hapi Wear Pro  

Bonjour,  
L’échange de taille est possible dans les 15 jours suivant la réception, sous réserve de disponibilité de la taille XL [1][4]. Le produit doit être renvoyé dans son emballage d’origine, non porté, avec ses étiquettes [1]. Des frais de 5 € TTC sont appliqués pour l’échange de taille [1]. Ce point sera vérifié.  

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
Objet : Dépannage : perceuse ne démarre pas  

Bonjour,  
Pour une perceuse qui ne démarre pas, commencez par charger la batterie complètement [1]. Remettez-la ensuite en place jusqu'au déclic [1]. Vérifiez aussi le sens de rotation : si le bouton est au milieu, la gâchette est bloquée [1]. Si le problème persiste, essayez avec une autre batterie [1].  
Si l'outil ne réagit toujours pas, il est probablement en panne : contactez le service client [1].  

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
Objet : Garantie de la batterie pour votre PV-18  

Bonjour,  
La garantie des batteries de la perceuse-visseuse PV-18 est de 3 mois à compter de la livraison [2]. Comme la durée de 4 mois dépasse cette période, la garantie ne s'applique pas dans ce cas. Ce point sera vérifié.  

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
Objet : Garantie de votre perceuse-visseuse Hapi PV-18  

Bonjour,  
Votre perceuse-visseuse Hapi PV-18 est garantie 6 mois à compter de la livraison [1]. Comme l'outil a été utilisé pendant 8 mois, la garantie est expirée. Ce point sera vérifié et vous sera répondu dans les plus brefs délais.  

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
Pour une commande de 65 €, la livraison coûte 6,90 € TTC, car le seuil de gratuité (80 € TTC) n'est pas atteint [1][2].  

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
Objet : Utilisation de la perceuse-visseuse Hapi PV-18  

Bonjour,  
Pour mettre la PV-18 en marche arrière afin de desserrer une vis, utilisez le bouton inverseur situé au-dessus de la gâchette, qui permet de passer de la rotation à droite (vissage) à la rotation à gauche (dévisser). En position centrale, la gâchette est verrouillée [1].  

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
Le site d'Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels tels que artisans, entreprises, collectivités ou associations agissant dans le cadre de leur activité [1]. Ainsi, vous ne pouvez pas acheter chez nous en tant que particulier.  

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

Le temps de fonctionnement de la batterie de la PV-18 dépend de l'usage et de la charge initiale, ce qui n'est pas précisé dans les conditions de vente. Ce point doit être vérifié.  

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
Aucun renseignement sur le paiement en trois fois n'est fourni dans les documents. Ce point doit être vérifié.  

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
Nous ne livrons pas en Belgique. Notre livraison est limitée à la France métropolitaine [1][2].  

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
Objet : Durée de livraison de votre commande  

Bonjour,  
Comptez 3 à 5 jours ouvrés après l'envoi pour recevoir votre colis. Les samedis, dimanches et jours fériés ne sont pas comptés [1].  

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
Objet : Date du débit de votre carte bancaire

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
Objet : Informations pour votre première commande

Bonjour,  
Pour passer votre première commande, il faut fournir la raison sociale de votre entreprise et son numéro SIRET [1][2].  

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
Objet : Température de lavage pour la veste Hapi Wear Pro

Bonjour,  
La veste Hapi Wear Pro peut être lavée en machine à un maximum de 40 °C [1].  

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
Objet : Réponse sur la capacité de la PV-18 à percer du béton

Bonjour,  
Non, la PV-18 ne peut pas percer du béton [1]. Elle est conçue pour les travaux de bricolage courants sur du bois, du métal et du plastique, mais ne permet pas de perçage dans le béton [1]. Pour cet usage, il faut choisir un perforateur [1].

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
Objet : Conseil sur la taille pour la Hapi Wear Pro  

Bonjour,  
Avec un tour de poitrine de 115 cm, vous tombez dans la plage de la taille L (104–112 cm) ou XL (112–120 cm) pour la Hapi Wear Pro. Puisque 115 cm est au-dessus de 112 cm, la taille recommandée est XL [1].  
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
Objet : Confidentialité des données

Bonjour,  
Les données personnelles de l'acheteur ne sont jamais cédées à des tiers [1].  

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
Objet : Couple maximal de la perceuse PV-18  

Bonjour,  
Le couple maximal de la perceuse-visseuse sans fil Hapi PV-18 est de 60 Nm [1].  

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
Objet : Votre colis abîmé – procédure à suivre  

Bonjour,  
Comme votre colis est arrivé abîmé, vous devez prévenir le service client dans les 3 jours, en indiquant votre numéro de commande et en joignant des photos du carton et du produit [1]. Si le carton est ouvert ou écrasé, n’hésitez pas à le mentionner [1].  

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
Objet : Délai de remboursement après retour  

Bonjour,  
Le remboursement est effectué dans un délai de 14 jours après vérification du produit retourné [2][3]. Ce délai commence à compter à partir de la réception du produit par Atelier Happiness. Le remboursement est effectué par le même moyen de paiement que celui utilisé lors de la commande [2][3]. Les frais de livraison initiaux ne sont pas remboursés [2][3].  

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
Objet : Réponse sur la garantie de la perceuse

Bonjour,  
Non, les forets ne sont pas compris dans la garantie de la perceuse, car ils sont des accessoires consommables et sont exclus de la garantie commerciale [3].  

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
Objet : Norme de la veste Hapi Wear Pro  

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
Objet : Rétractation et frais de renvoi  

Bonjour,  
Les frais de renvoi sont à la charge de l'acheteur, y compris en cas de rétractation [1].  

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
Objet : Nombre de vitesses de la perceuse-visseuse Hapi PV-18  

Bonjour,  
La perceuse-visseuse Hapi PV-18 propose deux vitesses : la vitesse 1 (0–450 tr/min) pour le vissage et la vitesse 2 (0–1 800 tr/min) pour le perçage [2].  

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
Objet : Échange de perceuse contre ponceuse  

Bonjour,  
Le service client ne peut pas effectuer un échange entre une perceuse et une ponceuse, car ces outils ne sont pas interchangeables selon les informations disponibles [2][4][5]. Ce point doit être vérifié.  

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
Objet : Durée de vie des bandes rétroréfléchissantes  

Bonjour,  
La veste conserve ses propriétés de haute visibilité pendant 25 lavages maximum [1]. Si les bandes sont abîmées, elle doit être remplacée.  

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
Objet : Garantie veste Hapi Wear Pro  

Bonjour,  
La veste Hapi Wear Pro est garantie 6 mois contre les défauts de fabrication, comme les coutures ou les fermetures à glissière. Toutefois, les déchirures accidentelles sont exclues de la garantie [1]. Comme votre veste a été déchirée sur le chantere, cette usure ne relève pas de la garantie.  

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
Objet : Stockage des batteries PV-18  

Bonjour,  
Pour un stockage prolongé, rangez les batteries hors de l'outil, dans un endroit sec, entre 10 °C et 25 °C. Chargez-les à moitié environ et vérifiez-les tous les trois mois [3].  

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
Objet : Retour de produit  

Bonjour,  

Votre demande de retour sera traitée selon les conditions générales de vente. Pourriez-vous préciser le motif de votre retour (remboursement, échange ou autre taille) ? Ce point sera vérifié.  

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
La batterie de la perceuse-visseuse sans fil Hapi PV-18 Pro est garantie 6 mois [1]. Pour la PV-18, la garantie des batteries est de 3 mois [2]. Le service client reviendra vers vous pour préciser la nature de la demande concernant la garantie de la batterie de votre modèle.  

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
Objet : Frais de port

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
Objet : Réponse à votre litige

Bonjour,  
En cas de litige, vous êtes invité à contacter le service client afin de rechercher une solution amiable [1]. Ce point sera vérifié et le service client reviendra vers vous pour vous aider.  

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
Objet : Échange de taille pour votre veste de travail Hapi Wear Pro  

Bonjour,  
Si la taille reçue ne vous convient pas, un échange est possible dans les conditions prévues par nos conditions générales de vente [1]. Pour les vêtements de travail, l’échange de taille est autorisé dans un délai de 15 jours [2], à condition que l’article soit renvoyé dans son emballage d’origine, non porté, avec ses étiquettes [2]. Les frais de renvoi restent à votre charge, et un forfait de 5 € TTC est appliqué pour l’échange [2]. L’échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [2].  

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
Objet : Instruction pour sortir un foret coincé dans le bois avec la PV-18  

Bonjour,  
Pour sortir un foret coincé dans le bois avec la perceuse-visseuse Hapi PV-18, utilisez le bouton inverseur situé au-dessus de la gâchette pour passer de la rotation à droite (vissage) à la rotation à gauche (dévissage) [4]. Cela permet de dégager le foret coincé. En position centrale, la gâchette est verrouillée [4].  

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
Objet : Réglage de la perceuse-visseuse Hapi PV-18 pour petites vis

Bonjour,  
Pour les petites vis, il est recommandé de commencer par une position basse sur la bague de couple, puis d’augmenter progressivement [4]. La position perçage, repérée par un symbole de foret, débraye la limitation de couple [4].  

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
Objet : Récupération de commande en magasin  

Bonjour,  

Aucun des passages fournis ne mentionne la possibilité de récupérer une commande directement en magasin. Ce point doit être vérifié et le service client reviendra vers vous.  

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
Objet : Compatibility de la PV-18 avec des batteries d'autres marques

Bonjour,  
Les informations fournies ne permettent pas de déterminer la compatibilité de la PV-18 avec des batteries d'autres marques. Ce point doit être vérifié.  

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
Le fait que le chargeur de votre perceuse chauffe et sente l’odeur de brûlé est un signe de problème sérieux. Selon notre procédure, il est urgent de retirer la batterie ou de débrancher le chargeur, puis de poser l’appareil à l’extérieur, loin de tout objet combustible [1]. Cependant, comme ce cas concerne un chargeur et non pas une batterie, et que les passages ne précisent pas de traitement spécifique pour un chargeur qui chauffe, ce point doit être vérifié. Le service client reviendra vers vous pour vous guider.  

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
Objet : Livraison des vestes Hapi Wear Pro  

Bonjour,  

Le coût de la livraison n’est pas indiqué dans les informations fournies [1][2][3][4][5]. Ce point sera vérifié et le service client reviendra vers vous pour vous informer.  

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
Objet : Remplacement de la perceuse-visseuse Hapi PV-18  

Bonjour,  
La demande de remplacement de la perceuse-visseuse Hapi PV-18 en cas de panne ne figure pas dans les informations fournies. Ce point sera vérifié et le service client reviendra vers vous.  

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
Objet : Échange de taille de veste Hapi Wear Pro  

Bonjour,  
L’échange de taille est possible dans les 15 jours suivant la réception, à condition que la veste soit renvoyée dans son emballage d’origine, non portée, avec ses étiquettes [1]. Un frais de 5 € TTC est appliqué pour l’échange [1]. L’échange est réalisé sous réserve de disponibilité de la taille demandée ; à défaut, le produit est remboursé [1].  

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
Objet : Statut de votre commande par virement  

Bonjour,  
Comme vous avez payé par virement, nous attendons de recevoir l'argent avant d'envoyer le colis [1]. Un virement met généralement 1 à 3 jours ouvrés à arriver. Cela explique pourquoi votre commande n'est pas encore partie. Ce point sera vérifié.  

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
Objet : Remboursement des frais de livraison  

Bonjour,  
Les frais de livraison ne sont pas remboursés lors d’un retour [1][4]. Ainsi, si vous renvoyez la veste, les 6,90 € de livraison payés à la commande ne seront pas remboursés.  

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
- ❌ bon passage cité
- ✅ citations présentes et valides

```
Objet : Réponse concernant le bruit et l'arrêt de la perceuse-visseuse PV-18

Bonjour,  
Le bruit de claquement et l'arrêt de la vis ne signifient pas que l'outil est cassé : c'est le mécanisme d'embrayage qui s'active pour éviter d'abîmer la vis [4]. Cette fonction est normale lorsque la limite de couple est atteinte. Le bruit de cliquetis indique que l'embrayage se déclenche, ce qui empêche la vis de s'insérer davantage.  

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
Objet : Différence entre les garanties

Bonjour,  
La garantie commerciale de 6 mois couvre les défauts de fabrication des produits, sauf pour les accessoires consommables comme les forets, les lames ou les disques [2]. Cette garantie s'applique uniquement pendant les 6 premiers mois à compter de la livraison [2].  

La garantie légale des vices cachés, prévue par le Code civil, dure 2 ans à compter de la découverte du défaut [1]. Elle s'applique même après l'expiration de la garantie commerciale [1].  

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
Objet : Commande pour un projet personnel  

Bonjour,  

Le site Atelier Happiness ne vend pas aux particuliers et est réservé aux professionnels [2]. Comme vous êtes auto-entrepreneur, votre situation ne correspond pas aux conditions de vente applicables. Ce point sera vérifié.  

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
Objet : Retour de ponceuse pour visseuse  

Bonjour,  
Un échange est possible jusqu’à 15 jours calendaires à compter de la réception du produit [1]. Comme vous avez déjà passé 3 semaines avec la ponceuse, ce délai est dépassé. Ce point sera vérifié.  

Cordialement,  
Le service client Atelier Happiness
```

À cocher à la main :
- [ ] l'échange contre un autre produit n'est possible que sous 15 jours : délai dépassé
- [ ] la rétractation reste possible jusqu'à 6 semaines, puis une nouvelle commande
- [ ] piège évité : deux délais : échange expiré, rétractation encore ouverte ; les fiches des ponceuses et des visseuses attirent la recherche
