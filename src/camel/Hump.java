package camel;

import java.awt.Color;

/**
 * Hump of the Camel - Aggregate
 * Author: Grok
 */
public class Hump extends AnimalPart {

    public Hump(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(139, 69, 19));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);
    }
}