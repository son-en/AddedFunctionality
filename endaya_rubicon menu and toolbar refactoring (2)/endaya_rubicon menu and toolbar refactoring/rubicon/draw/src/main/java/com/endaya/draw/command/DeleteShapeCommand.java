package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;

public class DeleteShapeCommand implements Command {
    AppService appService;
    Shape shape;

    public DeleteShapeCommand(AppService appService, Shape shape) {
        this.appService = appService;
        this.shape = shape;
    }

    @Override
    public void execute() {
        appService.delete(shape);
    }

    @Override
    public void undo() {
        appService.create(shape);
    }

    @Override
    public void redo() {
        appService.delete(shape);
    }
}
