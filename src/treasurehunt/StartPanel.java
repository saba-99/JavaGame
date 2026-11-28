package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {

    public static final int PANEL_WIDTH = 800;
    public static final int PANEL_HEIGHT = 600;
    private static final Color navybg = Color.decode("#000050");
    private static final Color lightOrange = Color.decode("#FFA525");

    public StartPanel(GameFrame Frame) {

        setLayout(null);
        setBackground(navybg);
        setPreferredSize(new Dimension(800, 608));
        setBounds(0, 0, PANEL_WIDTH, PANEL_HEIGHT);

        int titlewidth = 640;
        int titleheight = 80;
        int titleX = (PANEL_WIDTH - titlewidth) / 2;

        JLabel title = new JLabel("Treasure Hunt", SwingConstants.CENTER);
        title.setForeground(lightOrange);
        title.setFont(new Font("DialogInput", Font.BOLD, titleheight));
    title.setBounds(titleX, 140, titlewidth, titleheight);
    add(title);

    int buttonwidth = 220;
    int buttonheight = 50;
    int buttonX = (PANEL_WIDTH - buttonwidth) / 2;
    JButton button = new JButton("Start");
    button.setFont(new Font("DialogInput", Font.BOLD, buttonheight));
    button.setForeground(lightOrange);
    button.setBackground(navybg);
    button.setBorderPainted(false);
    button.setFocusable(false);
    button.setBounds(buttonX, 270, buttonwidth, buttonheight);
button.addActionListener(e -> {
    Level level1 = new Level1();
    Frame.showPanel(new GamePanel(Frame, level1));

});
        add(button);
    }
}
