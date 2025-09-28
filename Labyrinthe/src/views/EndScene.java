package views;

import controllers.GameSetUp;
import controllers.TileList;
import models.Labyrinth;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Classe EndScene qui représente l'écran de fin de jeu.
 * Elle affiche le gagnant et propose un bouton pour redémarrer le jeu.
 */
public class EndScene extends JFrame {
    private JLabel winnerIcon;
    private JButton restartButton;
    private JLabel winText;

    /**
     * Constructeur de la classe EndScene.
     *
     * @param winner (BufferedImage) : L'image du gagnant à afficher.
     */
    public EndScene(BufferedImage winner) {
        // Set up the JFrame
        super("Fin de la partie");

        this.setSize(300, 200);

        // Center the window
        this.setLocationRelativeTo(null);

        //Win Text
        this.winText.setText("GG WP!!! YOU WON!!!");
        this.winText.setHorizontalAlignment(SwingConstants.CENTER);

        this.add(winText);


        //Winner Icon
        this.winnerIcon.setIcon(new ImageIcon(winner));
        this.add(winnerIcon, "North");

        this.add(restartButton, "South");


        restartButton.addActionListener(actionEvent->{
            // Start a new game setup
            try {
                Labyrinth.getInstance().resetLabyrinth();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            // Close the EndScene window after button click
            this.dispose();  // Close the current window
        });

        this.setVisible(true);
    }
}
