package endaya.drawfx.model;

import endaya.drawfx.service.RendererService;
import lombok.Data;
import java.awt.*;

@Data
public abstract class Shape {
    int id;
    private Point location;
    private Point end;
    private Color color;
    private Color fill;
    private boolean filled = false; // NEW: Track if shape should be filled
    private RendererService rendererService;
    private boolean selected = false;

    public Shape(Point location){
        this.setLocation(location);
        this.setEnd(location);
    }

    // Abstract method to check if a point is inside/near the shape
    public abstract boolean contains(Point p);

    // Get bounding rectangle for the shape
    public Rectangle getBounds() {
        int x = Math.min(location.x, end.x);
        int y = Math.min(location.y, end.y);
        int width = Math.abs(end.x - location.x);
        int height = Math.abs(end.y - location.y);
        return new Rectangle(x, y, width, height);
    }
}
