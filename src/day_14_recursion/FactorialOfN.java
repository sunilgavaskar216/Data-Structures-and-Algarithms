package day_14_recursion;

public class FactorialOfN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.err.println(factorial(5));
	}

	/*
	 * factoratil pf 5= 5*4*3*2*1
	 */
	public static long factorial(long num) {

		if (num == 2) {
			return num;
		}
		return num * factorial(num - 1);
	}
}
