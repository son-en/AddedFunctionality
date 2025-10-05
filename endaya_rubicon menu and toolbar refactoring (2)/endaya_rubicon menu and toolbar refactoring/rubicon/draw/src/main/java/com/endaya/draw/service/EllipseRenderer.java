package com.endaya.draw.service;

import com.endaya.draw.model.Ellipse;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.RendererService;
import java.awt.*;

public class EllipseRenderer implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Ellipse ellipse = (Ellipse) shape;

        int x = shape.getLocation().x;
        int y = shape.getLocation().y;
        int width = shape.getEnd().x - shape.getLocation().x;
        int height = shape.getEnd().y - shape.getLocation().y;

        if (width < 0) {
            x = shape.getEnd().x;
            width = -width;
        }
        if (height < 0) {
            y = shape.getEnd().y;
            height = -height;
        }

        // Draw filled oval first if shape is filled
        if (shape.isFilled() && !xor && shape.getFill() != null) {
            g.setColor(shape.getFill());
            g.fillOval(x, y, width, height);
        }

        // Draw border
        if (xor) {
            g.setXORMode(shape.getColor());
        } else {
            g.setColor(shape.getColor());
        }
        g.drawOval(x, y, width, height);
    }
}