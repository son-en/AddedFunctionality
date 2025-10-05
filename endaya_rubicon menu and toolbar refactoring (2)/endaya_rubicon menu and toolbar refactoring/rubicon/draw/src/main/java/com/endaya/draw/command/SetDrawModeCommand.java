package com.endaya.draw.command;

import endaya.drawfx.DrawMode;
import endaya.drawfx.command.Command;
import endaya.drawfx.service.AppService;

public class SetDrawModeCommand implements Command {
    DrawMode drawMode;
    DrawMode prevDrawMode;
    AppService appService;
    public SetDrawModeCommand(AppService appService, DrawMode drawMode){
        this.appService = appService;
        this.drawMode = drawMode;
    }

    @Override
    public void execute() {
        prevDrawMode = appService.getDrawMode();
        appService.setDrawMode(drawMode);
    }

    @Override
    public void undo() {
        appService.setDrawMode(prevDrawMode);
    }

    @Override
    public void redo() {
        appService.setDrawMode(drawMode);
    }
}
