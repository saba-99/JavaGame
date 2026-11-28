package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    GameFrame() {

        this.setTitle("Treasure Hunt");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(null);
        this.setLocationRelativeTo(null);
        showPanel(new StartPanel(this));
       this.pack();
        this.setVisible(true);


    }
public void showPanel(JPanel panel) {
        this.setContentPane(panel);
        this.revalidate();
        this.repaint();
}
}
