import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FakeWall {
    public List<Point> fakePosition;

    public FakeWall(int locationX, int locationY){
        this.fakePosition = new ArrayList<>();
        fakePosition.add(new Point(38,20));
        fakePosition.add(new Point(39,20));


    }
}
