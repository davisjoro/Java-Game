import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Move {
    public static void handleKeyPress(KeyEvent e, Character player, Wall wall, Trap trap, Relic relic, Door door, GameTimer gameTimer, GamePanel gamePanel) {


        // Used to check where players are trying to go
        int futureX = player.positionX;
        int futureY = player.positionY;

        // For player movement
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                futureY--;
                break;
            case KeyEvent.VK_DOWN:
                futureY++;
                break;
            case KeyEvent.VK_LEFT:
                futureX--;
                break;
            case KeyEvent.VK_RIGHT:
                futureX++;
                break;
        }

        // Checks if player is trying to walk into a wall
        if (!wall.isWall(futureX, futureY)) {
            // Only move if the future position is not occupied by a wall
            player.moveTo(futureX, futureY);
        }

        // Check for traps
        if (trap.isTrap(player.positionX, player.positionY)) {
            // If the player is on a trap, reset to the original position
            Reset.trapCollision(player);
        }

        // Checks if player has collected the relic
        if (relic.getLocationX() == player.positionX && relic.getLocationY() == player.positionY) {
            relic.collectRelic(player.positionX, player.positionY);
            relic.updateSpawnPoint();
        }



        gamePanel.repaint(); // Repaint the panel after movement
    }
}
