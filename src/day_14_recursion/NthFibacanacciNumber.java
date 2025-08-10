package day_14_recursion;

public class NthFibacanacciNumber {

	public static void main(String[] args) {
//		BasicFibanacciNumber(5);
//		for(int i=1;i<=10;i++) {
//			System.err.print(fibNum(i)+" ");	
		System.err.print(fibNum(6) + " ");
//		fibNum(50) for this won't give the answer because of 
//		same operation doing again and again ex:fib(45) comes in 49,48,47.. 
//		}
	}
//	0 1 1 2 3 5 8  numbers
//	0 1 2 3 4 5 6  indexes

	public static int fibNum(int n) {

		if (n <= 1) {
			return n;
		}
		return fibNum(n - 1) + fibNum(n - 2);
//		return fibNum(n - 2) + fibNum(n - 1); //gives same answer
	}

	public static void BasicFibanacciNumber(int n) {

		int a = 0, b = 1, c = 0;
		System.err.print(a + " " + b + " ");
		while (n != 0) {
			c = a + b;
			a = b;
			b = c;
			System.err.print(c + " ");
			n--;
		}
	}

	public static int fib(int n) {
		if (n <= 1)
			return n;

		return fib(n - 1) + fib(n - 2);
	}

}
//
//Evaluate fibonacci(3)
//
//🔍
//
//Dry Run (Step-by-step execution)
//
//fibonacci(3)
//= fibonacci(2) + fibonacci(1)
//
//Now:
//fibonacci(2)
//= fibonacci(1) + fibonacci(0)
//
//  fibonacci(1) = 1  ← base case
//  fibonacci(0) = 0  ← base case
//
//So:
//fibonacci(2) = 1 + 0 = 1
//
//We also had:
//fibonacci(1) = 1  ← base case
//
//Final:
//fibonacci(3) = fibonacci(2) + fibonacci(1)
//             = 1 + 1
//             = 2
