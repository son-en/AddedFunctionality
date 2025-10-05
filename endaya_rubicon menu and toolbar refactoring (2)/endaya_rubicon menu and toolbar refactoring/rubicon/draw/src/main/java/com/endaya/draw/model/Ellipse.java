package com.endaya.draw.model;

import com.endaya.draw.service.EllipseRenderer;
import endaya.drawfx.model.Shape;
import java.awt.*;

public class Ellipse extends Shape {

    public Ellipse(Point start, Point end){
        super(start);
        this.setEnd(end);
        this.setColor(Color.RED);
        this.setRendererService(new EllipseRenderer());
    }

    @Override
    public boolean contains(Point p) {
        Point start = getLocation();
        Point end = getEnd();

        // Calculate center and radii
        double centerX = (start.x + end.x) / 2.0;
        double centerY = (start.y + end.y) / 2.0;
        double radiusX = Math.abs(end.x - start.x) / 2.0;
        double radiusY = Math.abs(end.y - start.y) / 2.0;

        if (radiusX == 0 || radiusY == 0) return false;

        // Check if point is inside ellipse using equation: (x-h)²/a² + (y-k)²/b² <= 1
        double dx = p.x - centerX;
        double dy = p.y - centerY;
        return (dx * dx) / (radiusX * radiusX) + (dy * dy) / (radiusY * radiusY) <= 1.0;
    }
}