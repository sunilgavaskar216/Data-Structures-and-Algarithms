package day_5_arrays.problems;

import java.util.Arrays;

public class Transpose_Matrix {
//	867. Transpose Matrix

	public static void main(String[] args) {
		/*
		 * Example 1: Input: matrix = [1,2,3], [4,5,6], [7,8,9]
		 * 
		 * Output: [1,4,7], [2,5,8], [3,6,9]
		 * 
		 * 
		 * Example 2: Input: matrix = [[1,2,3],[4,5,6]] Output: [[1,4],[2,5],[3,6]]
		 */
//		int[][] arr= {
//				{1,2,3},
//				{4,5,6},
//				{7,8,9}
//		};
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, };
		int[][] result = transpose(arr);
		for(int num[]:result) {
			System.err.println(Arrays.toString(num));
		}
	}

	public static int[][] transpose(int[][] matrix) {

		int row = matrix.length;
		int col = matrix[0].length;

		int[][] arr = new int[col][row];

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
//				arr[0][0]    // rows into columns
//				arr[1][0]
//				arr[2][0]
				arr[j][i] = matrix[i][j];
			}
		}
		return arr;
		
//		int row = matrix.length;
//	    int col = matrix[0].length;
//
//	    int[][] result = new int[col][row];
//
//	    for (int i = 0; i < row; i++) {
//	        for (int j = 0; j < col; j++) {
//	            result[j][i] = matrix[i][j];
//	        }
//	    }
//	    return result;
	}

}
