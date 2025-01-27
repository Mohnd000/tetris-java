package se.liu.mohal172.labb1;

public class Exercise10
{
    public static void main(String[] args) {

	int number = 16777216;
	float decimal = number;
	int integerAgain = (int)decimal;

	int big = 2147483647;
	int bigger = big+1;

	long longBigger = bigger;

	long bigger1 = (long)big+1;


	System.out.println("number: "+number);
	System.out.println("decimal: "+decimal);
	System.out.println("integerAgain: "+integerAgain);
	System.out.println("########################");
	System.out.println("bigger: "+bigger);
	System.out.println("lbigger: "+longBigger);
	System.out.println("biggerr: "+bigger1);


    }




}
