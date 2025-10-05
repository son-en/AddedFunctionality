package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Drawing;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import java.awt.*;
import java.util.List;

public class SelectShapeCommand implements Command {
    private AppService appService;
    private Point clickPoint;
    private Shape selectedShape;
    private Shape previouslySelectedShape;

    public SelectShapeCommand(AppService appService, Point clickPoint) {
        this.appService = appService;
        this.clickPoint = clickPoint;
    }

    @Override
    public void execute() {
        Drawing drawing = (Drawing) appService.getModel();
        previouslySelectedShape = drawing.getSelectedShape();

        // Deselect previous shape
        if (previouslySelectedShape != null) {
            previouslySelectedShape.setSelected(false);
        }

        // Find shape at click point (search from top to bottom)
        List<Shape> shapes = drawing.getShapes();
        selectedShape = null;

        for (int i = shapes.size() - 1; i >= 0; i--) {
            Shape shape = shapes.get(i);
            if (shape.contains(clickPoint)) {
                selectedShape = shape;
                break;
            }
        }

        // Select new shape
        if (selectedShape != null) {
            selectedShape.setSelected(true);
            drawing.setSelectedShape(selectedShape);
        } else {
            drawing.setSelectedShape(null);
        }

        appService.repaint();
    }

    @Override
    public void undo() {
        Drawing drawing = (Drawing) appService.getModel();

        // Restore previous selection state
        if (selectedShape != null) {
            selectedShape.setSelected(false);
        }

        if (previouslySelectedShape != null) {
            previouslySelectedShape.setSelected(true);
            drawing.setSelectedShape(previouslySelectedShape);
        } else {
            drawing.setSelectedShape(null);
        }

        appService.repaint();
    }

    @Override
    public void redo() {
        execute();
    }

    public Shape getSelectedShape() {
        return selectedShape;
    }
}