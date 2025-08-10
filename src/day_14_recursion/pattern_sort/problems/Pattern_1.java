package day_14_recursion.pattern_sort.problems;

public class Pattern_1 {

//	
//	*****
//	****
//	***
//	**
//	*
	public static void main(String[] args) {
//		printTriangle_1(5, 5);
//		printTriangle_1_1(5, 1);
		reverseTriangle(5, 1);

	}

	static void printTriangle_1_1(int i, int j) {
		if (i < 1)
			return;

		if (j < i) {
			System.out.print("*");
			printTriangle_1_1(i, ++j);
		} else {
			System.out.print("*");
			System.out.println();
			printTriangle_1_1(--i, 1);
		}
//		if (j == i) {
//			j = 1;
//			System.out.print("*");
//			System.out.println();
//			printTriangle_1_1(--i, j);
//		} else {
//			System.out.print("*");
//			printTriangle_1_1(i, ++j);
//		}
	}

	static void reverseTriangle(int i, int j) {
		if (i < 1)
			return;

		if (j <= i) {
			reverseTriangle(i, ++j);
			System.out.print("*");
		} else {
			reverseTriangle(--i, 1);
			System.out.println();
		}
	}

	static void printTriangle_1(int i, int j) {
		if (i < 1)
			return;

		if (j == 1) {
			j = i - 1;
			System.out.print("*");
			System.out.println();
			printTriangle_1(--i, j);
		} else {
			System.out.print("*");
			printTriangle_1(i, --j);
		}
	}
}
