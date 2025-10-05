package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import java.awt.*;

public class ScalerShapeCommand implements Command {
    private AppService appService;
    private Shape shape;
    private Point oldLocation;
    private Point oldEnd;
    private Point newLocation;
    private Point newEnd;
    private boolean scaleFromStart; // true if scaling from start point

    public ScalerShapeCommand(AppService appService, Shape shape, Point newLocation, Point newEnd, boolean scaleFromStart) {
        this.appService = appService;
        this.shape = shape;
        this.newLocation = newLocation;
        this.newEnd = newEnd;
        this.scaleFromStart = scaleFromStart;

        // Store old positions for undo
        this.oldLocation = new Point(shape.getLocation());
        this.oldEnd = new Point(shape.getEnd());
    }

    @Override
    public void execute() {
        shape.setLocation(newLocation);
        shape.setEnd(newEnd);
        appService.repaint();
    }

    @Override
    public void undo() {
        shape.setLocation(oldLocation);
        shape.setEnd(oldEnd);
        appService.repaint();
    }

    @Override
    public void redo() {
        shape.setLocation(newLocation);
        shape.setEnd(newEnd);
        appService.repaint();
    }
}