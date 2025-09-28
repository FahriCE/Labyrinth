package models.tiles;

import models.objectives.Objective;
import models.players.Player;
import models.TileWayDirection;
import models.TileType;
import utils.ImageHelper;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe abstraite Tile qui représente une tuile dans le jeu.
 * Elle gère les directions ouvertes, les joueurs présents, les objectifs et les images associées.
 */
public abstract class Tile {
    protected Boolean _top;
    protected Boolean _left;
    protected Boolean _right;
    protected Boolean _bot;
    protected BufferedImage _image;
    protected String _imagePath;
    private Objective _objective;
    protected List<Player> _playerHere;
    protected int _rotate = 0;

    /**
     * Procédure abstraite :  Initialise les directions ouvertes (top, left, right, bot) selon le type de tuile.
     */
    public abstract void initializeTile();

    /**
     * Fonction : Fait pivoter la tuile dans le sens horaire et met à jour les chemins.
     *
     * @return (Tile) : La tuile après rotation.
     */
    public Tile rotateClockwiseTile() throws IOException {
        this._rotate++;
        Boolean temp = this._top;
        this._top = this._left;
        this._left = this._bot;
        this._bot = this._right;
        this._right = temp;
        autoRotate();
        return this;
    }

    /**
     * Fonction : Fait pivoter la tuile dans le sens antihoraire et met à jour les chemins.
     *
     * @return (Tile) : La tuile après rotation.
     */
    public Tile rotateCounterClockwiseTile() throws IOException {
        this._rotate--;
        Boolean temp = this._top;
        this._top = this._right;
        this._right = this._bot;
        this._bot = this._left;
        this._left = temp;
        autoRotate();
        return this;
    }

    /**
     * Procédure : Associe un objectif à la tuile et met à jour son image.
     *
     * @param objective (Objective) : L'objectif à associer.
     */
    public void setObjective(Objective objective) throws IOException {
        this._objective = objective;

        this._image = ImageHelper.merge(getImagePath(), objective.getImagePath());
    }

    /**
     * Fonction : Retourne l'image de la tuile
     *
     * @return (BufferedImage) : l'image de la tuile
     */
    public BufferedImage getImage() {
        return this._image;
    }

    /**
     * Fonction : Retourne le chemin de l'image de la tuile
     *
     * @return (String) : le chemin de l'image de la tuile
     */
    public String getImagePath() {
        return this._imagePath;
    }

    /**
     * Fonction : Vérifie si des joueurs sont présents sur la tuile.
     *
     * @return (Boolean) : `true` si des joueurs sont présents, `false` sinon.
     */
    public Boolean isPlayerHere() {
        return !_playerHere.isEmpty();
    }

    /**
     * Procédure : Ajoute un joueur à la tuile.
     *
     * @param player (Player) : Le joueur à ajouter.
     */
    public void addPlayer(Player player) throws IOException {
        this._playerHere.addAll(Arrays.asList(player));
        autoRotate();

    }

    /**
     * Procédure : Supprime un ou plusieurs joueurs de la tuile.
     *
     * @param player (Player...) : Les joueurs à supprimer.
     */
    public void removePlayer(Player... player) throws IOException {
        for (Player p : player) {
            this._playerHere.remove(p);
        }
        autoRotate();
    }

    /**
     * Procédure : Supprime tous les joueurs de la tuile.
     */
    public void removeAllPlayer() throws IOException {
        this._playerHere = new ArrayList<>();
        autoRotate();
    }

    /**
     * Procédure : Déplace tous les joueurs présents sur la tuile vers une nouvelle position.
     *
     * @param x (Integer) : La nouvelle position horizontale.
     * @param y (Integer) : La nouvelle position verticale.
     */
    public void moveAllPlayer(int x, int y) throws IOException {
        if (isPlayerHere()) {
            for (Player p : _playerHere) {
                p.setPosition(x, y);
            }
        }
    }

    /**
     * Procédure : Met à jour l'image de la tuile en fonction de l'objectif et des joueurs présents.
     */
    public void autoRotate() throws IOException {
        if (this._objective != null) this._image = ImageHelper.merge(this._imagePath, this._objective.getImagePath());
        else this._image = ImageIO.read(new File(this._imagePath));
        for (Player p : _playerHere) {
            this._image = ImageHelper.merge(this._image, p.getImagePath());
        }

        if (this._rotate >= 0) {
            for (int i = 0; i < this._rotate; i++) {
                this._image = ImageHelper.rotateClockwise(this._image);
            }
        }
        if (this._rotate < 0) {
            for (int i = 0; i > this._rotate; i--) {
                this._image = ImageHelper.rotateCounterClockwise(this._image);
            }
        }
    }

    /**
     * Fonction : Vérifie si un joueur a atteint l'objectif de la tuile.
     *
     * @return (Boolean) : `true` si un objectif a été atteint, `false` sinon.
     */
    public Boolean testObjective() throws IOException {
        for (Player p : _playerHere) {
            p.testWin();
            if (this._objective != null && p.getCurrentObjective() == this._objective) {
                p.completeObjective(this._objective);
                //PLAYER END TURN
                this._objective = null;
                autoRotate();
                return true;
            }
        }
        return false;
    }

    /**
     * Fonction : Retourne la liste des joueurs présents sur la tuile.
     *
     * @return (List<Player>) : La liste des joueurs présents sur la tuile.
     */
    public List<Player> getPlayerHere() {
        return this._playerHere;
    }

    /**
     * Fonction : Vérifie si une direction spécifiée est ouverte.
     *
     * @param to (TileWayDirection) : La direction à vérifier.
     * @return (Boolean) : `true` si la direction est ouverte, `false` sinon.
     */
    public Boolean isOpen(TileWayDirection to) {
        switch (to) {
            case Top -> {
                return this._top;
            }
            case Bot -> {
                return this._bot;
            }
            case Left -> {
                return this._left;
            }
            case Right -> {
                return this._right;
            }
        }
        return null;
    }
}