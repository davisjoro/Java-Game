import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameTimer {
    private Timer timer;
    private int timeRemaining;
    private int startTime;
    private GameUI gameUI;

    public GameTimer(GameUI gameUI, int initialTime) {
        this.gameUI = gameUI;
        this.timeRemaining = initialTime;
        this.startTime = initialTime;

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timeRemaining--;
            }
        });
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }
    //reset clock on restart
    public void resetTimer(){
        timeRemaining = startTime;
    }
}
