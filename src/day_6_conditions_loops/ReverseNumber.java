package day_6_conditions_loops;

import java.util.Scanner;

public class ReverseNumber {

	
	public static int reverseNumber(int n) {
		int sum=0;
		
		while(n!=0) {
			sum=sum*10+n%10;
			n=n/10;
		}
		return sum;
	}
	public static void main(String[] args) {
		System.err.println(reverseNumber((new Scanner(System.in).nextInt())));

	}

}
