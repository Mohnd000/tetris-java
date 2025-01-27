package se.liu.mohal172.shapes;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
  DiagramComponent is a custom component that extends JComponent and is used for drawing diagram components.
 */
public class DiagramComponent extends JComponent
{
    private List<Shape> shapes;

    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);

// Iterate over the shapes and draw them
	for (Shape s : shapes) {
	    s.draw(g);
	}



    }

     // Constructs a new DiagramComponent object.

    public DiagramComponent() {
	shapes = new ArrayList<>();
    }

     // Adds a shape to the diagram.

    public void addShape(Shape s) {
	shapes.add(s);

    }
}
