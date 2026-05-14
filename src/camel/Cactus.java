package camel;

import java.awt.Color;

/**
 * Improved Cactus with more realistic arms and spines
 */
public class Cactus extends AnimalPart {

    public Cactus(int x, int y, int height) {
        super(x, y, 35, height, new Color(34, 139, 34));
    }

    @Override
    public void draw() {
        // Main trunk
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillRect(x + 8, y, 18, height);
        
        // Left arm
        Canvas.PEN.fillRect(x - 10, y + 35, 18, 55);
        // Right arm
        Canvas.PEN.fillRect(x + 25, y + 55, 16, 48);

        // Spines
        Canvas.PEN.setColor(new Color(144, 238, 144));
        for (int i = 0; i < height / 18; i++) {
            int ly = y + 15 + i * 18;
            Canvas.PEN.drawLine(x + 26, ly, x + 38, ly);     // right spines
            Canvas.PEN.drawLine(x + 8, ly, x - 5, ly);       // left spines
        }

        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x + 8, y, 18, height);
        Canvas.PEN.drawRect(x - 10, y + 35, 18, 55);
        Canvas.PEN.drawRect(x + 25, y + 55, 16, 48);
    }
}