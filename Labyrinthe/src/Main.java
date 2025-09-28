import controllers.GameFacade;
import controllers.GameSetUp;
import views.EndScene;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        GameFacade gameFacade = new GameFacade();

        gameFacade.startGame();
    }
}