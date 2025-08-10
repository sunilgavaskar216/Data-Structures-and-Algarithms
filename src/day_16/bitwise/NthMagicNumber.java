package day_16.bitwise;

public class NthMagicNumber {

	public static void main(String[] args) {
//		System.out.println(isOddOrEven(8));

//		nthMagicNumber(6);
		nthMagicNumber2(10);
		int n = 4;
		int base = 2;
		int numberOfBinarydigits = (int) ((Math.log(n) / Math.log(base)) + 1);
		System.err.println(numberOfBinarydigits);

	}

	public static void nthMagicNumber(int n) {
		/*
		 * 6 = 1 1 0 5 pow-3 *1 + 5 pow-2 *1 + 5 pow-1 *0 =150
		 */
		int mul = 5;
		int sum = 0;
		while (n > 0) {
			int last = n & 1;
			sum = sum + last * mul;
			mul = mul * 5;
			n = n >> 1;
//			System.err.println(last);
		}
		System.out.println(sum);
	}

	public static void nthMagicNumber2(int n) {
		int num = Integer.parseInt(Integer.toBinaryString(n));
		int mul = 5;
		int sum = 0;
		while (num != 0) {
			int rem = num % 10;
			sum = sum + mul * rem;
			mul = mul * 5;
			num = num / 10;
		}
		System.out.println(sum);
	}

	public static String isOddOrEven(int n) {
		return (n & 1) != 0 ? "Odd" : "Even";
	}
}
