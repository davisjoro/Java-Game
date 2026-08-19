import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

//checks lose conditions for player
public class Lose {
    public static void checkLose(Character player, Relic relic, Door door, Trap trap, GameTimer gameTimer){
        if(player.lives == 0 || gameTimer.getTimeRemaining() <= 0){
            gameTimer.stopTimer();
            trap.stopTraps();

            // Change the text on the button for the lose case
            Object[] options = {"Exit Game", "Restart Game"};
            int result = JOptionPane.showOptionDialog(null, "You Lose", "Game Over", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE, null, options, options[0]);

            if (result == 0) {
                System.exit(0); // Exit the game
            } else if (result == 1) {
                Restart.restartGame(player, relic, gameTimer); // Restart the game
            }
        }
    }
}