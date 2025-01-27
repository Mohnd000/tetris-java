package se.liu.mohal172.labb1;

import javax.swing.*;

public class Exercise7
{

    public static void main(String[] args){
	String input = JOptionPane.showInputDialog("Please input a value");
	switch (input){

	    case "for" :
		sumFor(10, 20);
		break;
	    case "while":
		sumWhile(10,20);
		break;
	    default:
		System.out.println("Wrong input");



	}
    }

    public static void sumFor(int min, int max){

	int summa = 0;

	for ( int i = min; i <= max; i++) {
	    summa += i;
	    System.out.println("Nu har summa värdet " + summa);}

    }
    public static void sumWhile(int min, int max){

	int result = 0;
	int i = min;
	while (i <= max) {

	    result += i;
	    i++;
	    System.out.println("Nu har result värdet while " + result);
	}



    }
}



