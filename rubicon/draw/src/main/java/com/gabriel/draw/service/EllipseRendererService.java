package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class EllipseRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Ellipse el = (Ellipse) shape;
        Point s = el.getLocation();
        Point e = el.getEnd();
        int x = Math.min(s.x, e.x);
        int y = Math.min(s.y, e.y);
        int w = Math.abs(e.x - s.x);
        int h = Math.abs(e.y - s.y);

        Graphics2D g2 = (Graphics2D) g;
        if (xor) {
            g2.setXORMode(el.getColor());
        } else {
            g2.setPaintMode();
            g2.setColor(el.getColor());
        }
        g2.drawOval(x, y, w, h);
    }
}
