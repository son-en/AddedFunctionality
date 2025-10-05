package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import java.awt.*;

public class SetFillModeCommand implements Command {
    private AppService appService;
    private Shape shape;
    private Color newFillColor;
    private Color oldFillColor;
    private boolean wasFilled;

    public SetFillModeCommand(AppService appService, Shape shape, Color fillColor) {
        this.appService = appService;
        this.shape = shape;
        this.newFillColor = fillColor;
        // Store old state for undo
        this.oldFillColor = shape.getFill();
        this.wasFilled = shape.isFilled();
    }

    public SetFillModeCommand(AppService appService, Color color) {
    }

    @Override
    public void execute() {
        shape.setFill(newFillColor);
        shape.setFilled(true);
        appService.repaint();
    }

    @Override
    public void undo() {
        shape.setFill(oldFillColor);
        shape.setFilled(wasFilled);
        appService.repaint();
    }

    @Override
    public void redo() {
        shape.setFill(newFillColor);
        shape.setFilled(true);
        appService.repaint();
    }
}