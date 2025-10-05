package com.endaya.draw.service;

import com.endaya.draw.command.*;
import endaya.drawfx.DrawMode;
import endaya.drawfx.ShapeMode;
import endaya.drawfx.command.Command;
import endaya.drawfx.command.CommandService;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingCommandAppService implements AppService {
    public AppService appService;
    public DrawingCommandAppService(AppService appService){
        this.appService = appService;

    }

    @Override
    public void undo() {
        CommandService.undo();;
        appService.repaint();
    }

    @Override
    public void redo() {
        CommandService.redo();
        appService.repaint();
    }

    @Override
    public ShapeMode getShapeMode() {
        return appService.getShapeMode();
    }

    @Override
    public void setShapeMode(ShapeMode shapeMode) {
        appService.setShapeMode(shapeMode);
    }

    @Override
    public DrawMode getDrawMode() {
        return appService.getDrawMode();
    }

    @Override
    public void setDrawMode(DrawMode drawMode) {
        Command command = new SetDrawModeCommand(appService, drawMode);
        CommandService.ExecuteCommand(command);
    }

    @Override
    public Color getColor() {
        return appService.getColor();
    }

    @Override
    public void setColor(Color color) {
        Command command = new SetColorModeCommand(appService, color);
        CommandService.ExecuteCommand(command);
        // appService.setColor(color);
    }

    @Override
    public Color getFill() {
        return appService.getFill();
    }

    @Override
    public void setFill(Color color) {
        Command command = new SetFillModeCommand(appService, color);
        CommandService.ExecuteCommand(command);
        appService.setFill(color);
    }

    @Override
    public void move(Shape shape, Point newLoc) {
        appService.move(shape, newLoc);
    }

    @Override
    public void scale(Shape shape, Point newEnd) {
        appService.scale(shape,newEnd);
    }

    @Override
    public void create(Shape shape) {
        Command command = new AddShapeCommand(appService, shape);
        CommandService.ExecuteCommand(command);
    }

    @Override
    public void delete(Shape shape) {
        Command command = new DeleteShapeCommand(appService, shape);
        CommandService.ExecuteCommand(command);
        appService.delete(shape);
    }

    @Override
    public void close() {
        appService.close();
    }

    @Override
    public Object getModel() {
        return appService.getModel();
    }

    @Override
    public JPanel getView() {
        return appService.getView();
    }

    @Override
    public void setView(JPanel panel) {
        appService.setView(panel);
    }

    @Override
    public void repaint() {
        appService.repaint();
    }
}
