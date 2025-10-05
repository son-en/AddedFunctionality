package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import java.awt.*;

public class MoveShapeCommand implements Command {
    private AppService appService;
    private Shape shape;
    private Point oldLocation;
    private Point oldEnd;
    private Point newLocation;

    public MoveShapeCommand(AppService appService, Shape shape, Point newLocation) {
        this.appService = appService;
        this.shape = shape;
        this.newLocation = newLocation;
        // Store old positions for undo
        this.oldLocation = new Point(shape.getLocation());
        this.oldEnd = new Point(shape.getEnd());
    }

    @Override
    public void execute() {
        appService.move(shape, newLocation);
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
        appService.move(shape, newLocation);
        appService.repaint();
    }
}
