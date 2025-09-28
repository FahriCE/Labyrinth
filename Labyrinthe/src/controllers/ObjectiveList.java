package controllers;

import models.objectives.Objective;
import models.players.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static controllers.GameSetUp.loadTxt;

public class ObjectiveList {

    // Liste des noms des objectifs chargée à partir d'un fichier texte
    private final List<String> _objectivesNames = loadTxt("Labyrinthe/ressources/config/objectiveNames.txt");

    // Liste globale contenant les instances des objectifs créés.
    private ArrayList<Objective> _objectiveList;

    /**
     * Constructeur : Initialise une nouvelle liste vide d'objectifs.
     */
    public ObjectiveList(){
        _objectiveList = new ArrayList<>();
    }

    /**
     * Procédure : Associe des objectifs aléatoires à chaque joueur.
     * Chaque joueur reçoit une liste d'objectifs (6 objectifs par joueur) avec un nom choisis au hasard.
     *
     * @param players (List<Player>) : Liste des joueurs auxquels attribuer des objectifs.
     */
    public void setObjectivesNames(List<Player> players) {

        Random rnd = new Random();

        for (Player player : players) {
            List<Objective> playerObjectives = new ArrayList<>(); // Liste temporaire pour les objectifs du joueur

            for (int i = 0; i < 6; i++) {
                // Sélection d'un nom d'objectif au hasard
                int indexObjective = rnd.nextInt(_objectivesNames.size());
                String objectiveName = _objectivesNames.get(indexObjective);
                Objective objective = new Objective(objectiveName);
                _objectivesNames.remove(objectiveName);

                // Ajout de l'objectif à la liste du joueur et à la liste globale
                playerObjectives.add(objective);
                this._objectiveList.add(objective);
            }

            // Ajout des objectifs à la liste des objectifs restants du joueur
            player.getObjectivesLeft().addAll(playerObjectives);
        }
    }

    /**
     * Fonction : Retourne la liste globale des objectifs.
     *
     * @return (ArrayList<Objective>) : Liste des objectifs.
     */
    public ArrayList<Objective> getList(){
        return this._objectiveList;
    }
}
