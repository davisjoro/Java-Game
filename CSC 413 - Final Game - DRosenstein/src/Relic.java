public class Relic {
    private int locationX;
    private int locationY;
    private boolean collected;

    public Relic(int locationX, int locationY) {
        this.locationX = locationX;
        this.locationY = locationY;
        this.collected = false; // Initial state relic is not collected
    }

    public int getLocationX() {
        return locationX;
    }

    public int getLocationY() {
        return locationY;
    }

    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    public void collectRelic(int playerX, int playerY) {
        if (playerX == locationX && playerY == locationY) {
            collected = true;
        }
    }
    //changes the respawn point once relic is collected
    public void updateSpawnPoint() {
        if (collected) {
            Reset.setXSpawn(locationX);
            Reset.setYSpawn(locationY);
        }
    }
    //replaces the relic on restart if it has been collected
    public void resetRelic(){
        collected = false;
    }
}
