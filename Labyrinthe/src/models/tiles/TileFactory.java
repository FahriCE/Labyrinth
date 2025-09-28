package models.tiles;

import java.io.IOException;

/**
 * Classe TileFactory qui est responsable de la création d'instances de tuiles.
 * Elle utilise le motif de conception "Factory" pour encapsuler la logique de création des tuiles.
 */
public class TileFactory {

    /**
     * Fonction : Crée une instance de TileT.
     *
     * @return (Tile) : Une nouvelle instance de TileT.
     */
    public Tile createT() throws IOException { return new TileT(); }

    /**
     * Fonction : Crée une instance de TileAngle.
     *
     * @return (Tile) : Une nouvelle instance de TileAngle.
     */
    public Tile createAngle() throws IOException { return new TileAngle(); }

    /**
     * Fonction : Crée une instance de TileStraight.
     *
     * @return (Tile) : Une nouvelle instance de TileStraight.
     * @throws IOException Si une erreur d'entrée/sortie se produit lors de la création de la tuile.
     */
    public Tile createStraight() throws IOException { return new TileStraight(); }
}
