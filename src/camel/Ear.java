package camel;

import java.awt.Color;

/**
 * Improved Camel Ear - more realistic triangular shape
 * Author: Grok
 */
public class Ear extends AnimalPart {

    public Ear(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(160, 82, 45));
    }

    @Override
    public void draw() {
        // Outer ear
        int[] xOuter = {x, x + width/2, x + width};
        int[] yOuter = {y + height - 5, y, y + height - 5};
        
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillPolygon(xOuter, yOuter, 3);
        
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawPolygon(xOuter, yOuter, 3);

        // Inner ear (lighter pinkish)
        int[] xInner = {x + 6, x + width/2, x + width - 6};
        int[] yInner = {y + height - 12, y + 12, y + height - 12};
        
        Canvas.PEN.setColor(new Color(205, 92, 92));
        Canvas.PEN.fillPolygon(xInner, yInner, 3);
    }
}