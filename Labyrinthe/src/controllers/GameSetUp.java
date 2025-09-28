package controllers;

import models.Labyrinth;
import models.objectives.Objective;
import models.players.Player;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameSetUp {
    List<Player> _playerList ; // Liste des joueurs

    /**
     * Constructeur : Initialise les données nécessaires au jeu.
     * Cette initialisation comprend :
     * - La création ou l'accès à une instance unique du Labyrinthe.
     * - La configuration des éléments nécessaires avant le début de la partie.
     */
    public GameSetUp() throws IOException, InterruptedException {

        // Initialisation du labyrinthe
        Labyrinth.getInstance();
    }



    /**
     * Fonction : Charge les noms des objectifs à partir d'un fichier texte.
     * Le fichier doit contenir un nom par ligne.
     *
     * @param txt (String) : Chemin du fichier contenant la liste des noms des objectifs.
     * @return targetName (List<String>) : La liste des noms des objectifs.
     */
    public static List<String> loadTxt(String txt) {
        List<String> targetName = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(txt))) {
            String line;
            while((line = br.readLine()) != null) {
                targetName.add(line);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        return targetName;
    }
}
