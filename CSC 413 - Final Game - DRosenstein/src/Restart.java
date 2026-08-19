public class Restart {
    public static void restartGame(Character player, Relic relic, GameTimer gameTimer) {
        // Reset player position, relic, spawn, and timer
        player.resetPosition();
        relic.resetRelic();
        gameTimer.resetTimer();
        Reset.resetReset();

    }
}