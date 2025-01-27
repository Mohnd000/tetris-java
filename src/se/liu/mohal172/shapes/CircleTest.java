package se.liu.mohal172.shapes;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
  CircleTest is a test class that demonstrates the usage of the Circle class.
 */
public class CircleTest
{

    public static void main(String[] args) {
	// Create an ArrayList to store Circle objects
	final List<Circle> circles = new ArrayList<>();

	// Create two Circle objects
	Circle circle = new Circle(2, 3, 1, Color.BLACK);
	Circle circle1 = new Circle(3, 4, 2, Color.BLUE);

	// Add the Circle objects to the ArrayList
	circles.add(circle);
	circles.add(circle1);

	// Iterate over the Circle objects in the ArrayList and print their coordinates
	for (Circle element : circles) {
	    System.out.println("x: " + element.getX());
	    System.out.println("y: " + element.getY());

	}
    }
}
