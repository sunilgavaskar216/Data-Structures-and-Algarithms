package day_8_arrays;

import java.util.Arrays;

public class MultidemenstionalArray {

	public static void main(String[] args) {

		int[][] arr = new int[][] { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 8,7,2 }, { 1, 2, 3, 4 } };
		int[] row = arr[1];

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		for (int i = 0; i < arr.length; i++) {
			System.err.println(Arrays.toString(arr[i]));
		}
		for(int[] i:arr) {
			System.out.println(Arrays.toString(i));
		}

	}
}
