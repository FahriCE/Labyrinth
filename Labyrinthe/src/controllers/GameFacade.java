package controllers;

import models.Labyrinth;

import java.io.IOException;

public class GameFacade {

    private GameSetUp gameSetUp; // Objet pour configurer le jeu

    /**
     * Constructeur : Initialise la façade du jeu, qui appelle toutes les étapes d'initialisation du jeu.
     * Donc cela inclut juste la création d'une instance de GameSetUp
     */
    public GameFacade() throws IOException, InterruptedException {
        this.gameSetUp = new GameSetUp();
    }

    /**
     * Procédure :  Permet de lancer toutes les étapes nécessaires pour démarrer le jeu.
     * Ici elle initialise le labyrinthe en appelant la méthode getInstance() de la classe Labyrinth.
     */
    public void startGame() throws IOException {
        Labyrinth.getInstance();
    }
}
