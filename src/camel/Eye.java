package camel;

import java.awt.Color;

public class Eye extends AnimalPart {
    public Eye(int x, int y, int width, int height) {
        super(x, y, width, height, Color.WHITE);
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(x, y, width, height);
        
        Canvas.PEN.setColor(new Color(20, 60, 100));
        Canvas.PEN.fillOval(x + 4, y + 5, width - 8, height - 8);
        
        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.fillOval(x + 8, y + 8, 8, 10);
        
        Canvas.PEN.setColor(Color.WHITE);
        Canvas.PEN.fillOval(x + 10, y + 7, 4, 4); // highlight
    }
}