package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Level2 extends Level {

    private static final String[] MAP = {
            "#########################",
            "#.......................#",
            "#.......................#",
            "#..####.......####......#",
            "#..####.......####......#",
            "#.......................#",
            "#.......................#",
            "#.......####..####......#",
            "#.......####..####......#",
            "#.......................#",
            "#.......................#",
            "#..####.......####......#",
            "#..####.......####......#",
            "#.......................#",
            "#.......................#",
            "#.......................#",
            "#.......................#",
            "#.......................#",
            "#########################"
    };

    private static final int TILE = 32;

    private BufferedImage sandSprite;
    private BufferedImage bushSprite;
    private Guard guard;

    public Level2() {

        super(2, 32, 32, 22 * TILE, 16 * TILE);
        loadImages();


        guard = new Guard(18 * TILE, 15 * TILE, 18 * TILE, 23 * TILE);
    }

    private void loadImages() {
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
        for (int row = 0; row < MAP.length; row++) {
            for (int col = 0; col < MAP[row].length(); col++) {

                int x = col * tileSize;
                int y = row * tileSize;

                if (sandSprite != null) {
                    g.drawImage(sandSprite, x, y, tileSize, tileSize, null);
                } else {
                    g.setColor(new Color(237, 201, 120));
                    g.fillRect(x, y, tileSize, tileSize);
                }

                if (MAP[row].charAt(col) == '#') {
                    if (bushSprite != null) {
                        g.drawImage(bushSprite, x, y, tileSize, tileSize, null);
                    } else {
                        g.setColor(new Color(20, 100, 20));
                        g.fillRect(x, y, tileSize, tileSize);
                    }
                }
            }
        }
    }

    @Override
    public boolean isWall(int x, int y) {
        int col = x / TILE;
        int row = y / TILE;

        if (row < 0 || row >= MAP.length || col < 0 || col >= MAP[row].length()) {
            return true;
        }
        return MAP[row].charAt(col) == '#';
    }

    @Override
    public void update() {
        guard.patrol();
    }

    @Override
    public boolean isPlayerCaught(Player player) {
        return guard.catches(player);
    }

    @Override
    public void drawExtras(Graphics g) {
        guard.draw(g);
    }
    @Override
    public Level getNextLevel() {
        return new Level3();
    }
}