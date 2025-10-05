package com.endaya.draw.model;

import com.endaya.draw.service.RectangleRendererService;
import endaya.drawfx.model.Shape;
import java.awt.*;

public class Rectangle extends Shape {

    public Rectangle(Point start, Point end){
        super(start);
        this.setEnd(end);
        this.setColor(Color.RED);
        this.setRendererService(new RectangleRendererService());
    }

    @Override
    public boolean contains(Point p) {
        java.awt.Rectangle bounds = getBounds();
        return bounds.contains(p);
    }
}
