package models.tiles;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe TileAngle qui représente une tuile en forme d'angle dans le jeu.
 * Elle hérite de la classe abstraite Tile et initialise ses propriétés spécifiques.
 */
public class TileAngle extends Tile {

    /**
     * Constructeur de la classe TileAngle.
     * Initialise les propriétés de la tuile et charge son image.
     */
    public TileAngle() throws IOException {
        super();

        this._playerHere = new ArrayList<>();
        initializeTile();

        this._imagePath = "Labyrinthe/ressources/img/tiles/tileAngle.png";

        this._image = ImageIO.read(new File(this._imagePath));
    }

    /**
     * Procédure : Initialise les directions ouvertes pour la tuile en forme d'angle.
     * Définit les directions qui sont accessibles pour cette tuile.
     */
    public void initializeTile() {
        this._top = false;
        this._left = true;
        this._right = false;
        this._bot = true;
    }
}
