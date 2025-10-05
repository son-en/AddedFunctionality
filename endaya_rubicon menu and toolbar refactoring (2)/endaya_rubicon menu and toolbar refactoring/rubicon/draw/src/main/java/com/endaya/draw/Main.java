package com.endaya.draw;

import com.endaya.draw.controller.ActionController;
import com.endaya.draw.view.DrawingMenuBar;
import com.endaya.draw.service.DrawingCommandAppService;
import com.endaya.draw.service.DrawingAppService;
import com.endaya.draw.controller.DrawingController;
import com.endaya.draw.view.DrawingToolBar;
import com.endaya.draw.view.DrawingView;
import com.endaya.draw.view.DrawingFrame;
import endaya.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        AppService drawingAppService = new DrawingAppService();
        AppService appService = new DrawingCommandAppService(drawingAppService);

        DrawingFrame drawingFrame = new DrawingFrame(appService);
        ActionListener actionListener = new ActionController(appService);
        DrawingMenuBar drawingMenuBar = new DrawingMenuBar(actionListener);
        DrawingToolBar drawingToolBar = new DrawingToolBar(actionListener);
        DrawingView drawingView = new DrawingView(appService);
        DrawingController drawingController = new DrawingController(appService, drawingView);

        drawingView.addMouseMotionListener(drawingController);
        drawingView.addMouseListener(drawingController);
        drawingFrame.setContentPane(drawingView);

        drawingMenuBar.setVisible(true);
        drawingFrame.setJMenuBar(drawingMenuBar);

        drawingToolBar.setVisible(true);
        drawingFrame.add(drawingToolBar, BorderLayout.NORTH);

        drawingFrame.setVisible(true);
        drawingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        drawingFrame.setSize(500, 500);
    }

}