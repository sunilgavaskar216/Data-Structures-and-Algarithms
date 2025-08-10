package day_16.maths;

public class Find_sqrt_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 40, decimalCount = 2;
		System.err.printf("value %.2f",sqrt_2(n, decimalCount));
	}

//	O(logn) binary search
	public static double sqrt_2(int n, int decimalCount) {

		int start = 0, end = n;
		double sqrt = 0.0;
		while (start < end) {
			int mid = start + (end - start) / 2;

			if (mid * mid == n) {
				return mid;

			} else if (mid * mid > n) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}

		double decCount = 0.1;
		for (int i = 0; i < decimalCount; i++) {

			while (sqrt * sqrt <= n) {
				sqrt = sqrt + decCount;
			}
			sqrt = sqrt - decCount; //value exceed the n value
			decCount=decCount/10; // 0.1/10 =0.01
		}
		return sqrt;
	}
}
