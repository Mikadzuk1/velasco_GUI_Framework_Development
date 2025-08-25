package com.gabriel.draw.service;

import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class LineRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line ln = (Line) shape;
        Graphics2D g2 = (Graphics2D) g;
        if (xor) {
            g2.setXORMode(ln.getColor());
        } else {
            g2.setPaintMode();
            g2.setColor(ln.getColor());
        }
        Point a = ln.getLocation();
        Point b = ln.getEnd();
        g2.drawLine(a.x, a.y, b.x, b.y);
    }
}
