Pourquoi une interface Animal plutôt qu’une classe abstraite directement ?
Réponse: Une intérface definit un contrat commun que plusieurs classes peuvent implementer meme si elles n'ont pas le meme parent elle permet une plus grande flexibilité et aide au polymorphisme

Pourquoi une classe abstraite AnimalDomestique ?
Réponse : Pour réutiliser du code commun et éviter de réécrirer les mêmes méthodes dans chaque animal.

Qu’est-ce qu’une méthode abstraite ? Pourquoi faireDuBruit() est abstraite ?
Réponse: Une méthode abstraite n’a pas d’implémentation et oblige les classes filles à la définir.
aireDuBruit() dépend du type d’animal,
manger() et dormir() ont le même comportement pour tous donc implémentées.

Peut-on faire new AnimalDomestique() ? Pourquoi ?
Réponses : non, car AnimalDomestique est abstrait elle contient une méthode abstraite, donc on peut pas.

Pour utiliser List<Animal>
Réponse : 
Pour stocker tous les animaux ensemnle
Pour utiliser le polymorphisme
Pour appeler les mêmes méthodes sans se soucier du type exact