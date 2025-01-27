package se.liu.mohal172.shapes;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ShapeTest
{

      // Tests different shapes by creating instances of various Shape implementations
    // and adding them to a list.

    public static void main(String[] args) {
	 final List<Shape> shapes = new ArrayList<>();

	Shape circle = new Circle(2, 3,1,Color.BLACK);
	Shape rectangle = new Rectangle(2,4,5,6,Color.BLACK);
	Shape text = new Text(3,"won",4,5,Color.BLACK);

	shapes.add(circle);
	shapes.add(rectangle);
	shapes.add(text);

	for(Shape shape : shapes){
	    System.out.println(shape);
	}

    }
}
