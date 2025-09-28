package models;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import controllers.ObjectiveList;
import controllers.TileList;
import models.players.Player;
import models.tiles.Tile;
import models.tiles.TileAngle;
import models.tiles.TileFactory;
import models.tiles.TileT;
import views.UI;

public class Labyrinth {

    //size 7*7
    private Tile[][] _tileGrid; // Grille de tuiles 7x7 représentant le labyrinthe
    private TileList _tileList;
    private Tile _handTile;
    private List<Player> _playerList;
    private ObjectiveList _objectiveList;
    private static Labyrinth instance;
    private UI ui;
    private TileFactory tileFactory;
    /**
     * Constructeur : Initialise le labyrinthe, remplit la grille avec des tuiles fixes
     * et aléatoires, puis met à jour l'interface utilisateur.
     */
    public Labyrinth() throws IOException {
        this._tileGrid = new Tile[7][7];
        this._tileList = new TileList();
        this._objectiveList = new ObjectiveList();
        this.tileFactory = new TileFactory();

        // Création des 4 joueurs
        _playerList =  new ArrayList<>();
        for (int i = 1; i < 5; i++) {
            _playerList.add(new Player("Labyrinthe/ressources/img/game/player"+i+".png"));
        }

        // Assignation des objectifs aux joueurs
        setPlayerHand(_playerList);


        fillGrid(_tileList);
        fillObjective(_objectiveList);
        rotateTile(_tileGrid);
        defaultPlayerPosition(_playerList);
        ui= new UI(_tileGrid, _handTile, _playerList);
    }

    /**
     * Réinitialise le labyrinthe en créant une nouvelle grille et en réinitialisant les joueurs et objectifs.
     */
    public synchronized void resetLabyrinth() throws IOException {
        this._tileGrid = new Tile[7][7];
        this._tileList = new TileList();
        this._objectiveList = new ObjectiveList();
        // Création des 4 joueurs
        _playerList =  new ArrayList<>();
        for (int i = 1; i < 5; i++) {
            _playerList.add(new Player("Labyrinthe/ressources/img/game/player"+i+".png"));
        }

        // Assignation des objectifs aux joueurs
        setPlayerHand(_playerList);


        fillGrid(_tileList);
        fillObjective(_objectiveList);
        rotateTile(_tileGrid);
        defaultPlayerPosition(_playerList);
        ui.setTileGrid(_tileGrid);
        ui.setHandTile(_handTile);
        ui.setPlayerList(_playerList);
        ui.updateUI();
    }

    /**
     * Procédure : Définit la position de départ des joueurs sur la grille.
     *
     * @param playerList (List<Player>) : La liste des joueurs dont on va définir la position de départ.
     */
    public void defaultPlayerPosition(List<Player> playerList) throws IOException {
        _tileGrid[0][0].addPlayer(playerList.get(0));
        playerList.get(0).setStartPosition(0,0);

        _tileGrid[0][6].addPlayer(playerList.get(1));
        playerList.get(1).setStartPosition(6,0);

        _tileGrid[6][0].addPlayer(playerList.get(2));
        playerList.get(2).setStartPosition(0,6);

        _tileGrid[6][6].addPlayer(playerList.get(3));
        playerList.get(3).setStartPosition(6,6);
    }

    /**
     * Procédure : Permet d'assigner un objectif initial à chaque joueur.
     * La méthode attribue des objectifs aléatoires en utilisant la liste des objectifs disponibles.
     *
     * @param players (List<Player>) : Le joueur dans laquelle on va l'assigner un objectif
     */
    public void setPlayerHand(List<Player> players) {

        //Version 2 : Random targets

        // Distribution des noms des objectifs aux joueurs
        _objectiveList.setObjectivesNames(players);

        // Assignation de l'objectif initial à chaque joueur
        for (Player player : players) {
            if (!player.getObjectivesLeft().isEmpty()) {
                player.setCurrentObjective(player.getObjectivesLeft().get(0));
            }
        }
    }

