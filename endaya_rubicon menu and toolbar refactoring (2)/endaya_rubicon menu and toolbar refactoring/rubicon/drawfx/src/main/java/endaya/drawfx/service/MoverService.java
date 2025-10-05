package endaya.drawfx.service;

import endaya.drawfx.model.Shape;
import java.awt.*;

public final class MoverService {
    public void move(Shape shape, Point newLoc) {
        // Calculate the delta (how much to move)
        int dx = newLoc.x - shape.getLocation().x;
        int dy = newLoc.y - shape.getLocation().y;

        // Move location
        shape.setLocation(newLoc);

        // Move end point by the same delta to maintain shape size
        Point currentEnd = shape.getEnd();
        shape.setEnd(new Point(currentEnd.x + dx, currentEnd.y + dy));
    }
}