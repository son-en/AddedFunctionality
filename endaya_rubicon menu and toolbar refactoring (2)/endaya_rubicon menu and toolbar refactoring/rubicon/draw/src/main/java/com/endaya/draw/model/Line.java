package com.endaya.draw.model;

import com.endaya.draw.service.LineRendererService;
import lombok.Data;
import endaya.drawfx.model.Shape;
import java.awt.*;

@Data
public class Line extends Shape {
    private static final int SELECTION_TOLERANCE = 5;

    public Line(Point start, Point end){
        super(start);
        this.setEnd(end);
        this.setColor(Color.RED);
        this.setRendererService(new LineRendererService());
    }

    @Override
    public boolean contains(Point p) {
        Point start = getLocation();
        Point end = getEnd();

        // Calculate distance from point to line segment
        double lineLength = start.distance(end);
        if (lineLength == 0) return start.distance(p) <= SELECTION_TOLERANCE;

        double t = ((p.x - start.x) * (end.x - start.x) + (p.y - start.y) * (end.y - start.y)) / (lineLength * lineLength);
        t = Math.max(0, Math.min(1, t));

        double projX = start.x + t * (end.x - start.x);
        double projY = start.y + t * (end.y - start.y);

        double distance = Math.sqrt(Math.pow(p.x - projX, 2) + Math.pow(p.y - projY, 2));
        return distance <= SELECTION_TOLERANCE;
    }
}