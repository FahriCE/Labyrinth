# Projet Labyrinthe

## Choix des design patterns

### 1. Factory Pattern
Le **Factory Pattern** est utilisé pour créer des instances de créations de classes pour la classe *Tile* avec les classes *TileT*, *TileAngle*, *TileStraight*. 
Cela permet d'optimiser la création de classes et de rendre le code plus clair et plus facile à comprendre.

### 2. Strategy Pattern
Le **Strategy Pattern** est utilisé pour gérer le mouvement des tuiles ainsi que les joueurs. 
Cela permet d'ajouter facilement de nouvelles stratégies de mouvement à l'avenir ainsi que de rendre la classe *Labyrinth* plus clair.

### 3. Singleton Pattern
Le **Singleton Pattern** assure qu'une classe n'a qu'une seule instance, ce qui est utile pour des classes comme 
Labyrinth qui partagent des ressources. En faisant de Labyrinth un Singleton, on garantit qu'il n'y a qu'un seul
labyrinthe dans le jeu, ce qui maintient la cohérence de l'état du jeu et évite les problèmes liés à plusieurs labyrinthes.

### 4. Facade Pattern
Le **Facade Pattern** est utilisé afin qu'il puisse utiliser tous les méthodes d'initialisation, c'est-à-dire en appelant la classe *GameSetUp*
et l'instance de la classe *Labyrinth*. Ce design pattern est utilisé par la classe *Main*.

## Les design patterns abandonnés

### 1. Builder Pattern
Le **Builder Pattern** nous permettrait de rendre l'initialisation du plateau (avec la classe *Board*) plus clair à cause de la complexité du 
génération des tuiles et des objectifs dans le plateau dans la classe *Labyrinth*. Mais on a finalement fini par l'abandonner
à cause du complexité des générations et par peur de tout détruire.

### 2. Decorator Pattern
Le **Decorator Pattern** nous permettrait d'ajouter dynamiquement des fonctionnalités supplémentaires aux objets, comme 
les tuiles, les joueurs et les objectifs, sans modifier leur structure de base.

Mais, nous l'avons abandonné car elle aurait juste introduit une complexité supplémentaire dans la gestion 
des tuiles, des joueurs et des objectifs.
Si on avait décidé de l'implémenter, cela rajouterait seulement le code plus difficile à comprendre et à maintenir. 
Et aussi, le besoin de cet design pattern n'est pas suffisant.

## Classes et énumérations

### Classe Labyrinth
La classe `Labyrinth` représente le labyrinthe du jeu. Elle gère la grille de tuiles, les joueurs, les objectifs et l'interface utilisateur.

### Classe Player
La classe `Player` représente les joueurs et gère leurs interactions avec les objectifs.

- Les nouveaux méthodes utilisés sont :
    - `go()` : déplace l'entité l'entité vers le haut si le mouvement.
    - `setStartPosition()` : définit la position de départ du joueur.
    - `testWin()` : vérifie si le joueur a atteint sa position de départ avec tous les objectifs complétés.

### Classe abstraite Tile
La classe abstraite `Tile` est essentielle pour le labyrinthe. Chaque tuile possède :
- **Une forme** : Les types de tuiles peuvent inclure des tuiles droites, des tuiles en angle, ou des tuiles en T.
- **Une rotation** : Permet de modifier l'orientation de la tuile, ce qui est crucial pour le placement stratégique dans le labyrinthe.
- **Une position** : Gérée par le plateau, chaque tuile a une position spécifique dans la grille du labyrinthe.

Les principaux méthodes de la classe Tile sont : 
- `abstract void initializeTile()` : Méthode abstraite pour initialiser les directions ouvertes selon le type de tuile.
- `Tile rotateClockwiseTile()` : Fait pivoter la tuile dans le sens horaire et met à jour les chemins.
- `Tile rotateCounterClockwiseTile()` : Fait pivoter la tuile dans le sens antihoraire et met à jour les chemins.
- `Boolean isPlayerHere()` : Vérifie si des joueurs sont présents sur la tuile.
- `void addPlayer(Player player)` : Ajoute un joueur à la tuile.
- `void removePlayer(Player... player)` : Supprime un ou plusieurs joueurs de la tuile.
- `void autoRotate()` : Met à jour l'image de la tuile en fonction de l'objectif et des joueurs présents.

### Classes qui héritent de TileFactory
La classe `TileFactory` est responsable de la création des instances de tuiles. Elle utilise le **Factory Pattern**
pour encapsuler la logique de création des différents types de tuiles. Voici les classes qui héritent de `Tile` :

#### 1. Classe TileStraight
La classe `TileStraight` représente une tuile droite. Elle est utilisée pour créer des chemins linéaires dans le labyrinthe.

