package camel;

import java.awt.Color;

/**
 * Thin and Long Camel Tail
 * Author: Grok
 */
public class Tail extends AnimalPart {

    public Tail(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(160, 82, 45));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        
        // Long thin tail body (slightly curved)
        Canvas.PEN.fillRect(x, y, width, height);                    // main tail
        Canvas.PEN.fillRect(x - 3, y + height/2, width + 6, height/2); // thickness variation
        
        // Thin curved end
        Canvas.PEN.fillOval(x - 8, y + height - 25, width + 12, 35);

        // Tail tuft at the end (small and bushy)
        //Canvas.PEN.setColor(new Color(90, 60, 35));
        //Canvas.PEN.fillOval(x - 88, y + height - 35, width + 22, 32);
        
        // Outline
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, width, height);
        Canvas.PEN.drawOval(x - 8, y + height - 25, width + 12, 35);
        //Canvas.PEN.drawOval(x - 18, y + height - 35, width + 22, 32);
    }
}