    //Default tiles
    //[1,1] [1,3] [1,5] [1,7]
    //[3,1] [3,3] ... ...
    //[5,1] ... ... ...
    //[7,1] ... ... ...
    /**
     * Procédure : Remplit la grille du labyrinthe en positionnant d'abord
     * les tuiles fixes (coins et certaines tuiles T) aux emplacements par défaut,
     * puis en complétant avec des tuiles aléatoires.
     *
     * @param tileList (TileList) : Liste des tuiles disponibles pour compléter la grille.
     */
    public void fillGrid(TileList tileList) throws IOException {
        //Default Corner Tiles
        _tileGrid[0][0] = tileFactory.createAngle().rotateCounterClockwiseTile();
        _tileGrid[6][0] = tileFactory.createAngle().rotateClockwiseTile().rotateClockwiseTile();
        _tileGrid[0][6] = tileFactory.createAngle();
        _tileGrid[6][6] = tileFactory.createAngle().rotateClockwiseTile();

        //Default T tiles
        _tileGrid[2][0] = tileFactory.createT();
        _tileGrid[4][0] = tileFactory.createT();
        _tileGrid[0][2] = tileFactory.createT();//Default too
        _tileGrid[2][2] = tileFactory.createT();//Can be random middle
        _tileGrid[4][2] = tileFactory.createT();//Can be random middle good default
        _tileGrid[6][2] = tileFactory.createT();
        _tileGrid[0][4] = tileFactory.createT();//Default Too
        _tileGrid[2][4] = tileFactory.createT();//Can be random middle Default
        _tileGrid[4][4] = tileFactory.createT();//Can be random middle
        _tileGrid[6][4] = tileFactory.createT();
        _tileGrid[2][6] = tileFactory.createT();
        _tileGrid[4][6] = tileFactory.createT();

        for(int i = 0; i <7; i++){
            for(int j = 0; j < 7; j++){
                if (_tileGrid[i][j] == null) {
                    _tileGrid[i][j] = tileList.randomTile();
                }
            }
        }
    }

    /**
     * Procédure : Remplit la liste des objectifs avec les objectifs disponibles.
     *
     * @param objectiveList (ObjectiveList) : La liste des objectifs à assigner.
     */
    public void fillObjective(ObjectiveList objectiveList) throws IOException {
        //System.out.println("Filtered Tile Count: " + _tileList.getTileList().size());
        _handTile = _tileList.getTileList().get(0);
        for(int i = 0; i <7; i++){
            for(int j = 0; j < 7; j++){
                if (_tileGrid[i][j] == null || (i==0 && j==0) || (i==6 && j==0) || (i==0&&j==6)|| (i==6&&j==6)) {
                }
                else{
                    _tileList.getTileList().add(_tileGrid[i][j]);
                }
            }
        }
        //System.out.println("Filtered Tile Count: " + _tileList.getTileList().size());
        _tileList.setObjective(objectiveList);

    }

    /**
     * Procédure : Fait pivoter les tuiles de la grille de manière aléatoire.
     *
     * @param tileGrid (Tile[][]) : La grille de tuiles à faire pivoter.
     */
    private void rotateTile(Tile[][] tileGrid) throws IOException {
        for(int i = 0; i <7; i++){
            for(int j = 0; j < 7; j++) {
                if (_tileGrid[i][j] == null || (i==0 && j==0) || (i==6 && j==0) || (i==0&&j==6)|| (i==6&&j==6) ||
                    (i==2 && j==0) || (i==4 && j==0) || (i==0&&j==2)|| (i==2&&j==2) || (i==4&&j==2)||
                    (i==6&& j==2) || (i==0 && j==4) || (i==2&&j==4)|| (i==4&&j==4) || (i==6&&j==4)||
                    (i==2&& j==6) || (i==4 && j==6)){

                }
                else{
                    int rand = new Random().nextInt(0,3);
                    switch (rand) {
                        case 0 -> _tileGrid[i][j].rotateClockwiseTile();
                        case 1 -> _tileGrid[i][j].rotateCounterClockwiseTile();
                        case 2 -> _tileGrid[i][j].rotateClockwiseTile().rotateClockwiseTile();
                        default -> {
                        }
                    }
                }
            }
        }
        _tileGrid[2][0].rotateCounterClockwiseTile();
        _tileGrid[4][0].rotateCounterClockwiseTile();
        _tileGrid[2][2].rotateCounterClockwiseTile();//Can be random middle
        _tileGrid[4][2].rotateClockwiseTile().rotateClockwiseTile();//Can be random middle good default
        _tileGrid[6][2].rotateClockwiseTile().rotateClockwiseTile();;
        _tileGrid[4][4].rotateClockwiseTile();//Can be random middle
        _tileGrid[6][4].rotateClockwiseTile().rotateClockwiseTile();
        _tileGrid[2][6].rotateClockwiseTile();
        _tileGrid[4][6].rotateClockwiseTile();

    }

    /**
     * Méthode pour obtenir l'instance unique de Labyrinth (Singleton).
     *
     * @return (Labyrinth) : L'instance unique de Labyrinth.
     */
    public static synchronized Labyrinth getInstance() throws IOException {
        if (instance == null) {
            instance = new Labyrinth();
        }
        return instance;
    }
}
