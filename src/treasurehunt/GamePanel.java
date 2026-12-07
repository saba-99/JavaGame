package treasurehunt;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private GameFrame frame;

    private Player player;
    private Level level;

    private final int MOVE = 32;

    private final Color navybg = Color.decode("#000050");

    private boolean completed = false;
    private Timer gameTimer;

    public GamePanel(GameFrame frame, Level level) {

        this.frame = frame;
        this.level = level;

        player = new Player(level.getStartX(), level.getStartY());
        setPreferredSize(new Dimension(800, 608));
        setBackground(navybg);

        setupControls();


        gameTimer = new Timer(400, e -> {
            level.update();
            checkGuard();
            repaint();
        });
        gameTimer.start();
    }

    private void setupControls() {
        bindKey("UP", "moveUp", 0, -MOVE);
        bindKey("DOWN", "moveDown", 0, MOVE);
        bindKey("LEFT", "moveLeft", -MOVE, 0);
        bindKey("RIGHT", "moveRight", MOVE, 0);
    }

    private void bindKey(String key, String actionName, int dx, int dy) {

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(key), actionName);

        getActionMap().put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                movePlayer(dx, dy);
            }
        });
    }

    private void movePlayer(int dx, int dy) {

        if (completed) {
            return;
        }

        int oldX = player.getX();
        int oldY = player.getY();

        player.move(dx, dy, getWidth(), getHeight());



        if (level.isWall(player.getX(), player.getY())) {
            player.setPosition(oldX, oldY);
        }

        if (level.isWall(player.getX(), player.getY())) {
            player.setPosition(oldX, oldY);
        }

        level.onPlayerMoved(player);

        if (level.isTreasureCollected(player)) {
            completed = true;
            gameTimer.stop();

            Level next = level.getNextLevel();
            if (next != null) {
                frame.showPanel(new LevelPanel(frame, next));
            } else {
               frame.showPanel(new AllLevelsClearedPanel(frame));
            }

        }

        checkGuard();
        repaint();
    }

    private void checkGuard() {
        if (completed || !level.isPlayerCaught(player)) {
            return;
        }
        completed = true;
        gameTimer.stop();

       frame.showPanel(new caughtPanel(frame, level));
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        level.drawMap(g, getWidth(), getHeight(), MOVE);

        level.drawTreasure(g, player.getSize());
        level.drawExtras(g);
        player.draw(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("LEVEL " + level.getLevelNumber(), 20, 30);
    }
}