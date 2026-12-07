package treasurehunt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class StartPanel extends JPanel {

    private final JLabel title;
    private final JLabel message;
    private final JButton startButton;

    public StartPanel(GameFrame frame) {

        setLayout(null);
        setBackground(new Color(0, 0, 80));

        title = new JLabel("TREASURE HUNT", SwingConstants.CENTER);
        title.setFont(new Font("DialogInput", Font.BOLD, 56));
        title.setForeground(Color.YELLOW);
        add(title);
        message = new JLabel("Find the treasure in every level!", SwingConstants.CENTER);
        message.setFont(new Font("DialogInput", Font.PLAIN, 22));
        message.setForeground(Color.WHITE);
        add(message);
        startButton = new JButton("Start");
        startButton.setFont(new Font("DialogInput", Font.BOLD, 18));
        startButton.setBackground(Color.ORANGE);
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);
        add(startButton);

        startButton.addActionListener(e -> {
            frame.showPanel(new GamePanel(frame, new Level1()));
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
        int btnW = 200;
        int btnH = 50;

        int startY = h / 2 - 120;

        title.setBounds(0, startY, w, titleH);
        message.setBounds(0, startY + titleH + 10, w, msgH);
        startButton.setBounds((w - btnW) / 2, startY + titleH + msgH + 40, btnW, btnH);
    }
}
