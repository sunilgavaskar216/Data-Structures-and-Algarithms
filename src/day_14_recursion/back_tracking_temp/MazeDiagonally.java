package day_14_recursion.back_tracking_temp;

public class MazeDiagonally {

	public static void main(String[] args) {
//		mazeDiagonal("", 3, 3);
		mazeDiagonal("", 0,0);
	}

	static void mazeDiagonal(String p, int r, int c) {

		if (r == 3 && c == 3) {
			System.out.println(p);
			return;
		}

		if (r > 1 && c > 1) {
			// when row or col is at edge case like 1,3 or 3,1 diagonal traverse is not
			// possible
			mazeDiagonal(p + 'D', r - 1, c - 1);
		}
		if (r > 1) {
			mazeDiagonal(p + 'V', r - 1, c);
		}
		if (c > 1) {
			mazeDiagonal(p + 'H', r, c - 1);
		}

	}
}
