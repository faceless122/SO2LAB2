package camel;

import java.awt.Point;
import java.util.ArrayList;

/**
 * Improved Camel with better proportions and shadows
 */
public class Camel extends AnimalPart {

    private Body body;
    private Neck neck;
    private Head head;
    private Tail tail;
    private ArrayList<Hump> humps;
    private ArrayList<Leg> legs;
    private Eye eye;
    private Ear ear;
    private Snout snout;

    public Camel(int x, int y, int width, int height) {
        super(x, y, width, height, new java.awt.Color(160, 82, 45));

        body = new Body(x + 35, y + 45, width - 55, height - 55);
        neck = new Neck(x + 185, y + 35, 38, 95);   // shorter height (was 115)
        head = new Head(x + 212, y - 18, 78, 58);
        tail = new Tail(x + 24, y + 100, 12, 130);   // thinner + much longer

        humps = new ArrayList<>();
        humps.add(new Hump(x + 65, y + 8, 58, 72));
        humps.add(new Hump(x + 145, y + 10, 52, 68));

        legs = new ArrayList<>();
        legs.add(new Leg(x + 52, y + 125, 26, 115, true));
        legs.add(new Leg(x + 92, y + 125, 26, 115, false));
        legs.add(new Leg(x + 152, y + 125, 26, 115, true));
        legs.add(new Leg(x + 192, y + 125, 26, 115, false));

        eye = new Eye(x + 252, y - 8, 20, 22);
        ear = new Ear(x + 265, y - 35, 28, 30);
        snout = new Snout(x + 278, y - 5, 38, 24);
    }

    @Override
    public void draw() {
        // Shadow first
        drawShadow();

        for (Leg leg : legs) leg.draw();
        tail.draw();
        body.draw();
        for (Hump h : humps) h.draw();
        neck.draw();
        head.draw();
        ear.draw();
        eye.draw();
        snout.draw();
    }

    private void drawShadow() {
        Canvas.PEN.setColor(new java.awt.Color(0, 0, 0, 60));
        Canvas.PEN.fillOval(x + 30, y + 165, width - 40, 25);
    }

    public void draw(boolean withDetails) {
        draw();
    }

    @Override
    public void moveTo(int left, int bottom) {
        super.moveTo(left, bottom);
    }

    @Override
    public Point address() { return new Point(x, y); }
    @Override
    public int width() { return width; }
    @Override
    public int height() { return height; }
}