package day_16.bitwise;

import java.util.Arrays;

public class Flip_The_Array {
//	832. Flipping an Image
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = { { 1, 1, 0 }, { 1, 0, 1 }, { 0, 0, 0 } };
		flipArray(arr);

	}

	public static void flipArray(int[][] arr) {

		for (int[] row : arr) {
			for (int i = 0; i < (arr[0].length + 1) / 2; i++) {
				int temp = row[i] ^ 1;
				row[i] = row[arr[0].length - 1 - i] ^ 1;
				row[arr[0].length - 1 - i] = temp;
			}
		}
		for(int a[]:arr) {
			System.err.println(Arrays.toString(a));
		}
//		for (int i = 0; i < arr.length; i++) {
//			for (int j = 0; j < ((arr[0].length) + 1) / 2; j++) {
//				int last = arr[i][arr[0].length - 1 - j] ^ 1;
//				int first = arr[i][j] ^ 1;
//				// we'll get inverse 1=>0 1^1=0,0^1=1
//				arr[i][j] = last;
//				arr[i][arr[0].length - 1 - j] = first;
//			}
//		}
	}
}
