package se.liu.mohal172.shapes;

import java.awt.*;
/**
  The Shape interface defines common methods for getting the position, color, and drawing the shape.
 */

public interface Shape
{
    int getX();
    int getY();
    Color getColor();
    public void draw(final Graphics g);

}
