package day_6_conditions_loops;

import java.util.Scanner;

public class Fibanacci_Number {
	
	public static int nthFibanacciNumber(int n) {
		if(n==0) return 0;
		if(n==1) return 0;
		
		
		int a=0,b=1,c=0,count=2;
		
		while(count<=n) {
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
			count++;
		}
		return c;
	}

	public static void main(String[] args) {
		
		System.out.println("Enter the n value: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("Nth fibanacci number is :"+nthFibanacciNumber(n));
		
		
		
		
//		int a=0,b=1,c=0,count=0;
//		while(count<=n) {
//			System.out.println(a);
//			c=a+b;
//			a=b;
//			b=c;
//			count++;
//		}
//		while(c<=n) {
//			System.out.println(a);
//			c=a+b;
//			a=b;
//			b=c;
//		}
	
	}
//	 public static void main(String[] args) {
//	        int n = 10; // Number of terms to print
//	        System.out.print("Fibonacci Series: ");
//	        for (int i = 0; i < n; i++) {
//	            System.out.print(fibonacci(i) + (i < n - 1 ? ", " : ""));
//	        }
//	        System.out.println(); // New line after printing the series
//	    }
//	    public static int fibonacci(int n) {
//	        if (n == 0) return 0;
//	        if (n == 1) return 1;
//	        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive call
//	    }
}
