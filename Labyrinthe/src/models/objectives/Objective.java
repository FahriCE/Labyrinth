package models.objectives;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Objective {

    private final String _name;
    private BufferedImage _image;
    private String _imagePath;

    /**
     * Constructeur : Initialise un objectif avec son nom et son image.
     *
     * @param name (String) : Le nom de l'objectif.
     */
    public Objective(String name) {

        _name = name;

        try {
            _imagePath = "Labyrinthe/ressources/img/objectives/" + _name + ".png";

            this._image = ImageIO.read(new File(_imagePath));
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Fonction : Retourne l'image associée à l'objectif.
     *
     * @return _image (BufferedImage) : L'image de l'objectif.
     */
    public BufferedImage getImage() { return _image; }

    /**
     * Fonction : Retourne le chemin de l'image de l'objectif.
     *
     * @return _imagePath (String) : Le chemin du fichier image.
     */
    public String getImagePath() { return _imagePath; }

    /**
     * Redéfinition de la méthode toString() : Retourne une représentation textuelle de l'objectif.
     *
     * @return (String) : Nom de l'objectif.
     */
    @Override
    public String toString() {
        return _name;
    }

}
