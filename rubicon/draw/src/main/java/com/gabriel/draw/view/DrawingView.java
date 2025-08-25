package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingController;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.ShapeMode;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class DrawingView extends JPanel {
    AppService appService;

    public DrawingView(AppService appService){
        this.appService = appService;
        // Mouse controller for drawing
        DrawingController drawingController = new DrawingController(appService, this);

        // Enable keyboard shortcuts to switch shape mode:
        // L = Line, R = Rectangle, E = Ellipse
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (Character.toUpperCase(e.getKeyChar())) {
                    case 'L' -> appService.setShapeMode(ShapeMode.Line);
                    case 'R' -> appService.setShapeMode(ShapeMode.Rectangle);
                    case 'E' -> appService.setShapeMode(ShapeMode.Ellipse);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Drawing drawing = (Drawing) appService.getModel();
        for(Shape shape : drawing.getShapes()){
            shape.getRendererService().render(g, shape, false);
        }
    }
}
