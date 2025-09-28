package models.strategies;

import models.TileWayDirection;
import models.players.Player;
import models.tiles.Tile;
import views.UI;

import java.io.IOException;
import java.util.List;

/**
 * Classe MoveRightStrategy qui implémente l'interface MovementStrategy.
 * Cette classe définit la stratégie de mouvement vers la droite pour les tuiles et les joueurs.
 */
public class MoveRightStrategy implements MovementStrategy {

    /**
     * Fonction : Déplace les tuiles vers la droite dans la grille de tuiles.
     *
     * @param _tileGrid (Tile[][]) : La grille de tuiles.
     * @param _handTile (Tile) : La tuile en main à déplacer.
     * @param x (Integer) : La ligne dans laquelle le mouvement est effectué.
     * @param ui (UI) : L'interface utilisateur pour mettre à jour l'affichage.
     */
    @Override
    public void moveTile(Tile[][] _tileGrid, Tile _handTile, int x, UI ui) throws IOException {
        if(_tileGrid[x][0].isPlayerHere()){
            _tileGrid[x][0].moveAllPlayer(6,x);
            for(Player p : _tileGrid[x][0].getPlayerHere()){
                _handTile.addPlayer(p);
            }
            _tileGrid[x][0].removeAllPlayer();
        }
        System.out.println("Pushing");
        Tile temp = _tileGrid[x][0];
        for (int j = 0; j < 6; j++) {
            _tileGrid[x][j] = _tileGrid[x][j + 1];
            if (_tileGrid[x][j + 1].isPlayerHere()) {
                _tileGrid[x][j + 1].moveAllPlayer(j, x);
            }
        }
        _tileGrid[x][6] = _handTile;
        ui.setHandTile(temp);
        try {
            ui.updateUI();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Fonction : Déplace le joueur vers la droite dans la grille de tuiles.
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
                if(tempP.getPositionX()!=6){
                    _tileGrid[tempP.getPositionY()][tempP.getPositionX()].removePlayer(tempP);
                    tempP.go(_tileGrid[tempP.getPositionY()][tempP.getPositionX()],_tileGrid[tempP.getPositionY()][tempP.getPositionX()+1], TileWayDirection.Right);
                    _tileGrid[tempP.getPositionY()][tempP.getPositionX()].addPlayer(tempP);
                    if(_tileGrid[tempP.getPositionY()][tempP.getPositionX()].testObjective())ui.nextRound();
                }
                ui.updateUI();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
