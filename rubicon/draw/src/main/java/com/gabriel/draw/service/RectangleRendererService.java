package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class RectangleRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle rect = (Rectangle) shape;
        Point s = rect.getLocation();
        Point e = rect.getEnd();
        int x = Math.min(s.x, e.x);
        int y = Math.min(s.y, e.y);
        int w = Math.abs(e.x - s.x);
        int h = Math.abs(e.y - s.y);

        Graphics2D g2 = (Graphics2D) g;
        if (xor) {
            g2.setXORMode(rect.getColor());
        } else {
            g2.setPaintMode();
            g2.setColor(rect.getColor());
        }
        g2.drawRect(x, y, w, h);
    }
}
