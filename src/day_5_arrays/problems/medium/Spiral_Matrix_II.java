package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Spiral_Matrix_II {
//	59 Spiral Matrix II

	public static void main(String[] args) {
		int n=3;
		int[][] arr=generateMatrix(n);
		
		for(int[] a:arr) {
			System.out.println(Arrays.toString(a));
		}
	}

	public static int[][] generateMatrix(int n) {
		int[][] arr = new int[n][n];

		int k = 1;
		int top = 0, bottom = n - 1;
		int left = 0, right = n - 1;

		while (left <= right && top <= bottom) {

//				top
			for (int i = left; i <= right; i++) {
				arr[top][i] = k;
				k++;
			}
			top++;
//				right
			for (int i = top; i <= bottom; i++) {
				arr[i][right] = k;
				k++;
			}
			right--;

//				bottom
			if (top <= bottom) {
				for (int i = right; i >= left; i--) {
					arr[bottom][i] = k;
					k++;
				}
				bottom--;
			}

//			left
			if (left <= right) {
				for (int i = bottom; i >= top; i--) {
					arr[i][left] = k;
					k++;
				}
				left++;
			}

		}
		return arr;
	}
}
