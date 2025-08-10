package day_5_arrays.problems.medium;

import java.util.ArrayList;
import java.util.List;

public class Spiral_Matrix {
//	54. Spiral Matrix
	/*
	 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]] Output: [1,2,3,6,9,8,7,4,5]
	 */

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, };
//		Output: [1,2,3,4,8,12,11,10,9,5,6,7]
		System.err.println(spiralOrder(arr));
	}

	public static List<Integer> spiralOrder(int[][] matrix) {
		/*
		 * Top Row → (Left to Right) Right Column ↓ (Top to Bottom) Bottom Row ← (Right
		 * to Left) Left Column ↑ (Bottom to Top) Repeat this layer by layer, until all
		 * elements are visited.
		 */
		
		List<Integer> list = new ArrayList<>();
		if (matrix.length == 0) return list;

		int top = 0, bottom = matrix.length-1;
		int left = 0, right = matrix[0].length-1;

		while (top <= bottom && left <= right) {

//			top
			for (int i = left; i <= right; i++) {
				list.add(matrix[top][i]);
			}
			top++;

//			right
			for (int i = top; i <= bottom; i++) {
				list.add(matrix[i][right]);
			}
			right--;
//			bottom
			if (top <= bottom) {
				for (int i = right; i >= left; i--) {
					list.add(matrix[bottom][i]);
				}
				bottom--;
			}

//			left
			if (left <= right) {
				for (int i = bottom; i >= top; i--) {
					list.add(matrix[i][left]);
				}
				left++;
			}
		}

		return list;
	}
}
