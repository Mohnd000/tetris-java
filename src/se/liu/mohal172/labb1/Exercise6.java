package se.liu.mohal172.labb1;


public class Exercise6
{
    public static void main(String[] args) {


	for (int n = 2; n <= 100; n++){

	    if (isPrime(n)){
	    System.out.println(n);
	}}
    }


    public static boolean isPrime(int number) {

	for (int i = 2; i < number; i++) {
	    int rest = number % i;
	    if (rest == 0)
	    {
		return false;
	    }
	}
	return true;
    }
}