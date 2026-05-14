package camel;

import java.awt.Color;
import java.awt.Point;

/**
 * Abstract superclass for all camel body parts.
 * Author: Grok
 */
public abstract class AnimalPart implements LocatedRectangle {
    protected int x, y;
    protected int width, height;
    protected Color color;

    public AnimalPart(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public abstract void draw();

    public void moveTo(int left, int bottom) {
        this.x = left;
        this.y = bottom;
    }

    @Override
    public Point address() {
        return new Point(x, y);
    }

    @Override
    public int width() { return width; }

    @Override
    public int height() { return height; }
}