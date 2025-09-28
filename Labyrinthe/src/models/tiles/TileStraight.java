package models.tiles;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Classe TileStraight qui représente une tuile droite dans le jeu.
 * Elle hérite de la classe abstraite Tile et initialise ses propriétés spécifiques.
 */
public class TileStraight extends Tile {

    /**
     * Constructeur de la classe TileStraight.
     * Initialise les propriétés de la tuile et charge son image.
     */
    public TileStraight() throws IOException {
        super();

        this._playerHere = new ArrayList<>();
        initializeTile();

        this._imagePath = "Labyrinthe/ressources/img/tiles/tileStraight.png";

        this._image = ImageIO.read(new File(this._imagePath));
    }

    /**
     * Procédure : Initialise les directions ouvertes pour la tuile droite.
     * Définit les directions qui sont accessibles pour cette tuile.
     */
    public void initializeTile() {
        this._top = false;
        this._left = true;
        this._right = true;
        this._bot = false;
    }
}

