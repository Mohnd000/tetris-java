package se.liu.mohal172.shapes;

import java.awt.*;
import java.util.Objects;

/**
  AbstractShape is an abstract class that implements the Shape interface. It provides common functionality
  and state for shapes.
 */
public abstract class AbstractShape implements Shape
{


    protected int x;
    protected int y;
    protected Color color;

    @Override public boolean equals(final Object o) {
	if (this == o) {
	    return true;
	}
	if (o == null || getClass() != o.getClass()) {
	    return false;
	}
	final AbstractShape that = (AbstractShape) o;
	return getX() == that.getX() && getY() == that.getY();
    }

    @Override public int hashCode() {
	return Objects.hash(getX(), getY());
    }

     // Constructs an AbstractShape with the specified coordinates and color.

    protected AbstractShape(final int x, final int y, final Color color) {
	this.x = x;
	this.y = y;
	this.color = color;
    }

    @Override public int getX() {
	return x;
    }

    @Override public int getY() {
	return y;
    }

    @Override public Color getColor() {
	return color;
    }
}
