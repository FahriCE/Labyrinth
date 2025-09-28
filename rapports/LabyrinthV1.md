# Projet Labyrinthe

## Choix des design pattern 

### 1. Factory Pattern

Le Factory Pattern peut être utilisé pour créer des instances complexes, comme les tuiles (`Tile`) ou les objectifs (`Objective`).
Cela permet de centraliser la création d'objets et de rendre le code plus claire et plus facile à comprendre.

### 2. Observer Pattern

Le Observer Pattern pourrait être utilisé pour gérer les changements dans l'état du jeu. Par exemple, les joueurs ou l'interface
utilisateur peuvent observer les événements du jeu (comme un objectif atteint, ou un changement de joueur). Lorsque l'état 
change, les observateurs sont notifiés automatiquement.

### 3. Strategy Pattern

Le Strategy Pattern pourrait être utilisé pour gérer la rotation des tuiles. En fonction de la tuile, une stratégie 
différente de rotation pourrait être appliquée, rendant le code plus modulaire et facile à maintenir.

## Classes et énumérations

### Classe GameSetUp
La classe GameSetUp permet d'initialiser le jeu en configurant les joueurs, les objectifs, et le plateau. Elle intègre :

- Liste des joueurs (_playerList) : Instanciation de 4 joueurs qui recevront chacun une main d'objectifs.
- Liste des objectifs (_objectiveList) : Gérée par une classe dédiée pour stocker les objectifs disponibles.
- Tuiles du plateau (_tileList) : Créées et associées au labyrinthe.

```java
public GameSetUp() throws IOException, InterruptedException {
        _objectiveList = new ObjectiveList();

        _playerList =  new ArrayList<>();
        for (int i = 0; i < 4; i++)
            _playerList.add(new Player());
        setPlayerHand(_playerList);

        _tileList = new TileList(_objectiveList);
        new Labyrinth(new UI(), _tileList);
}
```
La méthode setPlayerHand distribue aléatoirement des objectifs aux joueurs.

```java
public void setPlayerHand(List<Player> players) {

  //Version 2 : Random targets

  // Distribution des noms des objectifs aux joueurs
  _objectiveList.setObjectivesNames(players);

  // Assignation de l'objectif initial à chaque joueur
  for (Player player : players) {
    if (!player.getObjectivesLeft().isEmpty()) {
      player.setCurrentObjective(player.getObjectivesLeft().removeFirst());
    }
  }
}
```

### Classe Player
La classe `Player` représente les joueurs et gère leurs interactions avec les objectifs.

- Listes d'objectifs :
  - _objectiveAlreadyTaken : Objectifs déjà réalisés.
  - _objectiveLeft : Objectifs restant à accomplir.
- Gestion de l'objectif courant :
  - Assigner : Avec setCurrentObjective.
  - Accéder : Avec getCurrentObjective.

```java
public void setCurrentObjective(Objective objective) {
    this._currentObjective = objective;
    _objectiveLeft.add(objective);
}
```

### Classe Tile et Objective
La classe `Tile` est essentielle pour le labyrinthe. Chaque tuile possède :
- Une forme : Droite, angle, ou en T.
- Une rotation : Permettant de modifier son orientation.
- Une position : Gérée par le plateau.

La classe `Objective` est aussi essentielle pour le labyrinthe pour le jeu. 

### Classe UI

La classe UI est la classe la plus importante car il s'agit de l'affichage du jeu.

### Classe TileList & ObjectiveList

On a créé d'autres classes en rapport avec la classe `Tile` et `Objective` afin d'optimiser les programmes.

### Enumération TileType et Type

On a créé deux énumérations pour les types des tuiles ainsi que les entités.

### Classe Board

Pour l'instant, on laisse cet classe vide au cas où si on aurait besoin d'optimiser les codes.

## Diagramme de classe complet

Un diagramme représentant les relations entre `GameSetUp`, `Player`, `Tile`, et d'autres classes.

![Affichage_de_LabyrinthV1.puml](../img/LabyrinthV1.png)

### Refactoring du code

- Organisation : Répartition des fichiers en modèles (models), contrôleurs (controllers), et vues (views).
- Responsabilités isolées : Par exemple, GameSetUp s’occupe uniquement de l’initialisation.
- Optimisation : Utilisation des collections pour gérer dynamiquement les joueurs, les objectifs, et les tuiles.

### Prochaines étapes

1. Intégration des rotations des tuiles : Ajout des mécanismes pour manipuler l’orientation des tuiles.
2. Réorganisation : Réorganiser et optimiser les fichiers afin de respecter les design pattern tels que Observer, Strategy et Factory.
3. Affichage graphique : Améliorer la présentation des éléments dans l'interface.
3. Stockage des données : Optimiser le fichier objectiveNames.txt.

### Temps passés :
- Jeudi 20/11 : 5h
- Samedi 22/11 : 3h
- Lundi 25/11 : 4h
- Mardi 26/11 : 6h
- Jeudi 28/11 : 2h
- Dimanche 1/12 : 3h

Total : 22h

### Rendus
- [LabyrinthV1.puml](../uml/LabyrinthV1.puml) des classes Labyrinthe
- le source de les [classes Labyrinth](../Labyrinthe/src)
- [rapport](LabyrinthV1.md)
