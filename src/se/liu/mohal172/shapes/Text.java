package se.liu.mohal172.shapes;

import java.awt.*;

public class Text extends AbstractShape
{


    private int size;
    private String text;


     // Creates a new Text instance with the given size, text, position, and color.

    public Text(final int size, final String text,final int x,final int y,final Color color) {
	super(x, y, color);


	this.size = size;
	this.text = text;

    }


    @Override public String toString() {
	return "Text{" + "x=" + x + ", y=" + y + ", size=" + size + ", text='" + text + '\'' + ", color=" + color + '}';
    }



    @Override public void draw(final Graphics g) {
	g.setColor(color);
	g.setFont(new Font("serif", Font.PLAIN, size));
	g.drawString(text, x, y);
    }
}
