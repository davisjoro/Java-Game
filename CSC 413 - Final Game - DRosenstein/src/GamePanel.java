import javax.swing.*;
import java.awt.*;
import java.util.List;

class GamePanel extends JPanel {
    private Character player;
    private Wall wall;
    private Trap trap;
    private Relic relic;
    private Door door;
    private FakeWall fakeWall;
    private GameTimer gameTimer;
    public GamePanel(Character player, Wall wall, Trap trap, Relic relic, Door door, FakeWall fakeWall, GameTimer gameTimer) {
        this.player = player;
        this.wall = wall;
        this.trap = trap;
        this.relic = relic;
        this.door = door;
        this.fakeWall = fakeWall;
        this.gameTimer = gameTimer;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Everything is drawn as a square
        int squareSize = 20; // size of squares
        // Draw walls
        g.setColor(Color.BLACK);
        for (Point wallPos : wall.wallPositions) {
            g.fillRect(wallPos.x * squareSize, wallPos.y * squareSize, squareSize, squareSize);
        }
        // Draw relic
        if (!relic.isCollected()) {
            g.setColor(Color.YELLOW);
            g.fillRect(relic.getLocationX() * squareSize, relic.getLocationY() * squareSize, squareSize, squareSize);
        }
        // Draw stationary traps
        g.setColor(Color.RED);
        for (Trap.TrapInfo trapInfo : trap.traps) {
            if (!trapInfo.isMovable()) {
                g.fillRect(trapInfo.getPosition().x * squareSize, trapInfo.getPosition().y * squareSize,
                        squareSize, squareSize);
            }
        }
        // Draw movable traps
        g.setColor(Color.ORANGE);
        for (Trap.TrapInfo trapInfo : trap.traps) {
            if (trapInfo.isMovable()) {
                g.fillRect(trapInfo.getPosition().x * squareSize, trapInfo.getPosition().y * squareSize,
                        squareSize, squareSize);
            }
        }
        for (Trap.TrapInfo trapInfo : trap.traps) {
            if (trapInfo.moveQuick) {
                g.fillRect(trapInfo.getPosition().x * squareSize, trapInfo.getPosition().y * squareSize,
                        squareSize, squareSize);
            }
        }
        // Draw Toggle traps
        g.setColor(Color.pink);
        for (Trap.TrapInfo trapInfo : trap.traps){
            if(trapInfo.toggles && !trapInfo.isVisible()){
                g.fillRect(trapInfo.getPosition().x * squareSize, trapInfo.getPosition().y * squareSize,
                        squareSize, squareSize);
            }
        }

        //Draw door
        g.setColor(Color.gray);
        g.fillRect(door.locationX * squareSize, door.locationY * squareSize, squareSize, squareSize);

        //Draw fakewalls
        g.setColor(Color.black);
        for (Point fakePos : fakeWall.fakePosition) {
            g.fillRect(fakePos.x * squareSize, fakePos.y * squareSize, squareSize, squareSize);
        }

        //character
        g.setColor(Color.BLUE);
        g.fillRect(player.positionX * squareSize, player.positionY * squareSize, squareSize, squareSize);
        //shows the remaining time left
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Time: " + gameTimer.getTimeRemaining() + "s", 660, 20);
        //shows how many lives the player has remaining
        g.setColor(Color.red);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Lives: " + player.lives, 560, 20);

    }
}
