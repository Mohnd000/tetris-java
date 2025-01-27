package se.liu.mohal172.labb1;


import javax.swing.*;

public class Exercise4
{





    public static void main(String[] args){ String input =
	    JOptionPane.showInputDialog("Please input a value");
	int tabell = Integer.parseInt(input);
	multi(tabell);  }


    public static void multi(int tabell){






	for ( int i= 0; i <= 12; i++) {

	    int result = i * tabell;



	    System.out.println( i + " * "+tabell + " = " + result);
	}



    }



}