#### 2. Classe TileAngle
La classe `TileAngle` représente une tuile en angle. Elle permet de changer de direction dans le labyrinthe.

#### 3. Classe TileT
La classe `TileT` représente une tuile en T. Elle est utilisée pour créer des intersections dans le labyrinthe.

Les trois classes ont tous leur propre méthode *initializeTile()* car ils ont tous des chemins différents.

### Interface MovementStrategy
L'interface `MovementStrategy` définit les méthodes nécessaires pour les stratégies de mouvement des tuiles et des 
joueurs dans le jeu. Elle permet de créer des comportements de mouvement plus faciles.

Les méthodes de l'interface *MovementStrategy* sont :
- `void moveTile()`
- `void movePlayer()`

### Classes qui héritent de MovementStrategy
Les classes suivantes implémentent l'interface `MovementStrategy`, chacune représentant une stratégie de mouvement 
spécifique pour les joueurs.

#### 1. Classe MoveUpStrategy
La classe `MoveUpStrategy` implémente la stratégie de mouvement vers le haut.

#### 2. Classe MoveDownStrategy
La classe `MoveDownStrategy` implémente la stratégie de mouvement vers le bas.

#### 3. Classe MoveLeftStrategy
La classe `MoveLeftStrategy` implémente la stratégie de mouvement vers la gauche.

#### 4. Classe MoveRightStrategy
La classe `MoveRightStrategy` implémente la stratégie de mouvement vers la droite.

### Classe Objective
La classe `Objective` représente les objectifs que les joueurs doivent atteindre.

### Classe UI
La classe `UI` est responsable de l'affichage de l'interface utilisateur du jeu. Elle gère la présentation des éléments 
graphiques, y compris les tuiles, les joueurs et les boutons de contrôle. C'est la classe la plus complexe car elle compose de plus de 400 lignes.

Les méthodes qu'on a utilisé sont :
   - `UI(Tile[][] tileGrid, Tile handTile, List<Player> playerList)` : Constructeur qui initialise l'interface utilisateur.
   - `playerArrowSetup()` : Configure les boutons de flèches pour déplacer les joueurs.
   - `playerArrowActionSetup()` : Configure les actions des boutons de flèches.
   - `createArrowPanel()` : Crée le panneau des flèches pour déplacer les tuiles et les joueurs.
   - `updateUI()` : Met à jour l'affichage de l'interface utilisateur avec la grille de tuiles.
   - `nextRound()` : Passe au prochain tour
   - `setHandTile()`
   - `setTileGrid()`
   - `setPlayerList()` 

### Classe EndScene
La classe `EndScene` permet juste d'afficher la fin du jeu avec soit une victoire, soit une défaite.

### Classe TileList et ObjectiveList
Ces classes gèrent simplement les listes de tuiles et d'objectifs. 
Elles permettent de d'optimiser la gestion des objets disponibles dans le jeu.

### Enumération TileType
L'énumération `TileType` définit les différents types de tuiles disponibles dans le jeu, comme `STRAIGHT`, `ANGLE`, et `T`.

### Enumération TileWayDirection
L'énumération `TileWayDirection` définit les chemins disponibles dans une tuile.

## Diagramme de classe complet

Un diagramme représentant les relations entre `GameSetUp`, `Player`, `Tile`, et d'autres classes.

![Affichage_de_LabyrinthV2.puml](../img/LabyrinthV2.png)

### Refactoring du code

- **Organisation** : Répartition des fichiers en modèles (models), contrôleurs (controllers), et vues (views).
- **Intégration** : Implémentation des design pattern pour rendre les codes plus lisible et clair.
- **Responsabilités isolées** : Par exemple, `GameSetUp` s’occupe uniquement de l’initialisation.
- **Optimisation** : Utilisation des collections pour gérer dynamiquement les joueurs, les objectifs, et les tuiles.
- **Finalisation** : Finalisation des programmes afin d'avoir un programme fonctionnel et respectant les conditions.

### Temps passés :
- Jeudi 5/12 : 4h
- Mardi 10/12 : 4h
- Mercredi 11/12 : 2h
- Jeudi 12/12 : 2h
- Dimanche 15/12 : 6h
- Mardi 17/12 : 3h
- Vendredi 20/12 : 3h
- Samedi 21/12 : 5h
- Dimanche 22/12 : 15h (Yang : 7h & Fahri : 8h)

**Total : 44h**

### Rendus
- [LabyrinthV2.puml](../uml/LabyrinthV2.puml) des classes Labyrinthe
- Le source des [classes Labyrinth](../Labyrinthe/src)
- [rapport](LabyrinthV2.md)