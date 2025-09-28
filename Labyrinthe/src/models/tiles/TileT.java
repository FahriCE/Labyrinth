package models.tiles;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe TileT qui représente une tuile en forme de T dans le jeu.
 * Elle hérite de la classe abstraite Tile et initialise ses propriétés spécifiques.
 */
public class TileT extends Tile {

    /**
     * Constructeur de la classe TileT.
     * Initialise les propriétés de la tuile et charge son image.
     */
    public TileT() throws IOException {
        super();

        this._playerHere = new ArrayList<>();
        initializeTile();

        this._imagePath="Labyrinthe/ressources/img/tiles/tileT.png";

        this._image = ImageIO.read(new File(this._imagePath));
    }

    /**
     * Procédure : Initialise les directions ouvertes pour la tuile en forme de T.
     * Définit les directions qui sont accessibles pour cette tuile.
     */
    public void initializeTile() {
        this._top = false;
        this._left = true;
        this._right = true;
        this._bot = true;
    }
}
