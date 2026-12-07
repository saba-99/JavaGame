package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Guard {

    private final int SIZE = 32;

    private int x;
    private final int y;
    private final int leftX;
    private final int rightX;
    private final int startX;
    private int direction = 1;

    private BufferedImage sprite;

    public Guard(int startX, int y, int leftX, int rightX) {
        this.x = startX;
        this.startX = startX;
        this.y = y;
        this.leftX = leftX;
        this.rightX = rightX;
        loadSprite();
    }

    private void loadSprite() {
        try {
            URL imageUrl = getClass().getResource("/images/guard.png");
            if (imageUrl != null) {
                sprite = ImageIO.read(imageUrl);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void patrol() {
        x += direction * SIZE;

        if (x >= rightX) {
            x = rightX;
            direction = -1;
        } else if (x <= leftX) {
            x = leftX;
            direction = 1;
        }
    }
    public void reset() {
        x = startX;
        direction = 1;
    }

    public boolean catches(Player player) {
        return Math.abs(player.getX() - x) < SIZE
                && Math.abs(player.getY() - y) < SIZE;
    }

    public void draw(Graphics g) {
        if (sprite != null) {
            g.drawImage(sprite, x, y, SIZE, SIZE, null);
        } else {
            g.setColor(Color.RED);
            g.fillRect(x, y, SIZE, SIZE);
        }
    }
}