package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Level3 extends Level {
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
            "#.......................#",
            "#.................###D###",
            "#.................#.....#",
            "#.................#.....#",
            "#.................#.....#",
            "#.................#.....#",
            "#.................#.....#",
            "#########################"
    };

    private static final int TILE = 32;
    private static final int KEY_X = 3 * TILE;
    private static final int KEY_Y = 16 * TILE;
    private boolean hasKey = false;
    private Guard guard;
    private BufferedImage sandSprite;
    private BufferedImage bushSprite;
    private BufferedImage keySprite;
    private BufferedImage doorSprite;

    public Level3() {

        super(3, 32, 32, 21 * TILE, 14 * TILE);
        loadImages();


        guard = new Guard(8 * TILE, 15 * TILE, 2 * TILE, 14 * TILE);
    }

    private void loadImages() {
        try {
            URL sandURL = getClass().getResource("/images/sand.png");
            URL bushURL = getClass().getResource("/images/bush.png");
            URL keyURL = getClass().getResource("/images/key.png");
            URL doorURL = getClass().getResource("/images/door.png");

            if (sandURL != null) {
                sandSprite = ImageIO.read(sandURL);
            }
            if (bushURL != null) {
                bushSprite = ImageIO.read(bushURL);
            }
            if (keyURL != null) {
                keySprite = ImageIO.read(keyURL);
            }
            if (doorURL != null) {
                doorSprite = ImageIO.read(doorURL);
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
                char tile = MAP[row].charAt(col);


                if (sandSprite != null) {
                    g.drawImage(sandSprite, x, y, tileSize, tileSize, null);
                } else {
                    g.setColor(new Color(237, 201, 120));
                    g.fillRect(x, y, tileSize, tileSize);
                }

                if (tile == '#') {
                    if (bushSprite != null) {
                        g.drawImage(bushSprite, x, y, tileSize, tileSize, null);
                    } else {
                        g.setColor(new Color(20, 100, 20));
                        g.fillRect(x, y, tileSize, tileSize);
                    }
                }


                if (tile == 'D' && !hasKey) {
                    if (doorSprite != null) {
                        g.drawImage(doorSprite, x, y, tileSize, tileSize, null);
                    } else {
                        g.setColor(new Color(110, 60, 20));
                        g.fillRect(x, y, tileSize, tileSize);
                        g.setColor(Color.YELLOW);
                        g.fillOval(x + 20, y + 12, 6, 6);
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

        char tile = MAP[row].charAt(col);

        if (tile == '#') {
            return true;
        }
        if (tile == 'D') {
            return !hasKey;
        }
        return false;
    }


    @Override
    public void onPlayerMoved(Player player) {
        if (!hasKey && player.getX() == KEY_X && player.getY() == KEY_Y) {
            hasKey = true;
        }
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
        if (!hasKey) {
            if (keySprite != null) {
                g.drawImage(keySprite, KEY_X, KEY_Y, TILE, TILE, null);
            } else {
                g.setColor(Color.YELLOW);
                g.fillOval(KEY_X + 6, KEY_Y + 6, 20, 20);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Key: " + (hasKey ? "Yes" : "No"), 150, 30);
    }

@Override
public void reset() {
    hasKey = false;
    guard.reset();
}


}