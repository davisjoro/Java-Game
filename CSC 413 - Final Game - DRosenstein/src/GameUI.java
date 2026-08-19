import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

class GameUI extends JFrame {
    private Character player;
    private Wall wall;
    private Trap trap;
    private Relic relic;
    private Door door;
    private FakeWall fakeWall;
    private GameTimer gameTimer;

    public GameUI() {
        // GUI setup
        setTitle("Get the Relic and Escape");
        setSize(814, 617);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initializes various assets
        player = new Character(2, 2, 3, 1);
        door = new Door(2, 0);
        fakeWall = new FakeWall(39, 24);
        wall = new Wall();
        trap = new Trap();
        relic = new Relic(37, 24);
        gameTimer = new GameTimer(this, 120);
        GamePanel gamePanel = new GamePanel(player, wall, trap, relic, door, fakeWall, gameTimer);

        // Adds a KeyListener
        gamePanel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Start traps and timer
                gameTimer.startTimer();
                trap.startMovingTraps(gamePanel, player);
                Move.handleKeyPress(e, player, wall, trap, relic, door, gameTimer, gamePanel);

                // Checks win conditions
                Win.checkWin(player, relic, door, trap, gameTimer);

                // Checks lose conditions
                Lose.checkLose(player, relic, door, trap, gameTimer);
            }
        });

        gamePanel.setFocusable(true);  // Set the panel to be focusable
        add(gamePanel);

        setVisible(true);
    }

}
