package camel;

import java.awt.Color;

/**
 * Improved Camel Body
 */
public class Body extends AnimalPart {

    public Body(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(160, 82, 45));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height + 20);           // main body
        Canvas.PEN.fillRect(x + 20, y + 10, width - 40, height); // smooth connection

        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height + 20);
    }
}