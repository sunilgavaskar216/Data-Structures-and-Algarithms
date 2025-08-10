package day_14_recursion.problems;

public class Sum_1_N {

	public static void main(String[] args) {

		int n = 10;
		System.err.println(sumOf(n));
	}

	static int sumOf(int n) {

		if (n == 0)
			return 0;

		return n + sumOf(n - 1);
	}

	static int sumOf_1_N(int n, int sum) {

		if (n == 0)
			return 0;

		return n + sumOf_1_N(n - 1, sum + n);
	}

}
