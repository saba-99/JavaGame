package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class caughtPanel extends JPanel {

    private GameFrame frame;
    private Level level;

    private Color navybg = Color.decode("#000050");
    private Color orange = Color.decode("#FFA525");

    public caughtPanel(GameFrame frame, Level level) {

        this.frame = frame;
        this.level = level;

        setLayout(null);
        setBackground(navybg);

        JLabel title = new JLabel("CAUGHT!", SwingConstants.CENTER);
        title.setFont(new Font("DialogInput", Font.BOLD, 65));
        title.setForeground(Color.RED);
        title.setBounds(200, 150, 400, 90);
        add(title);
        JLabel message = new JLabel("The guard caught you!", SwingConstants.CENTER);
        message.setFont(new Font("DialogInput", Font.BOLD, 25));
        message.setForeground(Color.WHITE);
        message.setBounds(200, 250, 400, 50);
        add(message);
        JButton retry = new JButton("RETRY");
        retry.setFont(new Font("DialogInput", Font.BOLD, 22));
        retry.setBackground(orange);
        retry.setForeground(navybg);
        retry.setBounds(300, 350, 200, 55);
        retry.setFocusPainted(false);

        retry.addActionListener(e -> {
            level.reset();
            frame.showPanel(new GamePanel(frame, level));
        });

        add(retry);
    }
}