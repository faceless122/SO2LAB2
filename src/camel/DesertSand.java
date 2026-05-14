package camel;

import java.awt.Color;

/**
 * Improved DesertSand with dunes and richer texture
 * Author: Grok
 */
public class DesertSand extends AnimalPart {

    public DesertSand(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(238, 214, 175));
    }

    @Override
    public void draw() {
        // Base sand
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillRect(x, y, width, height);

        // Sand dunes (gentle hills)
        Canvas.PEN.setColor(new Color(225, 195, 150));
        Canvas.PEN.fillOval(x - 100, y + 80, 800, 180);
        Canvas.PEN.fillOval(x + 500, y + 60, 700, 160);
        Canvas.PEN.fillOval(x + 1100, y + 100, 650, 140);

        // Fine sand texture (dots)
        Canvas.PEN.setColor(new Color(210, 180, 140));
        for (int i = 0; i < 450; i++) {
            int rx = RandomNumber.between(x, x + width);
            int ry = RandomNumber.between(y, y + height);
            Canvas.PEN.fillOval(rx, ry, 3, 3);
        }

        // Extra small dots for more realism
        Canvas.PEN.setColor(new Color(200, 170, 130));
        for (int i = 0; i < 300; i++) {
            int rx = RandomNumber.between(x, x + width);
            int ry = RandomNumber.between(y + 50, y + height);
            Canvas.PEN.fillOval(rx, ry, 2, 2);
        }
    }
}