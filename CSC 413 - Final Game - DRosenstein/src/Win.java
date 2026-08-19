import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Win {
    public static void checkWin(Character player, Relic relic, Door door, Trap trap, GameTimer gameTimer){
        if(relic.isCollected() && player.positionX == door.locationX && player.positionY == door.locationY){

                gameTimer.stopTimer();
                trap.stopTraps();

                // Change the text on the button for the win case
                Object[] options = {"Exit Game", "Restart Game"};
                int result = JOptionPane.showOptionDialog(null, "You Won!!, Time remaining: " + gameTimer.getTimeRemaining() + "s",
                        "Congratulations!", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

                if (result == 0) {
                    System.exit(0); // Exit the game
                } else if (result == 1) {
                    Restart.restartGame(player, relic, gameTimer); // Restart the game

            }
        }
    }
}
