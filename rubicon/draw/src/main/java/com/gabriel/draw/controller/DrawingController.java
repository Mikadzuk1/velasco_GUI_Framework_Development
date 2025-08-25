package com.gabriel.draw.controller;

import com.gabriel.draw.model.Line;
import com.gabriel.draw.model.Rectangle;
import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController  implements MouseListener, MouseMotionListener {
    private Point dragEnd;
    final private DrawingView drawingView;

    Shape activeShape;
    AppService appService;
     public DrawingController(AppService appService, DrawingView drawingView){
        this.appService = appService;
         this.drawingView = drawingView;
         drawingView.addMouseListener(this);
         drawingView.addMouseMotionListener(this);
         appService.setDrawMode(DrawMode.Idle);
         if (appService.getShapeMode() == null) {
             appService.setShapeMode(ShapeMode.Line);
         }
     }
    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mousePressed(MouseEvent e) {
        if(appService.getDrawMode() == DrawMode.Idle) {
            Point start = e.getPoint();
            switch (appService.getShapeMode()) {
                case Line -> activeShape = new Line(start, start);
                case Rectangle -> activeShape = new Rectangle(start, start);
                case Ellipse -> activeShape = new Ellipse(start, start);
            }
            if (activeShape != null) {
                activeShape.getRendererService().render(drawingView.getGraphics(), activeShape, false);
                appService.setDrawMode(DrawMode.MousePressed);
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
         if(appService.getDrawMode() == DrawMode.MousePressed){
             dragEnd = e.getPoint();
             appService.scale(activeShape,dragEnd);
             activeShape.getRendererService().render(drawingView.getGraphics(), activeShape,true );
             appService.create(activeShape);
             appService.setDrawMode(DrawMode.Idle);
             drawingView.repaint();
         }
    }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }

    @Override
    public void mouseDragged(MouseEvent e) {
        if(appService.getDrawMode() == DrawMode.MousePressed) {
            dragEnd = e.getPoint();
            activeShape.getRendererService().render(drawingView.getGraphics(), activeShape,true );
            appService.scale(activeShape,dragEnd);
            activeShape.getRendererService().render(drawingView.getGraphics(), activeShape,true );
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) { }
}
