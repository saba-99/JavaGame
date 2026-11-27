package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    GameFrame() {

        this.setTitle("Treasure Hunt");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(800, 600);
        this.setBackground(Color.white);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        StartPanel StartPanel = new StartPanel(this);
        this.add(StartPanel);
        this.setVisible(true);


    }

}
