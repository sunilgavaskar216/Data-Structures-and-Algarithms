package day_14_recursion.problems;

public class Rever_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		System.out.println(reversed_number(1234));
		System.out.println(reverseNumber(1234, 0));
	}

	static int reverseNumber(int num, int sum) {

//		if (num == 0)
//			return sum;
		if (num <= 9)
			return sum * 10 + num;
		return reverseNumber(num / 10, sum * 10 + num % 10);
	}

	static int reversed_number(int num) {

		int sum = 0;

		while (num != 0) {

			int d = num % 10;
			sum = sum * 10 + d;
			num = num / 10;
		}
		return sum;
	}
}
