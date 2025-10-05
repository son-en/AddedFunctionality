package com.endaya.draw.controller;

import com.endaya.draw.command.SetFillModeCommand;
import com.endaya.draw.view.DrawingToolBar;
import endaya.drawfx.ActionCommand;
import endaya.drawfx.ShapeMode;
import endaya.drawfx.command.CommandService;
import endaya.drawfx.model.Drawing;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionController implements ActionListener {
    AppService appService;

    public ActionController(AppService appService){
        this.appService = appService;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        Drawing drawing = (Drawing) appService.getModel();

        switch (cmd){
            case ActionCommand.UNDO:
                appService.undo();
                break;

            case ActionCommand.REDO:
                appService.redo();
                break;

            case ActionCommand.LINE:
                appService.setShapeMode(ShapeMode.Line);
                break;

            case ActionCommand.RECT:
                appService.setShapeMode(ShapeMode.Rectangle);
                break;

            case ActionCommand.ELLIPSE:
                appService.setShapeMode(ShapeMode.Ellipse);
                break;

            case ActionCommand.COLOR:
                Color borderColor = JColorChooser.showDialog(null, "Pick Border Color", Color.BLACK);
                if (borderColor != null) {
                    appService.setColor(borderColor);
                    // If a shape is selected, change its color
                    Shape selectedShape = drawing.getSelectedShape();
                    if (selectedShape != null) {
                        selectedShape.setColor(borderColor);
                        appService.repaint();
                    }
                }
                break;

            case ActionCommand.FILL:
                Color fillColor = JColorChooser.showDialog(null, "Pick Fill Color", Color.YELLOW);
                if (fillColor != null) {
                    Shape selectedShape = drawing.getSelectedShape();
                    if (selectedShape != null) {
                        // Fill selected shape
                        SetFillModeCommand fillCommand = new SetFillModeCommand(appService, selectedShape, fillColor);
                        CommandService.ExecuteCommand(fillCommand);
                    } else {
                        // Set default fill color for new shapes
                        appService.setFill(fillColor);
                    }
                }
                break;
        }
        DrawingToolBar.blockAccess();
    }
}
