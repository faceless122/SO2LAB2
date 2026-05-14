package camel;

import java.awt.Color;

/**
 * Improved Neck - shortened and better positioned
 * Author: Grok
 */
public class Neck extends AnimalPart {

    public Neck(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(160, 82, 45));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        
        // Main neck (shortened)
        Canvas.PEN.fillRect(x, y, width, height);
        
        // Rounded top for smooth head connection
        Canvas.PEN.fillOval(x - 6, y - 18, width + 12, 40);

        // Outline
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, width, height);
        Canvas.PEN.drawOval(x - 6, y - 18, width + 12, 40);
    }
}