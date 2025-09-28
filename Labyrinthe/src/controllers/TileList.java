package controllers;

import models.objectives.Objective;
import models.tiles.Tile;
import models.tiles.TileAngle;
import models.tiles.TileStraight;
import models.tiles.TileT;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class TileList {

    private ArrayList<Tile> _tileList; // Liste des tuiles dans le jeu

    /**
     * Constructeur : Initialise une liste contenant un nombre fixe de tuiles pour chaque type.
     * Les types incluent :
     * - TileAngle : 16 instances.
     * - TileStraight : 12 instances.
     * - TileT : 6 instances.
     */
    public TileList() throws IOException {
        _tileList = new ArrayList<>();

        // Ajout de 16 tuiles de type Angle
        for(int i=0;i<16;i++){
            _tileList.add(new TileAngle());
        }

        // Ajout de 12 tuiles de type Straight (droit)
        for(int i=0;i<12;i++){
            _tileList.add(new TileStraight());
        }

        // Ajout de 6 tuiles de type T
        for(int i=0;i<6;i++){
            _tileList.add(new TileT());
        }
    }

    /**
     * Fonction : Retourne la liste des tuiles.
     *
     * @return (ArrayList<Tile>) : La liste des tuiles.
     */
    public ArrayList<Tile> getTileList() { return this._tileList; }

    /**
     * Procédure : Supprime une tuile à un indice spécifique de la liste.
     *
     * @param i (int) : L'indice de la tuile à supprimer.
     */
    public void removeTile(int i) { this._tileList.remove(i); }

    /**
     * Fonction : Sélectionne une tuile aléatoire, la retire de la liste, et la renvoie.
     *
     * @return (Tile) : La tuile aléatoire sélectionnée.
     */
    public Tile randomTile(){
        Random r = new Random();
        int index = r.nextInt(0,getTileList().size());
        Tile temp = getTileList().get(index);
        this.removeTile(index);
        return temp;
    }

    /**
     * Procédure : Associe des objectifs de manière aléatoire aux tuiles disponibles.
     * - Mélange les tuiles pour répartir les objectifs de manière aléatoire.
     * - Pour chaque objectif, attribue un objectif à la première tuile disponible, puis retire cette tuile de la liste.
     *
     * @param objectiveList (ObjectiveList) : Liste des objectifs à distribuer aux tuiles.
     */
    public void setObjective(ObjectiveList objectiveList) throws IOException {
        // Mélange les tuiles de la liste pour une répartition aléatoire des objectifs
        Collections.shuffle(_tileList);

        for (Objective o : objectiveList.getList()) {
            _tileList.get(0).setObjective(o); // Get a random tile
            _tileList.remove(0);
        }
    }
}
