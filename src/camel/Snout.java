package camel;

import java.awt.Color;

public class Snout extends AnimalPart {
    public Snout(int x, int y, int width, int height) {
        super(x, y, width, height, new Color(181, 101, 29));
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillOval(x, y, width, height);
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawOval(x, y, width, height);

        Canvas.PEN.fillOval(x + 8, y + 9, 7, 8);
        Canvas.PEN.fillOval(x + width - 15, y + 9, 7, 8);
    }
}