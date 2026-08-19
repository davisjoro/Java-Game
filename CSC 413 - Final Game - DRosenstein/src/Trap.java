import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

class Trap {
    public List<TrapInfo> traps;
    private Timer timer;
    public boolean timerOff = true;

    public Trap() {
        this.traps = new ArrayList<>();
        // Probably an easier way to do this but I had more control this way
        // Add stationary traps
        traps.add(new TrapInfo(new Point(38, 5), false, true));
        traps.add(new TrapInfo(new Point(37, 5), false, true));
        traps.add(new TrapInfo(new Point(38, 6), false, true));
        traps.add(new TrapInfo(new Point(36, 7), false, true));
        traps.add(new TrapInfo(new Point(38, 7), false, true));
        traps.add(new TrapInfo(new Point(36, 9), false, true));
        traps.add(new TrapInfo(new Point(37, 9), false, true));


        traps.add(new TrapInfo(new Point(1, 14), false, true));
        traps.add(new TrapInfo(new Point(1, 13), false, true));
        traps.add(new TrapInfo(new Point(1, 18), false, true));
        traps.add(new TrapInfo(new Point(1, 19), false, true));
        traps.add(new TrapInfo(new Point(3, 15), false, true));
        traps.add(new TrapInfo(new Point(3, 16), false, true));
        traps.add(new TrapInfo(new Point(3, 21), false, true));
        traps.add(new TrapInfo(new Point(2, 13), false, true));
        traps.add(new TrapInfo(new Point(2, 16), false, true));
        traps.add(new TrapInfo(new Point(2, 19), false, true));

        // Moving traps
        traps.add(new TrapInfo(new Point(4, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(10, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(16, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(22, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(28, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(34, 3), true, -1, true));
        traps.add(new TrapInfo(new Point(7, 4), true, -1, true));
        traps.add(new TrapInfo(new Point(13, 4), true, -1, true));
        traps.add(new TrapInfo(new Point(19, 4), true, -1, true));
        traps.add(new TrapInfo(new Point(25, 4), true, -1, true));
        traps.add(new TrapInfo(new Point(31, 4), true, -1, true));

        traps.add(new TrapInfo(new Point(4, 23), 1, true, true));
        traps.add(new TrapInfo(new Point(5, 23), 1, true, true));
        traps.add(new TrapInfo(new Point(6, 23), 1, true, true));
        traps.add(new TrapInfo(new Point(4, 24), 1, true, true));
        traps.add(new TrapInfo(new Point(5, 24), 1, true, true));
        traps.add(new TrapInfo(new Point(6, 24), 1, true, true));
        traps.add(new TrapInfo(new Point(4, 25), 1, true, true));
        traps.add(new TrapInfo(new Point(5, 25), 1, true, true));
        traps.add(new TrapInfo(new Point(6, 25), 1, true, true));

        // toggle traps
        for(int i = 5; i < 11; i++){
            traps.add(new TrapInfo(new Point(i, 11), false, false, true));
            traps.add(new TrapInfo(new Point(i, 12), false, false, true));
        }
        for(int i = 13; i < 19; i++){
            traps.add(new TrapInfo(new Point(i, 11), false, false, true));
            traps.add(new TrapInfo(new Point(i, 12), false, false, true));
        }
        for(int i = 21; i < 27; i++){
            traps.add(new TrapInfo(new Point(i, 11), false, false, true));
            traps.add(new TrapInfo(new Point(i, 12), false, false, true));
        }
        for(int i = 29; i < 35; i++){
            traps.add(new TrapInfo(new Point(i, 11), false, false, true));
            traps.add(new TrapInfo(new Point(i, 12), false, false, true));
        }

        traps.add(new TrapInfo(new Point(2, 14), false, false, true));
        traps.add(new TrapInfo(new Point(2, 15), false, false, true));
        traps.add(new TrapInfo(new Point(1, 17), false, false, true));
        traps.add(new TrapInfo(new Point(3, 18), false, false, true));
        traps.add(new TrapInfo(new Point(3, 19), false, false, true));
        traps.add(new TrapInfo(new Point(3, 20), false, false, true));
        traps.add(new TrapInfo(new Point(2, 20), false, false, true));
        traps.add(new TrapInfo(new Point(1, 21), false, false, true));
        traps.add(new TrapInfo(new Point(2, 21), false, false, true));
    }
    // Move traps based on specified directions
    private void moveTraps(GamePanel gamePanel, Character player) {
        int maxX = 35;
        int minX = 4;

        for (TrapInfo trap : traps) {
            if (trap.isMovable()) {
                // Move horizontally, teleport to max X if going beyond the max X
                if (trap.getMoveDirection() == 1 && trap.getPosition().x >= maxX) {
                    trap.getPosition().x = minX;
                } else if (trap.getMoveDirection() == -1 && trap.getPosition().x <= minX) {
                    // Move horizontally, teleport to min X if going beyond the min X
                    trap.getPosition().x = maxX;
                } else {
                    trap.getPosition().x += trap.getMoveDirection();
                }

                // Check for collision with the player after moving
                if (trap.isActive() && trap.getPosition().equals(new Point(player.positionX, player.positionY))) {
                    // Collision with player, take appropriate action
                    Reset.trapCollision(player);
                }
            }
        }
        // Updates panel when traps are moved
        if(player.lives == 0)
            stopTraps();
        gamePanel.repaint();
    }
    private void moveQuick(GamePanel gamePanel, Character player) {
        int maxX = 35;
        int minX = 4;

        for (TrapInfo trap : traps) {
            if (trap.moveQuick) {
                // Move horizontally, teleport to max X if going beyond the max X
                if (trap.getMoveDirection() == 1 && trap.getPosition().x >= maxX) {
                    trap.getPosition().x = minX;
                } else if (trap.getMoveDirection() == -1 && trap.getPosition().x <= minX) {
                    // Move horizontally, teleport to min X if going beyond the min X
                    trap.getPosition().x = maxX;
                } else {
                    trap.getPosition().x += trap.getMoveDirection();
                }

                // Check for collision with the player after moving
                if (trap.isActive() && trap.getPosition().equals(new Point(player.positionX, player.positionY))) {
                    // Collision with player, take appropriate action
                    Reset.trapCollision(player);
                }
            }
        }
        // Updates panel when traps are moved
        if(player.lives == 0)
            stopTraps();
        gamePanel.repaint();
    }

    // initializes trap movement
    public void startMovingTraps(GamePanel gamePanel, Character player) {
        if (timerOff) {
            timerOff = false;
            timer = new Timer();
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    moveTraps(gamePanel, player);
                }
            }, 0, 350); // Move traps every x millisecond
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    toggleTrap();
                }
            }, 0, 2000);
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    moveQuick(gamePanel, player);
                }
            }, 0, 70);// Quick trap move speed
        }
    }

    //stops trap
    public void stopTraps() {
        if (!timerOff) {
            timerOff = true;
            timer.cancel();
            timer.purge();
        }
    }
    //turns on and off traps if they are toggleable
    public void toggleTrap(){
        for(TrapInfo trap : traps){
            if (trap.toggles) {
                if (trap.isVisible()) {
                    trap.setVisible(false);
                    trap.setActive(false);
                } else if (!trap.isVisible()) {
                    trap.setVisible(true);
                    trap.setActive(true);
                }
            }
        }
    }
    // Check if the specified position is occupied by a trap
    public boolean isTrap(int x, int y) {
        for (TrapInfo trap : traps) {
            if (trap.isActive() && trap.getPosition().equals(new Point(x, y))) {
                return true;
            }
        }
        return false;
    }
    // Inner class to store trap information
    public static class TrapInfo {
        public Point position;
        public boolean movable; // tag for traps the move at normal pace
        public int moveDirection; // 0 for no movement, 1 for right, -1 for left
        public boolean visible; // was going to be invisible if inactive but changed to pink
        public boolean active; // trap must be active to reset player
        public boolean toggles = false; // check for traps to be toggleable
        public boolean moveQuick; // tag for traps that move quickly

        //regular traps
        public TrapInfo(Point position, boolean movable, boolean active) {
            this.position = position;
            this.movable = movable;
            this.moveDirection = 0;
            this.active = active;
        }
        //traps that toggle off
        public TrapInfo(Point position, boolean movable, boolean active, boolean toggles){
            this.position = position;
            this.movable = movable;
            this.moveDirection = 0;
            this.toggles = toggles;
            this.active = active;
        }
        //traps that move
        public TrapInfo(Point position, boolean movable, int moveDirection, boolean active) {
            this.position = position;
            this.movable = movable;
            this.moveDirection = moveDirection;
            this.active = active;
        }
        //traps that move quickly
        public TrapInfo(Point position, int moveDirection, boolean moveQuick, boolean active){
            this.position = position;
            this.moveDirection = moveDirection;
            this.moveQuick = moveQuick;
            this.active = active;
        }

        public Point getPosition() {
            return position;
        }

        public boolean isMovable() {
            return movable;
        }

        public int getMoveDirection() {
            return moveDirection;
        }

        public boolean isVisible() {
            return visible;
        }

        public void setVisible(boolean visible) {
            this.visible = visible;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }
    }
}
