package camel;

import java.awt.Color;

public class Head extends AnimalPart {
    public Head(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(160, 82, 45));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);
    }
}