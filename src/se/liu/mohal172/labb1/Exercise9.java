package se.liu.mohal172.labb1;

import javax.swing.*;

public class Exercise9
{

    public static void main(String[] args) {
	String input = JOptionPane.showInputDialog("Please input a value");


	System.out.println("Roten ur " + input + " är " + findRoot(input));

    }

    public static double findRoot(String input) {

	int x =  Integer.parseInt(input);





	double guess = x;

	for (int i = 1; i <= 10; i++) {

	    guess -= (guess * guess - x) / (2 * guess);

	    //if (i == 10){
		//return guess;
	    //}


	}
	return guess;


	//double result = Double.parseDouble(input);
	//return result;
    }


}
