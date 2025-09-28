package models.strategies;

import models.TileWayDirection;
import models.players.Player;
import models.tiles.Tile;
import views.UI;

import java.io.IOException;
import java.util.List;

/**
 * Classe MoveUpStrategy qui implémente l'interface MovementStrategy.
 * Cette classe définit la stratégie de mouvement vers le haut pour les tuiles et les joueurs.
 */
public class MoveUpStrategy implements MovementStrategy {

    /**
     * Fonction : Déplace les tuiles vers le haut dans la grille de tuiles.
     *
     * @param _tileGrid (Tile[][]) : La grille de tuiles.
     * @param _handTile (Tile) :  La tuile en main à déplacer.
     * @param x (Integer) : La colonne dans laquelle le mouvement est effectué.
     * @param ui (UI) : L'interface utilisateur pour mettre à jour l'affichage.
     */
    @Override
    public void moveTile(Tile[][] _tileGrid, Tile _handTile, int x, UI ui) throws IOException {
        if(_tileGrid[6][x].isPlayerHere()){
            _tileGrid[6][x].moveAllPlayer(x,0);
            for(Player p : _tileGrid[6][x].getPlayerHere()){
                _handTile.addPlayer(p);
            }
            _tileGrid[6][x].removeAllPlayer();
        }

        Tile temp = _tileGrid[6][x];
        for (int j = 6; j > 0; j--) {//Move all tile
            _tileGrid[j][x] = _tileGrid[j - 1][x];
            if (_tileGrid[j - 1][x].isPlayerHere()) {
                _tileGrid[j - 1][x].moveAllPlayer(x, j);//Move player with tile
            }
        }

        _tileGrid[0][x] = _handTile;
        ui.setHandTile(temp);
        try {
            ui.updateUI();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Fonction : Déplace le joueur vers le haut dans la grille de tuiles.
     *
     * @param _playerList (List<Player>) : La liste des joueurs.
     * @param _playerTurn (Integer) : L'indice du joueur dont c'est le tour.
     * @param _tileGrid (Tile[][]) : La grille de tuiles.
     * @param ui (UI) : L'interface utilisateur pour mettre à jour l'affichage.
     */
    @Override
    public void movePlayer(List<Player> _playerList, int _playerTurn, Tile[][] _tileGrid, UI ui) {

        Player tempP = _playerList.get(_playerTurn);
        try {
            if(tempP.getPositionY()!=-1 && tempP.getPositionX()!=-1){
                if(tempP.getPositionY()!=0){
                    _tileGrid[tempP.getPositionY()][tempP.getPositionX()].removePlayer(tempP);
                    tempP.go(_tileGrid[tempP.getPositionY()][tempP.getPositionX()],_tileGrid[tempP.getPositionY()-1][tempP.getPositionX()], TileWayDirection.Top);
                    _tileGrid[tempP.getPositionY()][tempP.getPositionX()].addPlayer(tempP);
                    if(_tileGrid[tempP.getPositionY()][tempP.getPositionX()].testObjective()) ui.nextRound();
                }
                ui.updateUI();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
