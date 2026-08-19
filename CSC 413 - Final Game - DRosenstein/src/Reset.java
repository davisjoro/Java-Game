public class Reset {
    public static int xSpawn = 2;
    public static int ySpawn = 2;

    public static int xRes = 2;
    public static int yRes = 2;

    //moves player to spawnpoint and reduces lives on touching a trap
    public static void trapCollision(Character player){
        player.reduceLives();
        player.moveTo(xSpawn, ySpawn);
    }

    public static void setXSpawn(int xSpawn) {
        Reset.xSpawn = xSpawn;
    }

    public static void setYSpawn(int ySpawn){
        Reset.ySpawn = ySpawn;
    }
    //resets player spawnpoint
    public static void resetReset(){
        xSpawn = xRes;
        ySpawn = yRes;
    }
}
