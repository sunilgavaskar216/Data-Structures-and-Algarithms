package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Set_Matrix_Zeroes {
//	73. Set Matrix Zeroes

	public static void main(String[] args) {
		/*
		 * Input: matrix = [[1,1,1],[1,0,1],[1,1,1]] Output: [[1,0,1],[0,0,0],[1,0,1]]
		 * [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
		 */
//		int[][] arr= {{1,1,1},{1,0,1},{1,1,1}};
		int[][] arr = { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } };
		setZeroes(arr);
	}

	public static void setZeroes(int[][] matrix) {
		int m = matrix.length;
		int n = matrix[0].length;
		int[][] matrixTemp = new int[m][n];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				matrixTemp[i][j] = matrix[i][j];
			}
		}
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (matrix[i][j] == 0) {
					makeRowZero(matrixTemp, i, n);
					makeColZero(matrixTemp, j);
				}
			}
		}
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				matrix[i][j] = matrixTemp[i][j];
			}
		}
		for (int[] a : matrix) {
			System.out.println(Arrays.toString(a));
		}

	}

	static void makeRowZero(int[][] matrix, int index, int m) {
		matrix[index] = new int[m];
	}

	static void makeColZero(int[][] matrix, int index) {
		for (int row[] : matrix) {
			row[index] = 0;
		}
	}
}
