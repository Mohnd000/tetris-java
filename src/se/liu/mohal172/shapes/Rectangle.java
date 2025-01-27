package se.liu.mohal172.shapes;

import java.awt.*;
/**
  The Rectangle class represents a rectangular shape.
  It extends the AbstractShape class.
 */
public class Rectangle extends AbstractShape
{
    private int width;
    private int  height;

     // Constructs a Rectangle object with the specified width, height, position, and color.

    public Rectangle(final int width, final int height,final int x,final int y,final Color color) {
	super(x, y, color);


	this.width = width;
	this.height = height;

    }

     // Returns a string representation of the Rectangle object.

    @Override public String toString() {
	return "Rectangle{" + "x=" + x + ", y=" + y + ", width=" + width + ", height=" + height + ", color=" + color + '}';
    }

     // Draws the rectangle using the specified Graphics object.

    @Override public void draw(final Graphics g) {
	g.setColor(color);
	g.drawRect(x, y, width, height);
    }

}
