package se.liu.mohal172.labb1;

public class Exercise5
{
    public static void main(String[] args) {for (int f = 0; f <= 34; f++) {System.out.println(f + "-fakultet: " + factorial(f));}}

    /**
     * Calculates f! given f.
     *
     * @param f
     *
     * @return f!
     */
    private static int factorial(int f) {
	int result = 1;
	if (f == 0){return 1;}
	else{for (int i = 1; i <= f; i++) {
	    result *= i; }}
	return result;}
}

