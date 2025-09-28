package views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

import models.players.Player;
import models.strategies.*;
import models.tiles.Tile;

/**
 * Classe UI qui représente l'interface utilisateur du jeu Labyrinthe.
 * Elle gère l'affichage de la grille de tuiles, des joueurs et des objectifs.
 */
public class UI extends JFrame {

    private JPanel panelFullScreen; // Panel TOUT
    private JPanel panelMain;
    private Tile[][] _tileGrid;
    GridBagConstraints _gbc = new GridBagConstraints();
    private List<Player> _playerList;
    private int _playerTurn=0;
    private Boolean _isHandTilePlaced=false;
    private Tile _handTile;
    private final String _upArrow ="Labyrinthe/ressources/img/game/UpArrow.png";
    private final String _downArrow ="Labyrinthe/ressources/img/game/DownArrow.png";
    private final String _leftArrow ="Labyrinthe/ressources/img/game/LeftArrow.png";
    private final String _rightArrow = "Labyrinthe/ressources/img/game/RightArrow.png";
    private JButton _moveUpButton;
    private JButton _moveDownButton;
    private JButton _moveLeftButton;
    private JButton _moveRightButton;

    /**
     * Constructeur : Initialise l'interface utilisateur.
     *
     * @param tileGrid La grille de tuiles.
     * @param handTile La tuile en main.
     * @param playerList La liste des joueurs.
     */
    public UI(Tile[][] tileGrid, Tile handTile, List<Player> playerList) throws IOException {

        super("Labyrinthe");
        this._tileGrid = tileGrid;
        this._handTile = handTile;
        this._playerList = playerList;
        panelFullScreen = new JPanel(new GridBagLayout()){
            private Image bg = new ImageIcon("Labyrinthe/ressources/img/game/BG.png").getImage();
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        _gbc.gridwidth = 1;
        _gbc.gridheight = 1;
        _gbc.fill = GridBagConstraints.BOTH;


        setSize(1300,900);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(panelFullScreen);

        playerArrowSetup();
        playerArrowActionSetup();
        createArrowPanel();
        setVisible(true);
        updateUI();

    }

    /**
     * Procédure : Configure les boutons de flèches pour déplacer les joueurs.
     */
    public void playerArrowSetup(){
        this._moveUpButton = new JButton(new ImageIcon(_upArrow));
        this._moveDownButton = new JButton(new ImageIcon(_downArrow));
        this._moveLeftButton = new JButton(new ImageIcon(_leftArrow));
        this._moveRightButton = new JButton(new ImageIcon(_rightArrow));

        //************************************************
        // PLAYER ARROW
        //************************************************
        //UP Arrow
        this._gbc.gridx = 12;
        this._gbc.gridy = 6;
        this._moveUpButton.setContentAreaFilled(false);
        panelFullScreen.add(_moveUpButton,_gbc);

        //Down Arrow
        this._gbc.gridx = 12;
        this._gbc.gridy = 8;
        this._moveDownButton.setContentAreaFilled(false);
        panelFullScreen.add(_moveDownButton,_gbc);

        //Left Arrow
        this._gbc.gridx = 11;
        this._gbc.gridy = 7;
        this._moveLeftButton.setContentAreaFilled(false);
        panelFullScreen.add(_moveLeftButton,_gbc);

        //Right Arrow
        this._gbc.gridx = 13;
        this._gbc.gridy = 7;
        this._moveRightButton.setContentAreaFilled(false);
        panelFullScreen.add(_moveRightButton,_gbc);
    }

    /**
     * Procédure : Configure les actions des boutons de flèches pour déplacer les joueurs.
     */
    public void playerArrowActionSetup(){
        _moveUpButton.setEnabled(false);
        _moveLeftButton.setEnabled(false);
        _moveRightButton.setEnabled(false);
        _moveDownButton.setEnabled(false);
        for (ActionListener listener : _moveUpButton.getActionListeners()) {
            _moveUpButton.removeActionListener(listener);
        }
        for (ActionListener listener : _moveDownButton.getActionListeners()) {
            _moveDownButton.removeActionListener(listener);
        }
        for (ActionListener listener : _moveLeftButton.getActionListeners()) {
            _moveLeftButton.removeActionListener(listener);
        }
        for (ActionListener listener : _moveRightButton.getActionListeners()) {
            _moveRightButton.removeActionListener(listener);
        }

        this._moveUpButton.addActionListener(actionEvent->{
            //Strategy
            MovementStrategy moveUp = new MoveUpStrategy();
            moveUp.movePlayer(_playerList, _playerTurn, _tileGrid, this);
        });
        this._moveDownButton.addActionListener(actionEvent->{
            //Strategy
            MovementStrategy moveDown = new MoveDownStrategy();
            moveDown.movePlayer(_playerList, _playerTurn, _tileGrid, this);
        });
        this._moveLeftButton.addActionListener(actionEvent->{
            //Strategy
            MovementStrategy moveLeft = new MoveLeftStrategy();
            moveLeft.movePlayer(_playerList, _playerTurn, _tileGrid, this);
        });
        this._moveRightButton.addActionListener(actionEvent->{
            //Strategy
            MovementStrategy moveRight = new MoveRightStrategy();
            moveRight.movePlayer(_playerList, _playerTurn, _tileGrid, this);
        });
    }

    /**
     * Procédure : Crée le panneau des flèches pour déplacer les tuiles et les joueurs.
     */
    private void createArrowPanel() throws IOException {

        //************************************************
        // ROTATE ARROW
        //************************************************
        JButton rotate = new JButton(new ImageIcon("Labyrinthe/ressources/img/game/Rotate_Button.png"));
        rotate.setContentAreaFilled(false);

        _gbc.gridx = 12;
        _gbc.gridy = 4;
        panelFullScreen.add(rotate, _gbc);

        rotate.addActionListener(actionEvent -> {
            try {
                this._handTile.rotateClockwiseTile();
                updateUI();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        //************************************************
        // GRID ARROW
        //************************************************
        for (int i = 3; i < 9; i += 2) {
            //TOP OF THE GRID
            JButton btnUpArrow = new JButton(new ImageIcon(_downArrow));
            btnUpArrow.setContentAreaFilled(false);
            _gbc.gridx = i;
            _gbc.gridy = 0;
            int x = i - 2;
            panelFullScreen.add(btnUpArrow, _gbc);

            //BOTTOM OF THE GRID
            JButton btnDownArrow = new JButton(new ImageIcon(_upArrow));
            btnDownArrow.setContentAreaFilled(false);
            _gbc.gridx = i;
            _gbc.gridy = 9;
            int z = i - 2;
            panelFullScreen.add(btnDownArrow, _gbc);

            //EVENT TOP OF GRID
            btnUpArrow.addActionListener(actionEvent -> {

                if (!_isHandTilePlaced) { //Limit one tile place per turn
                    for (Component c : panelFullScreen.getComponents()){
                        if(c instanceof JButton){
                            c.setEnabled(true);
                        }
                    }
                    this._isHandTilePlaced = true;

                    // Design Pattern Strategy
                    MovementStrategy moveTileUp = new MoveUpStrategy();
                    try {
                        moveTileUp.moveTile(_tileGrid, _handTile, x, this);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    btnDownArrow.setEnabled(false);
                }
            });

            //EVENT BOT OF GRID
            panelFullScreen.add(btnDownArrow, _gbc);
            btnDownArrow.addActionListener(actionEvent -> {

                if (!_isHandTilePlaced) {
                    for (Component c : panelFullScreen.getComponents()){
                        if(c instanceof JButton){
                            c.setEnabled(true);
                        }
                    }
                    this._isHandTilePlaced = true;

                    //Strategy
                    MovementStrategy moveTileDown = new MoveDownStrategy();
                    try {
                        moveTileDown.moveTile(_tileGrid, _handTile, z, this);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    btnUpArrow.setEnabled(false);
                }
            });
        }
        for (int i = 3; i < 9; i += 2) {
            //LEFT OF GRID
            JButton btnLeftArrow = new JButton(new ImageIcon(_rightArrow));
            btnLeftArrow.setContentAreaFilled(false);
            _gbc.gridx = 0;
            _gbc.gridy = i;
            int x = i - 2;
            panelFullScreen.add(btnLeftArrow, _gbc);

            //RIGHT OF GRID
            JButton btnRightArrow = new JButton(new ImageIcon(_leftArrow));
            btnRightArrow.setContentAreaFilled(false);
            _gbc.gridx = 9;
            _gbc.gridy = i;
            int z = i - 2;
            panelFullScreen.add(btnRightArrow, _gbc);

            //EVENT LEFT OF GRID
            btnLeftArrow.addActionListener(actionEvent -> {
                if (!_isHandTilePlaced) {
                    for (Component c : panelFullScreen.getComponents()){
                        if(c instanceof JButton){
                            c.setEnabled(true);
                        }
                    }
                    this._isHandTilePlaced = true;
                    MovementStrategy moveTileLeft = new MoveLeftStrategy();
                    try {
                        moveTileLeft.moveTile(_tileGrid, _handTile, x, this);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    btnRightArrow.setEnabled(false);
                }
            });

            //EVENT RIGHT OF GRID
            btnRightArrow.addActionListener(actionEvent -> {
                if (!_isHandTilePlaced) {
                    for (Component c : panelFullScreen.getComponents()){
                        if(c instanceof JButton){
                            c.setEnabled(true);
                        }
                    }
                    this._isHandTilePlaced = true;
                    MovementStrategy moveTileRight = new MoveRightStrategy();
                    try {
                        moveTileRight.moveTile(_tileGrid, _handTile, z, this);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    btnLeftArrow.setEnabled(false);
                }
            });
        }
    }

    /**
     * Met à jour l'affichage de l'interface utilisateur avec la grille de tuiles.
     *
     */
    public void updateUI() throws IOException {

        for (Component c : panelFullScreen.getComponents()) {
            if (c instanceof JLabel) {
                panelFullScreen.remove(c);
            }
        }
        JLabel space = new JLabel();
        _gbc.gridx=10;
        _gbc.gridy=3;
        space.setText("                             ");
        panelFullScreen.add(space,_gbc);


        //*************************************
        //TILE INITIALISE
        //*************************************
        for(int i = 0; i < 7; i++){
            for(int j = 0; j < 7; j++){
                _gbc.gridx = j+2;
                _gbc.gridy = i+2;

                // Crée une icône à partir de l'image de la tuile et l'ajoute au panel
                Tile currentTile = this._tileGrid[i][j]; // Capture the current tile
                JLabel tile = new JLabel(new ImageIcon(currentTile.getImage()));
                panelFullScreen.add(tile,_gbc);
            }
        }

        //*************************************
        //HAND TILE INITIALISE
        //*************************************
        _gbc.gridx=12;
        _gbc.gridy=3;
        JLabel handTile = new JLabel(new ImageIcon(_handTile.getImage()));
        panelFullScreen.add(handTile,_gbc);

        //*************************************
        //OBJECTIVE INITIALISE
        //*************************************
        _gbc.gridx=12;
        _gbc.gridy=2;
        JLabel objective = new JLabel(new ImageIcon(_playerList.get(_playerTurn).getCurrentObjective().getImage()));
        panelFullScreen.add(objective,_gbc);

        // Ajout Label "Objectif Actuel"
        JLabel objectifLabel = new JLabel("Objectif actuel");
        _gbc.gridx = 12;
        _gbc.gridy = 1;
        panelFullScreen.add(objectifLabel, _gbc);
        objectifLabel.setForeground(Color.white);

        //Joueur actuel
        _gbc.gridx=12;
        _gbc.gridy=7;
        JLabel player = new JLabel(new ImageIcon(_playerList.get(_playerTurn).getImagePath()));
        panelFullScreen.add(player,_gbc);

        //Objective Restant
        _gbc.gridx = 11;
        _gbc.gridy = 6;
        JLabel countObjectiveLeft = new JLabel();
        countObjectiveLeft.setText("Objective Left : " + _playerList.get(_playerTurn).getObjectivesLeftCount());
        panelFullScreen.add(countObjectiveLeft,_gbc);
        countObjectiveLeft.setForeground(Color.white);

        //Objective capturé
        _gbc.gridx = 11;
        _gbc.gridy = 8;
        JLabel countObjectiveGot = new JLabel();
        countObjectiveGot.setText("Objective Got : " + (6-_playerList.get(_playerTurn).getObjectivesLeft().size()));
        panelFullScreen.add(countObjectiveGot,_gbc);
        countObjectiveGot.setForeground(Color.white);

        //*************************************
        //END ROUND INITIALISE
        //*************************************
        _gbc.gridx=12;
        _gbc.gridy=9;
        JButton endRound = new JButton(new ImageIcon("Labyrinthe/ressources/img/game/endRound.png"));
        panelFullScreen.add(endRound,_gbc);
        endRound.addActionListener(ActionEvent->{
            nextRound();
        });


        //*************************************
        // Actualise le contenu du panel
        //*************************************
        panelFullScreen.revalidate();
        panelFullScreen.repaint();
    }

    /**
     * Procédure : Passe au tour suivant.
     */
    public void nextRound(){
        this._playerTurn++;
        this._isHandTilePlaced=false;

        playerArrowActionSetup();

        if(this._playerTurn ==4)
            _playerTurn=0;

        try {
            updateUI();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Méthodes pour set les attributs privés
    public void setHandTile(Tile temp) {
        this._handTile = temp;
    }

    public void setTileGrid(Tile[][] tileGrid) {
        this._tileGrid = tileGrid;
    }

    public void setPlayerList(List<Player> playerList) {
        this._playerList = playerList;
    }
}
