package camel;

import java.awt.Color;

/**
 * Improved Legs with better thickness and knees
 */
public class Leg extends AnimalPart {
    private boolean hasKnee;

    public Leg(int x, int y, int width, int height, boolean hasKnee) {
        super(x, y, width, height, new Color(160, 82, 45));
        this.hasKnee = hasKnee;
    }

    @Override
    public void draw() {
        Canvas.PEN.setColor(color);
        Canvas.PEN.fillRect(x, y, width, height);

        if (hasKnee) {
            Canvas.PEN.setColor(new Color(139, 69, 19));
            Canvas.PEN.fillRect(x, y + 45, width, 35);
        }

        // Hoof
        Canvas.PEN.setColor(new Color(50, 50, 50));
        Canvas.PEN.fillRect(x - 2, y + height - 18, width + 4, 18);

        Canvas.PEN.setColor(Color.BLACK);
        Canvas.PEN.drawRect(x, y, width, height);
    }
}