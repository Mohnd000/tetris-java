package se.liu.mohal172.labb1;

public class Exercise2
{
    public static void main(String[] args){final int min = 10;final int max = 20; sumFor(min, max); sumWhile(min,max);}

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


