package models.strategies;

import models.players.Player;
import views.UI;
import models.tiles.Tile;

import java.io.IOException;
import java.util.List;

/**
 * Interface MovementStrategy.
 * Cette interface définit les méthodes nécessaires pour les stratégies de mouvement
 * des tuiles et des joueurs dans le jeu.
 */
public interface MovementStrategy {
    /**
     * Fonction : Déplace les tuiles dans la grille de tuiles.
     *
     * @param _tileGrid (Tile[][]) :  La grille de tuiles.
     * @param _handTile (Tile) :  La tuile en main à déplacer.
     * @param x (Integer) : La ligne dans laquelle le mouvement est effectué.
     * @param ui (UI) : L'interface utilisateur pour mettre à jour l'affichage.
     */
    void moveTile(Tile[][] _tileGrid, Tile _handTile, int x, UI ui) throws IOException;

    /**
     * Fonction : Déplace le joueur dans la grille de tuiles.
     *
     * @param _playerList (List<Player>) : La liste des joueurs.
     * @param _playerTurn (Integer) : L'indice du joueur dont c'est le tour.
     * @param _tileGrid (Tile[][]) : La grille de tuiles.
     * @param ui (UI) : L'interface utilisateur pour mettre à jour l'affichage.
     */
    void movePlayer(List<Player> _playerList, int _playerTurn, Tile[][] _tileGrid, UI ui);
}
