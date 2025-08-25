package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingFrame extends JFrame {

    public DrawingFrame(AppService appService){
        super("Rubicon Drawing");
        setLayout(new BorderLayout());

        DrawingWindowController drawingWindowController = new DrawingWindowController(appService);
        this.addWindowListener(drawingWindowController);
        this.addWindowFocusListener(drawingWindowController);
        this.addWindowStateListener(drawingWindowController);

        // Toolbar with toggle buttons
        var toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        var group = new ButtonGroup();

        var btnLine = new JToggleButton("LINE");
        var btnRect = new JToggleButton("RECT");
        var btnEllipse = new JToggleButton("ELLIPSE");

        group.add(btnLine);
        group.add(btnRect);
        group.add(btnEllipse);

        btnLine.setSelected(true); // default
        appService.setShapeMode(ShapeMode.Line);

        btnLine.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        btnRect.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        btnEllipse.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        toolbar.add(new JLabel("Mode:"));
        toolbar.add(btnLine);
        toolbar.add(btnRect);
        toolbar.add(btnEllipse);

        this.add(toolbar, BorderLayout.NORTH);

        DrawingView drawingView = new DrawingView(appService);
        this.getContentPane().add(drawingView, BorderLayout.CENTER);
    }
}
