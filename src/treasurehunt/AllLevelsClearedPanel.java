
package treasurehunt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class AllLevelsClearedPanel extends JPanel {

    private final JLabel title;
    private final JLabel message;
    private final JButton homeButton;

    public AllLevelsClearedPanel(GameFrame frame) {

        setLayout(null);
        setBackground(Color.decode("#000050"));

        title = new JLabel("ALL LEVELS CLEARED!", SwingConstants.CENTER);
        title.setFont(new Font("DialogInput", Font.BOLD, 48));
        title.setForeground(Color.YELLOW);
        add(title);

        message = new JLabel("Congratulations! You found all the treasures!", SwingConstants.CENTER);
        message.setFont(new Font("DialogInput", Font.PLAIN, 22));
        message.setForeground(Color.WHITE);
        add(message);
        homeButton = new JButton("Back to Home");
        homeButton.setFont(new Font("DialogInput", Font.BOLD, 18));
        homeButton.setBackground(Color.YELLOW);
        homeButton.setForeground(Color.decode("#000050"));
        homeButton.setFocusPainted(false);
        add(homeButton);

        homeButton.addActionListener(e -> {
            frame.showPanel(new StartPanel(frame));
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                layoutComponents();
            }
        });
    }

    private void layoutComponents() {

        int w = getWidth();
        int h = getHeight();

        int titleH = 80;
        int msgH = 40;
        int btnW = 220;
        int btnH = 50;

        int startY = h / 2 - 120;

        title.setBounds(0, startY, w, titleH);
        message.setBounds(0, startY + titleH + 10, w, msgH);
        homeButton.setBounds(
                (w - btnW) / 2,
                startY + titleH + msgH + 40,
                btnW,
                btnH
        );
    }
}
