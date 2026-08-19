import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Wall {
    public List<Point> wallPositions;

    public Wall() {
        this.wallPositions = new ArrayList<>();
        // border walls
        for (int i = 0; i < 39; i++) {
            wallPositions.add(new Point(i, 0));
            wallPositions.add(new Point(i, 28));
            if (i < 29) {
                wallPositions.add(new Point(0, i));
                wallPositions.add(new Point(39, i));
            }
        }

        for(int i = 4; i < 39; i++){
            wallPositions.add(new Point(i, 1));
            wallPositions.add(new Point(i, 2));
            wallPositions.add(new Point(i, 13));
            wallPositions.add(new Point(i, 14));
            wallPositions.add(new Point(i, 15));
            wallPositions.add(new Point(i, 16));
            wallPositions.add(new Point(i, 17));
            wallPositions.add(new Point(i, 18));
            wallPositions.add(new Point(i, 19));
            wallPositions.add(new Point(i, 20));
        }
        for(int i = 1; i < 36; i++){
            wallPositions.add(new Point(i, 7));
            wallPositions.add(new Point(i, 8));
            wallPositions.add(new Point(i, 9));
            wallPositions.add(new Point(i, 10));
            wallPositions.add(new Point(i, 26));
            wallPositions.add(new Point(i, 27));
        }
        for(int i = 4; i < 36; i++){
            wallPositions.add(new Point(i, 5));
            wallPositions.add(new Point(i, 6));
            wallPositions.add(new Point(i, 21));
            wallPositions.add(new Point(i, 22));
        }

        removeWall(7,22);
        removeWall(8,22);
        removeWall(15,22);
        removeWall(16,22);
        removeWall(23,22);
        removeWall(24,22);
        removeWall(31,22);
        removeWall(32,22);

        removeWall(11,26);
        removeWall(12,26);
        removeWall(19,26);
        removeWall(20,26);
        removeWall(27,26);
        removeWall(28,26);

        removeWall(2,0);
        removeWall(38, 20);
        removeWall(39, 20);
    }

    // Check if the specified position is occupied by a wall
    public boolean isWall(int x, int y) {
        return wallPositions.contains(new Point(x, y));
    }

    // Used to remove walls in certain positions
    public void removeWall(int x, int y) {
        Iterator<Point> wallIter = wallPositions.iterator();
        while (wallIter.hasNext()) {
            Point wallPos = wallIter.next();
            if (wallPos.x == x && wallPos.y == y) {
                wallIter.remove();
            }
        }
    }
}