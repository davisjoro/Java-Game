class Character {
    int positionX;
    int positionY;
    int startX;
    int startY;
    int lives;
    int size;


    public Character(int initialGridX, int initialGridY, int lives, int size) {
        this.positionX = initialGridX;
        this.positionY = initialGridY;
        this.startX = initialGridX;
        this.startY = initialGridY;
        this.lives = lives;
        this.size = size;
    }

    public void moveTo(int x, int y) {
        this.positionX = x;
        this.positionY = y;
    }

    public void reduceLives() {
        lives--;
        System.out.println(lives);
    }

    //moves character back to start on reset
    public void resetPosition(){
        positionY = startY;
        positionX = startX;
        lives = 3;
    }
}