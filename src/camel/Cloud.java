package camel;

import java.awt.Color;

/**
 * Cloud decoration for the sky
 * Author: Grok
 */
public class Cloud extends AnimalPart {

    public Cloud(int x, int y, int width, int height) {
        super(x, y, width, height, Color.WHITE);
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.fillOval(x + width/3, y - height/3, width * 2/3, height);
        Canvas.PEN.fillOval(x + width*2/3 - 10, y, width/2, height * 4/5);
        
        Canvas.PEN.setColor(Color.LIGHT_GRAY);
        Canvas.PEN.drawOval(x, y, width, height);
    }
}