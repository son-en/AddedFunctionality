package com.endaya.draw.controller;

import com.endaya.draw.command.MoveShapeCommand;
import com.endaya.draw.command.ScalerShapeCommand;
import com.endaya.draw.command.SelectShapeCommand;
import com.endaya.draw.model.Ellipse;
import com.endaya.draw.model.Line;
import com.endaya.draw.model.Rectangle;
import com.endaya.draw.view.DrawingToolBar;
import com.endaya.draw.view.DrawingView;
import endaya.drawfx.DrawMode;
import endaya.drawfx.command.CommandService;
import endaya.drawfx.model.Drawing;
import endaya.drawfx.model.Shape;
import endaya.drawfx.service.AppService;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController implements MouseListener, MouseMotionListener {
    private Point end;
    private Point dragStart;
    private final DrawingView drawingView;
    private Shape currentShape;
    private final AppService appService;

    private boolean isMovingShape = false;
    private boolean isResizingShape = false;
    private boolean isResizingFromStart = false;

    public DrawingController(AppService appService, DrawingView drawingView) {
        this.appService = appService;
        this.drawingView = drawingView;
        drawingView.addMouseListener(this);
        drawingView.addMouseMotionListener(this);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Drawing drawing = (Drawing) appService.getModel();

        if (drawing.getDrawMode() == DrawMode.Idle) {
            SelectShapeCommand selectCommand = new SelectShapeCommand(appService, e.getPoint());
            CommandService.ExecuteCommand(selectCommand);
            DrawingToolBar.blockAccess();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point start = e.getPoint();
        Drawing drawing = (Drawing) appService.getModel();

        if (appService.getDrawMode() == DrawMode.Idle) {
            Shape selectedShape = drawing.getSelectedShape();

            if (selectedShape != null) {
                Point shapeStart = selectedShape.getLocation();
                Point shapeEnd = selectedShape.getEnd();

                if (DrawingView.isNearHandle(start, shapeStart)) {
                    isResizingShape = true;
                    isResizingFromStart = true;
                    dragStart = start;
                    return;
                } else if (DrawingView.isNearHandle(start, shapeEnd)) {
                    isResizingShape = true;
                    isResizingFromStart = false;
                    dragStart = start;
                    return;
                } else if (selectedShape.contains(start)) {
                    isMovingShape = true;
                    dragStart = start;
                    return;
                }
            }

            // Create new shape with current fill settings
            switch (appService.getShapeMode()) {
                case Line:
                    currentShape = new Line(start, start);
                    currentShape.setColor(appService.getColor());
                    // Lines don't get filled
                    currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, false);
                    appService.setDrawMode(DrawMode.MousePressed);
                    break;
                case Rectangle:
                    currentShape = new Rectangle(start, start);
                    currentShape.setColor(appService.getColor());
                    // Set fill color and filled state from current settings
                    if (appService.getFill() != null) {
                        currentShape.setFill(appService.getFill());
                        currentShape.setFilled(true);
                    }
                    currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, false);
                    appService.setDrawMode(DrawMode.MousePressed);
                    break;
                case Ellipse:
                    currentShape = new Ellipse(start, start);
                    currentShape.setColor(appService.getColor());
                    // Set fill color and filled state from current settings
                    if (appService.getFill() != null) {
                        currentShape.setFill(appService.getFill());
                        currentShape.setFilled(true);
                    }
                    currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, false);
                    appService.setDrawMode(DrawMode.MousePressed);
                    break;
                default:
                    return;
            }
            DrawingToolBar.blockAccess();
        }
    }

    // ... rest of the methods remain the same as in the previous artifact ...

    @Override
    public void mouseReleased(MouseEvent e) {
        Drawing drawing = (Drawing) appService.getModel();
        end = e.getPoint();

        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, true);
            appService.scale(currentShape, end);
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, false);
            appService.create(currentShape);
            appService.setDrawMode(DrawMode.Idle);
            currentShape = null;
            DrawingToolBar.blockAccess();
            return;
        }

        if (isMovingShape) {
            Shape selectedShape = drawing.getSelectedShape();
            if (selectedShape != null && dragStart != null) {
                int dx = end.x - dragStart.x;
                int dy = end.y - dragStart.y;
                Point newLocation = new Point(
                        selectedShape.getLocation().x + dx,
                        selectedShape.getLocation().y + dy
                );

                MoveShapeCommand moveCommand = new MoveShapeCommand(appService, selectedShape, newLocation);
                CommandService.ExecuteCommand(moveCommand);
            }
            isMovingShape = false;
            dragStart = null;
            DrawingToolBar.blockAccess();
            return;
        }

        if (isResizingShape) {
            Shape selectedShape = drawing.getSelectedShape();
            if (selectedShape != null) {
                Point newLocation = isResizingFromStart ? end : selectedShape.getLocation();
                Point newEnd = isResizingFromStart ? selectedShape.getEnd() : end;

                ScalerShapeCommand scaleCommand = new ScalerShapeCommand(
                        appService, selectedShape, newLocation, newEnd, isResizingFromStart
                );
                CommandService.ExecuteCommand(scaleCommand);
            }
            isResizingShape = false;
            isResizingFromStart = false;
            dragStart = null;
            DrawingToolBar.blockAccess();
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseDragged(MouseEvent e) {
        end = e.getPoint();
        Drawing drawing = (Drawing) appService.getModel();

        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, true);
            appService.scale(currentShape, end);
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, true);
            return;
        }

        if (isMovingShape && dragStart != null) {
            Shape selectedShape = drawing.getSelectedShape();
            if (selectedShape != null) {
                int dx = end.x - dragStart.x;
                int dy = end.y - dragStart.y;

                Point tempLocation = new Point(
                        selectedShape.getLocation().x + dx,
                        selectedShape.getLocation().y + dy
                );
                Point tempEnd = new Point(
                        selectedShape.getEnd().x + dx,
                        selectedShape.getEnd().y + dy
                );

                selectedShape.setLocation(tempLocation);
                selectedShape.setEnd(tempEnd);
                dragStart = end;
                appService.repaint();
            }
            return;
        }

        if (isResizingShape) {
            Shape selectedShape = drawing.getSelectedShape();
            if (selectedShape != null) {
                if (isResizingFromStart) {
                    selectedShape.setLocation(end);
                } else {
                    selectedShape.setEnd(end);
                }
                appService.repaint();
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        Drawing drawing = (Drawing) appService.getModel();
        Shape selectedShape = drawing.getSelectedShape();

        if (selectedShape != null) {
            Point p = e.getPoint();
            Point shapeStart = selectedShape.getLocation();
            Point shapeEnd = selectedShape.getEnd();

            if (DrawingView.isNearHandle(p, shapeStart) || DrawingView.isNearHandle(p, shapeEnd)) {
                drawingView.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
            } else if (selectedShape.contains(p)) {
                drawingView.setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
            } else {
                drawingView.setCursor(Cursor.getDefaultCursor());
            }
        } else {
            drawingView.setCursor(Cursor.getDefaultCursor());
        }
    }
}