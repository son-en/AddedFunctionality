package com.endaya.draw.view;

import endaya.drawfx.model.Drawing;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import javax.swing.*;
import java.awt.*;

public class DrawingView extends JPanel {
    AppService appService;
    private static final int HANDLE_SIZE = 8;

    public DrawingView(AppService appService){
        this.appService = appService;
        appService.setView(this);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Drawing drawing = (Drawing) appService.getModel();

        // Draw all shapes
        for(Shape shape : drawing.getShapes()){
            shape.getRendererService().render(g, shape, false);
        }

        // Draw selection handles for selected shape
        Shape selectedShape = drawing.getSelectedShape();
        if (selectedShape != null) {
            drawSelectionHandles(g, selectedShape);
        }

        appService.setView(this);
    }

    private void drawSelectionHandles(Graphics g, Shape shape) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw dashed selection border
        g2d.setColor(Color.BLUE);
        Stroke oldStroke = g2d.getStroke();
        g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                0, new float[]{5}, 0));

        Rectangle bounds = shape.getBounds();
        g2d.drawRect(bounds.x - 2, bounds.y - 2, bounds.width + 4, bounds.height + 4);

        g2d.setStroke(oldStroke);

        // Draw resize handles at corners
        Point start = shape.getLocation();
        Point end = shape.getEnd();

        g2d.setColor(Color.WHITE);
        g2d.fillRect(start.x - HANDLE_SIZE/2, start.y - HANDLE_SIZE/2, HANDLE_SIZE, HANDLE_SIZE);
        g2d.fillRect(end.x - HANDLE_SIZE/2, end.y - HANDLE_SIZE/2, HANDLE_SIZE, HANDLE_SIZE);

        g2d.setColor(Color.BLUE);
        g2d.drawRect(start.x - HANDLE_SIZE/2, start.y - HANDLE_SIZE/2, HANDLE_SIZE, HANDLE_SIZE);
        g2d.drawRect(end.x - HANDLE_SIZE/2, end.y - HANDLE_SIZE/2, HANDLE_SIZE, HANDLE_SIZE);
    }

    // Helper method to check if a point is near a handle
    public static boolean isNearHandle(Point p, Point handle) {
        return Math.abs(p.x - handle.x) <= HANDLE_SIZE &&
                Math.abs(p.y - handle.y) <= HANDLE_SIZE;
    }
}