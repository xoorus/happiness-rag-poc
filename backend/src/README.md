## Approche
Faire deux recherches dans la DB vectorielle :
- une avec la question "raw" de l'utilisateur
- une avec la question reformulée par le LLM, pour la standardiser et la préciser

On fusionne ensuite les deux listes de résultats avec un RRF : un passage qui ressort dans les deux recherches remonte en tête.

## Pourquoi
En testant mon RAG, je me suis rendu compte que quand le client parle d'un produit, la recherche ramène la fiche produit, même quand la réponse est dans les CGV.
Le sujet de la question (la perceuse) prend le dessus sur ce que le client demande vraiment (produit défectueux, garantie...).

Exemple d'une question dont la réponse est dans la fiche produit, bien traitée :
Q : La batterie de notre PV-18 ne tient plus la charge au bout de 4 mois, c'est garanti ?
Top résultats OK :
1. 0.452  fiche-perceuse-visseuse-pv18 > Garantie ◀
2. 0.481  fiche-perceuse-visseuse-pv18 > Batteries et charge
3. 0.572  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
4. 0.591  fiche-perceuse-visseuse-pv18 > Contenu du coffret
5. 0.608  fiche-perceuse-visseuse-pv18 > Consignes de sécurité

Exemple d'une question dont la réponse est dans les CGV :
Q : La perceuse livrée hier ne démarre pas du tout. Vous faites quoi ?
Attendu : cgv > Article 8 – Produit défectueux (seulement 9e)
Top résultats dans les choux :
1. 0.644  fiche-perceuse-visseuse-pv18 > Présentation
2. 0.655  fiche-perceuse-visseuse-pv18 > Contenu du coffret
3. 0.663  fiche-perceuse-visseuse-pv18 > Consignes de sécurité
4. 0.680  fiche-perceuse-visseuse-pv18 > Caractéristiques techniques
5. 0.684  fiche-perceuse-visseuse-pv18 > Utilisation > Inverseur du sens de rotation

La recherche voit "perceuse" et ressort toute la doc de la perceuse. Elle ne voit pas que le client parle d'un produit défectueux.
L'idée, c'est que le LLM reformule avec les mots des CGV ("produit défectueux à la livraison") pour aller chercher le bon article.
On garde quand même la question d'origine, au cas où le LLM reformulerait mal.

## Résultats
Avant : Recall@5 = 5/8 (62 %), ratées q01, q03, q05
Après : TODO