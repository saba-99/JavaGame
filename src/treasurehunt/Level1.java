package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Level1 extends Level{

     private BufferedImage sandSprite;
     private BufferedImage bushSprite;
      public Level1(){
     super(1, 32, 32, 672, 416);
 loadImages();
      }
private void loadImages(){
         try {
             URL sandURL = getClass().getResource("/images/sand.png");
             URL bushURL = getClass().getResource("/images/bush.png");

             if (sandURL != null) {
                 sandSprite = ImageIO.read(sandURL);
             }

             if (bushURL != null) {
                 bushSprite = ImageIO.read(bushURL);
             }
         } catch (IOException e) {
             e.printStackTrace();
         }
     }

     @Override
     public void drawMap(Graphics g, int width, int height, int tileSize) {

         int columns = (width + tileSize - 1) / tileSize;
         int rows = (height + tileSize - 1) / tileSize;

         for (int row = 0; row < rows; row++) {

             for (int col = 0; col < columns; col++) {

                 int x = col * tileSize;
                 int y = row * tileSize;

                 if (sandSprite != null) {
                     g.drawImage(sandSprite, x, y,
                             tileSize, tileSize, null);
                 }

                 if (row == 0 || row == rows - 1 ||
                         col == 0 || col == columns - 1) {

                     if (bushSprite != null) {
                         g.drawImage(bushSprite, x, y,
                                 tileSize, tileSize, null);
                     }
                 }
             }
         }
     }
    @Override
    public Level getNextLevel() {
        return new Level2();
    }
 }