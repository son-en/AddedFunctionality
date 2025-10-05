package com.endaya.draw.command;

import endaya.drawfx.command.Command;
import endaya.drawfx.service.AppService;

import java.awt.*;

public class SetColorModeCommand implements Command {
    AppService appService;
    Color prevColor;
    Color color;

    public SetColorModeCommand(AppService appService, Color color){
        this.appService = appService;
        this.color = color;
    }
    @Override
    public void execute() {
        prevColor = appService.getColor();
        appService.setColor(color);
    }

    @Override
    public void undo() {
        appService.setColor(prevColor);
    }

    @Override
    public void redo() {
        appService.setColor(color);
    }
}
