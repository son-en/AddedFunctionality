package com.endaya.draw.service;

import com.endaya.draw.model.Line;
import endaya.drawfx.service.RendererService;
import endaya.drawfx.model.Shape;
import java.awt.*;

public class LineRendererService implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line line = (Line) shape;

        // Lines cannot be filled, just draw the line
        if (xor) {
            g.setXORMode(shape.getColor());
        } else {
            g.setColor(shape.getColor());
        }
        g.drawLine(line.getLocation().x, line.getLocation().y, line.getEnd().x, line.getEnd().y);
    }
}