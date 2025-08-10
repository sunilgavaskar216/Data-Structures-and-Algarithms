package day_16.maths;

public class Find_GCD_and_LCM {
//	Used For	Reducing fractions, calendar/time problems, array math
	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		System.out.println(findgcd(6, 18));
		System.out.println(findGCD(8,6));
		System.out.println(findLCM(8,6));
	}

	public static int findgcd(int a,int b) {
		while(b!=0) {
			int temp=b;
			b=a%b;
			a=temp;
		}
		return a;
	}
	public static int findLCM(int a,int b) {
//		The product of LCM and GCD of two numbers is equal to the product 
//		of the numbers themselves: a×b = GCD(a,b)×LCM(a,b)
//		LCM(a,b) = axb / GCD(a,b)
		return (a*b)/findGCD(a, b);
	}
	public static int findGCD(int a,int b) {
		
		if(b==0) return a;
		
		return findgcd(b, a%b); // CORRECT (Standard Euclidean algorithm)
//		return findgcd(b%a,a); // If a = 0, causes b % a → division by zero
	}
}
