package day_16.bitwise;

public class PascalTriagle {

	public static void main(String[] args) {
		pascalTrianle(5);
	}

	public static void pascalTrianle(int rows) {

		for (int i = 0; i < rows; i++) {
			int number = 1;
			for (int j = 0; j <= i; j++) {
				System.out.print(number + " ");
				number = number * (i - j) / (j + 1);
			}
			System.out.println();
		}
//		for (int n = 0; n < rows; n++) {
//            int number = 1;
//            // Print leading spaces for formatting
////            for (int i = 0; i < rows - n; i++) {
////                System.out.print(" ");
////            }
//            for (int k = 0; k <= n; k++) {
//                System.out.print(number + " ");
//                number = number * (n - k) / (k + 1);  // Efficient combination calculation
//            }
//            System.out.println();
//        }
	}
}
