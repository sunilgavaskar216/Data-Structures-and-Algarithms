package day_14_recursion.problems;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		System.err.println(isPolindrome(12121));
//		int digits = (int) (Math.log10(1234567)+1);
//		System.out.println(digits);

//		System.out.println(polindrome("sstss"));
		String name = "sstss";
		System.out.println(polindromeUsingRecursion(name, 0, name.length() - 1));
	}

	static boolean polindromeUsingRecursion(String name, int start, int end) {

		if (start < end) {
			if (name.charAt(start) != name.charAt(end)) {
				return false;
			} else {
				return polindromeUsingRecursion(name, ++start, --end);
			}
		}

		return true;
	}

	static boolean polindrome(String name) {

		int start = 0, end = name.length() - 1;
		while (start < end) {
			if (name.charAt(start) != name.charAt(end))
				return false;
			start++;
			end--;
		}
		return true;
	}

	static boolean isPolindrome(int num) {

		return num == reverseNumber(num, 0);

//		int temp = num, sum = 0;
//		sum = reverseNumber(num, sum);
//		return temp == sum;
	}

	private static int reverseNumber(int num, int sum) {
		if (num <= 9)
			return sum * 10 + num;
		return reverseNumber(num / 10, sum * 10 + num % 10);
	}
}
