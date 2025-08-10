package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Spiral_Matrix_III {
//	885. Spiral Matrix III

	public static void main(String[] args) {
		int rows = 5, cols = 6, rStart = 1, cStart = 4;
		int[][] arr = spiralMatrixIII(rows, cols, rStart, cStart);
		for (int a[] : arr) {
			System.out.println(Arrays.toString(a));
		}
	}

	public static int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {

		int n = rows * cols;
		int[][] arr = new int[n][2];
		int arrIndex = 0;
		int step = 1;
		while (arrIndex < n) {
			// move right
			for (int i = 0; i < step; i++) {
				if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
					arr[arrIndex][0] = rStart;
					arr[arrIndex][1] = cStart;
					arrIndex++;
				}
				cStart++;
			}
//			move bottom
			for (int i = 0; i < step; i++) {
				if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
					arr[arrIndex][0] = rStart;
					arr[arrIndex][1] = cStart;
					arrIndex++;
				}
				rStart++;
			}
			step++;
//			move left
			for (int i = 0; i < step; i++) {
				if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
					arr[arrIndex][0] = rStart;
					arr[arrIndex][1] = cStart;
					arrIndex++;
				}
				cStart--;
			}
//			move up
			for (int i = 0; i < step; i++) {
				if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
					arr[arrIndex][0] = rStart;
					arr[arrIndex][1] = cStart;
					arrIndex++;
				}
				rStart--;
			}
			step++;
			
			if(arrIndex == n) return arr;

		}

		return arr;
	}

	public static int[][] spiralMatrixIII_1(int rows, int cols, int rStart, int cStart) {

		int n = rows * cols;
		int[][] arr = new int[n][2];
		// Directions: East, South, West, North
		int[][] dir = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
		int d = 0; // direction index
		int arrIndex = 0;
		int step = 0; // num of steps to travel

		while (arrIndex < n) {

			if (d == 0 || d == 2) {
				step++;
			}

			for (int i = 0; i < step; i++) {

				if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
					arr[arrIndex][0] = rStart;
					arr[arrIndex][1] = cStart;
					arrIndex++;
				}
				// move to next stpe
				rStart += dir[d][0];
				cStart += dir[d][1];
			}
			d = (d + 1) % 4; // gives the index of the dir

			if (arrIndex == n)
				return arr;

		}

		return arr;
	}
}
