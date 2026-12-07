package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    GameFrame() {

        this.setTitle("Treasure Hunt");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);


        showPanel(new StartPanel(this));
       this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);


    }
public void showPanel(JPanel panel) {
        panel.setPreferredSize(new Dimension(800, 608));
        this.setContentPane(panel);
        this.revalidate();
        this.repaint();
}
}
