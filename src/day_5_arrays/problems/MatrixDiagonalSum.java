package day_5_arrays.problems;

public class MatrixDiagonalSum {
//	1572. Matrix Diagonal Sum
	public static void main(String[] args) {

		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		System.out.println(diagonalSum(arr));
	}

	public static int diagonalSum(int[][] mat) {
		int sum = 0;
		int l = mat.length;
		for (int i = 0; i < mat.length; i++) {
			sum = sum + mat[i][i];
			sum = sum + mat[i][l - 1 - i];
			// when i middle of the 2d array then the middle value will consider
			// 2 times when mat.length value is odd (3x3,5x5,7x7)
		}
		if ((l & 1) == 0) { // check wheathe number is even or odd result is 0 if n is even
			return sum;
		}
		return sum - mat[l / 2][l / 2];
	}

	public static int diagonalSum_2(int[][] mat) {
		int sum = 0;

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {

				if (i == j || j == mat[i].length - 1 - i) {
					sum = sum + mat[i][j];
				}
			}
		}

		return sum;

	}
}
