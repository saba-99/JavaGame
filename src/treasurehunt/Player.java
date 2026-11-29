package treasurehunt;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Player {

        private int x;
        private int y;

        private BufferedImage sprite;


        private final int SIZE = 32;

        public Player(int x, int y) {

            this.x = x;
            this.y = y;
            loadSprite();
        }
         private void loadSprite(){
            try{
                URL imageUrl = getClass().getResource("/images/player.png");
                if(imageUrl != null){
                    sprite = ImageIO.read(imageUrl);
                }
                else {
                    IO.println("Error: could not load image");

                }
            }catch (IOException e){
                e.printStackTrace();
            }
         }
        public void move(int dx, int dy, int panelWidth, int panelHeight) {

            int newX = x + dx;
            int newY = y + dy;


            if (newX >= 32 && newX <= panelWidth - 32&&
                    newY >= 32 && newY <= panelHeight - 32) {

                x = newX;
                y = newY;
            }
        }

        public void draw(Graphics g) {
            if (sprite != null) {
                g.drawImage(sprite, x, y, SIZE, SIZE, null);
            } else {

                g.setColor(Color.CYAN);
                g.fillRect(x, y, SIZE, SIZE);
            }
        }
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getSize() {
            return SIZE;
        }
    }


