
package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Level {

    private int levelNumber;

    private int startX;
    private int startY;

    private int treasureX;
    private int treasureY;

    private BufferedImage treasureSprite;


    public Level(int levelNumber, int startX, int startY,
                 int treasureX, int treasureY) {

        this.levelNumber = levelNumber;

        this.startX = startX;
        this.startY = startY;

        this.treasureX = treasureX;
        this.treasureY = treasureY;

        loadTreasureSprite();
    }
    public void drawMap(Graphics g, int width, int height, int tileSize) {
    }
public void loadTreasureSprite() {
    try {
        URL imageUrl = getClass().getResource("/images/treasure_gold.png");
        if (imageUrl != null) {
            treasureSprite = ImageIO.read(imageUrl);
        } else {
            System.err.println("Error: could not load /images/treasure_gold.png");
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}

    public void drawTreasure(Graphics g, int size) {
        if (treasureSprite != null) {
            g.drawImage(treasureSprite, treasureX, treasureY, size, size, null);
        } else {

            g.fillRect(treasureX, treasureY, size, size);
        }
    }
    public boolean isTreasureCollected(Player player) {

        return player.getX() == treasureX &&
                player.getY() == treasureY;
    }

    public boolean isWall(int x, int y) {
        return false;
    }


    public void update() {
    }

    public boolean isPlayerCaught(Player player) {
        return false;
    }

public void reset (){

}
    public void drawExtras(Graphics g) {
    }


    public void onPlayerMoved(Player player) {
    }
    public Level getNextLevel() {
        return null;
    }
    public int getLevelNumber() {
        return levelNumber;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public int getTreasureX() {
        return treasureX;
    }

    public int getTreasureY() {
        return treasureY;
    }
}
