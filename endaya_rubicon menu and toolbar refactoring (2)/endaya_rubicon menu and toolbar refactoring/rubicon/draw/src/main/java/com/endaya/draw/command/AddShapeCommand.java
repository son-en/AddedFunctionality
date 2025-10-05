package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;

public class AddShapeCommand implements Command{
    Shape shape;
    AppService appService;

    public AddShapeCommand(AppService appService, Shape shape){
        this.shape = shape;
        this.appService = appService;
    }
    @Override
    public void execute() {
        appService.create(shape);
    }

    @Override
    public void undo() {
        appService.delete(shape);
    }

    @Override
    public void redo() {
        appService.create(shape);
    }
}