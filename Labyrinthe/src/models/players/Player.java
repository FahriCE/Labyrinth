package models.players;

import models.objectives.Objective;
import models.TileWayDirection;
import models.tiles.Tile;
import views.EndScene;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Player {

    private Objective _currentObjective;
    private List<Objective> _objectiveAlreadyTaken;
    private List<Objective> _objectiveLeft;
    private final String _imagePath;
    private BufferedImage _image;
    private int _positionX;
    private int _positionY;
    private int _startPositionX;
    private int _startPositionY;
    /**
     * Constructeur du joueur.
     * Initialise les listes d'objectifs.
     */
    public Player(String imagePath) throws IOException {
        _objectiveAlreadyTaken = new ArrayList<>();
        _objectiveLeft = new ArrayList<>();
        this._imagePath = imagePath;
        System.out.println(imagePath);
        this._image = ImageIO.read(new File(this._imagePath));

    }

    /**
     * Assigne un objectif au joueur.
     * @param objective (Objective) : L'objectif à attribuer au joueur.
     */
    public void setCurrentObjective(Objective objective) {
        this._currentObjective = objective;
    }
    /**
     * Permet de récupérer l'objectif actuel du joueur.
     * @return _currentTarget (Target) : L'objectif actuel.
     */
    public Objective getCurrentObjective() { return _currentObjective; }

    /**
     * Ajoute un objectif à la liste des objectifs déjà récupérés et le retire des objectifs restants.
     * @param objective (Objective) : L'objectif que le joueur a récupéré.
     */
    public void completeObjective(Objective objective) {
        if (_objectiveLeft.contains(objective)) {
            _objectiveLeft.remove(objective);
            _objectiveAlreadyTaken.add(objective);
        }
        if(!getObjectivesLeft().isEmpty())setCurrentObjective(getObjectivesLeft().get(0));
        else{
            setCurrentObjective(new Objective("Home"));
        }
    }

    /**
     * Retourne la liste des objectifs restants pour le joueur.
     * @return getObjectiveLeft (List<Objective>) : La liste des objectifs restants.
     */
    public List<Objective> getObjectivesLeft() { return _objectiveLeft; }

    /**
     * Fonction : Permet de savoir combien d'objectifs le joueur doit encore accomplir.
     * @return (int) : Le nombre d'objectifs restants.
     */
    public int getObjectivesLeftCount() { return _objectiveLeft.size(); }

    /**
     * Fonction : Permet d'obtenir le chemin d'image
     * @return (String) : Chemin pour l'image
     */
    public String getImagePath(){
        return this._imagePath;
    }

    /**
     * Procédure : Permet d'initialiser la position.
     * @param x (Integer) : Position horizontale
     * @param y (Integer) : Position verticale
     */
    public void setPosition(int x,int y){
        this._positionX = x;
        this._positionY = y;
    }

    /**
     * Fonction : Permet d'obtenir la position horizontale
     * @return (Integer) : position horizontale
     */
    public int getPositionX(){return this._positionX;}

    /**
     * Fonction : Permet d'obtenir la position verticale
     * @return (Integer) : position verticale
     */
    public int getPositionY(){return this._positionY;}

    /**
     * Procédure : Permet de déplacer l'entité l'entité vers le haut si le mouvement
     * @param currentTile (Tile) : tuile actuelle dans laquelle se trouve l'entité
     * @param nextTile (Tile) : prochain tuile à aller
     * @param to (TileWayDirection) : la direction à aller
     */
    public void go(Tile currentTile, Tile nextTile, TileWayDirection to) {
        switch (to) {
            case Top -> {
                if (this._positionY != 0 && currentTile.isOpen(TileWayDirection.Top) && nextTile.isOpen(TileWayDirection.Bot)) {
                    this._positionY--;
//                    currentTile.toggleOpen(TileOpen.Top);
                }
            }
            case Bot -> {
                if (this._positionY != 6 && currentTile.isOpen(TileWayDirection.Bot) && nextTile.isOpen(TileWayDirection.Top)) {
                    this._positionY++;
//                    currentTile.toggleOpen(TileOpen.Bot);
                }
            }
            case Left -> {
                if (this._positionX != 0 && currentTile.isOpen(TileWayDirection.Left) && nextTile.isOpen(TileWayDirection.Right)) {
                    this._positionX--;
//                    currentTile.toggleOpen(TileOpen.Left);
                }
            }
            case Right -> {
                if (this._positionX != 6 && currentTile.isOpen(TileWayDirection.Right) && nextTile.isOpen(TileWayDirection.Left)) {
                    this._positionX++;
//                    currentTile.toggleOpen(TileOpen.Right);
                }
            }
        }
    }

    /**
     * Procédure : Définit la position de départ du joueur.
     *
     * @param x (Integer) : Position horizontale de départ.
     * @param y (Integer) : Position verticale de départ.
     */
    public void setStartPosition(int x, int y) {
        this._startPositionX = x;
        this._startPositionY = y;
        this.setPosition(x,y);
    }

    /**
     * Procédure : Vérifie si le joueur a atteint sa position de départ avec tous les objectifs complétés.
     * Si c'est le cas, une nouvelle scène de fin est créée.
     */
    public void testWin(){
        if(_startPositionX==_positionX && _startPositionY == _positionY && this.getObjectivesLeftCount()==0){
            new EndScene(this._image);
        }
    }
}

