package day_14_recursion.problems;

public class Factorial_of_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(factorial(5));
	}

	
	static int factorial(int n) {
		
		if(n==2) return n;
		System.err.println(n);
		return n*factorial(n-1);
	}
}
