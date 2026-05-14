package camel;

import java.awt.Color;

/**
 * Sun object
 * Author: Grok
 */
public class Sun extends AnimalPart {

    public Sun(int x, int y, int radius) {
        super(x, y, radius, radius, new Color(255, 223, 0));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);

        // Rays
        Canvas.PEN.setColor(new Color(255, 200, 0));
        for (int i = 0; i < 12; i++) {
            double angle = i * Math.PI * 2 / 12;
            int x1 = x + width/2 + (int)(Math.cos(angle) * (width + 10));
            int y1 = y + height/2 + (int)(Math.sin(angle) * (height + 10));
            int x2 = x + width/2 + (int)(Math.cos(angle) * (width + 30));
            int y2 = y + height/2 + (int)(Math.sin(angle) * (height + 30));
            Canvas.PEN.drawLine(x1, y1, x2, y2);
        }
    }
}