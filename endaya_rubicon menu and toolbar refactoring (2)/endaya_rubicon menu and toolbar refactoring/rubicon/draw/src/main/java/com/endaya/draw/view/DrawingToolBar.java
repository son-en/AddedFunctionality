package com.endaya.draw.view;

import endaya.drawfx.ActionCommand;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.net.URL;
import endaya.drawfx.command.CommandService;

public class DrawingToolBar extends JToolBar {

    private static JButton undoButton;
    private static JButton redoButton;
    private JButton lineButton;
    private JButton rectangleButton;
    private JButton ellipseButton;
    private JButton colorButton;
    private JButton fillColorButton;
    private JButton resizeShapeButton;
    private JButton selectShapeButton;

    public DrawingToolBar(ActionListener actionListener) {

        // Undo
        undoButton = createImageButton("/Undo.png", "Undo the latest action", ActionCommand.UNDO, actionListener);
        undoButton.setEnabled(false);
        add(undoButton);
        addSeparator();

        // Redo
        redoButton = createImageButton("/Redo.png", "Redo the previous action", ActionCommand.REDO, actionListener);
        redoButton.setEnabled(false);
        add(redoButton);
        addSeparator();

        // Line
        lineButton = createImageButton("/Line.png", "Sets shape to line", ActionCommand.LINE, actionListener);
        add(lineButton);
        addSeparator();

        // Rectangle
        rectangleButton = createImageButton("/Rectangle.png", "Sets shape to rectangle", ActionCommand.RECT, actionListener);
        add(rectangleButton);
        addSeparator();

        // Ellipse
        ellipseButton = createImageButton("/Ellipse.png", "Sets shape to ellipse", ActionCommand.ELLIPSE, actionListener);
        add(ellipseButton);
        addSeparator();

        // Border Color
        colorButton = createImageButton("/ColorWheel.png", "Sets the border color of the shape", ActionCommand.COLOR, actionListener);
        add(colorButton);
        addSeparator();

        // Fill Color
        fillColorButton = createImageButton("/ColorFill.png", "Sets the fill color of the shape", ActionCommand.FILL, actionListener);
        add(fillColorButton);  // Not yet done

        // Resize Shape new added
        resizeShapeButton = createImageButton("","", ActionCommand.RESIZE, actionListener);

        // SelectShape new added
        selectShapeButton = createImageButton("","", ActionCommand.SELECT, actionListener);
    }

    private JButton createImageButton(String iconPath, String tooltip, String actionCommand, ActionListener actionListener) {
        URL imgURL = getClass().getResource(iconPath);
        JButton button;

        if (imgURL != null) {
            // automatically scale the image icon to 16*16
            ImageIcon icon = new ImageIcon(imgURL);
            Image scaled = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            button = new JButton(new ImageIcon(scaled)); // icon only
        } else {
            button = new JButton("X");
            System.err.println("⚠ Image not found: " + iconPath);
        }

        button.setActionCommand(actionCommand);
        button.addActionListener(actionListener);
        button.setToolTipText(tooltip);
        return button;
    }

    public static void blockAccess() {
        undoButton.setEnabled(!CommandService.undoStack.empty());
        redoButton.setEnabled(!CommandService.redoStack.empty());
    }

    void pickToolBarButtons(int a) {
        System.out.println(a);
    }
}
