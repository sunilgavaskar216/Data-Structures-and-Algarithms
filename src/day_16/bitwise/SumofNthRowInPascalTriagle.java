package day_16.bitwise;

public class SumofNthRowInPascalTriagle {
//	The sum of the nth row (0-indexed) in Pascal's Triangle is:
//	Sum =2 power n
//	Sum=2 n
//	 
//	For example:
//	Row 0: 1 → sum = 1 = 2⁰
//	Row 1: 1 1 → sum = 2 = 2¹
//	Row 2: 1 2 1 → sum = 4 = 2²
//	Row 3: 1 3 3 1 → sum = 8 = 2³
//	etc.
	public static void main(String[] args) {
		int n = 1;
		sumOfNth_1(n);
		sumOfNth_2(n);
	}

	public static void sumOfNth_2(int n) {
		System.err.println(1 << n - 1);
	}

	public static void sumOfNth_1(int n) {
		System.out.println((int) Math.pow(2, n - 1));
	}
}
