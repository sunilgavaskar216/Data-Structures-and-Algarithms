package day_5_arrays.problems;

import java.util.Arrays;

public class DetermineWhetherMatrixCanBeObtainedByRotation {
//	1886. Determine Whether Matrix Can Be Obtained By Rotation
//	Input: mat = [[0,0,0],[0,1,0],[1,1,1]], target = [[1,1,1],[0,1,0],[0,0,0]]
//	Output: true
//	Explanation: We can rotate mat 90 degrees clockwise two times to make mat equal target.
	/*
	 *mat =[[1,1],[0,1]]
   target =[[1,1],[1,0]]
	 */

	public static void main(String[] args) {
//		int[][] mat = { { 0, 0, 0 }, { 0, 1, 0 }, { 1, 1, 1 } };
//		int[][] target = { { 1, 1, 1 }, { 0, 1, 0 }, { 0, 0, 0 } }; //true
//		int[][] mat = { { 0,1 }, { 1,1 } };
//		int[][] target = { { 1,0 }, { 0,1 } }; //false
		
//		int[][] mat = { { 0, 0, 0 }, { 0,0,1 }, { 0,0,1 } };
//		int[][] target = { {0,0,0 }, { 0,0,1 }, { 0,0,1 } }; // false
		
		int[][] mat = { { 1,1 }, { 0,1} };
		int[][] target = { { 1,1 }, { 1,0 } }; //true
		System.out.println(findRotation(mat, target));
	}

	public static boolean findRotation(int[][] mat, int[][] target) {

		int n = mat.length;
		if (isMatIsTarget(mat, target, n))
			return true;

		for (int rotation = 1; rotation <= 3; rotation++) {
			mat = rotate90(mat, target, n);
			if (isMatIsTarget(mat, target, n))
				return true;
		}
		return false;
	}
	static int[][] rotate90(int[][] mat,int[][] target,int n){
		int[][] matrix=new int[n][n];
//		rotate array 90 degrees 
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				matrix[i][j] = mat[n - j - 1][i];
			}
		}
		return matrix;
	}

	public static boolean findRotation_1(int[][] mat, int[][] target) {

		int matZeroCount = 0, targetZeroCount = 0, matOnesCount = 0, targetOnesCount = 0;

		if (mat.length != target.length || mat[0].length != target[0].length)
			return false;

		/*
		 * rotate the array 90 degree and check if mat == target 90,180,270 (360 not
		 * needed because it will become to original state array)
		 */
		int n = mat.length;
		if (isMatIsTarget(mat, target, n))
			return true;
		for (int rotation = 1; rotation <= 3; rotation++) {
			
			System.out.println(rotation);
			
//		Transpose
			System.err.println("Origiginal array :");
			for(int[] ar:mat) {
				System.out.println(Arrays.toString(ar));
			}
			for (int i = 0; i < n; i++) {
				for (int j = i; j < n; j++) { // if we use j=0 then we'll get original array
					int temp = mat[i][j];
					mat[i][j] = mat[j][i];
					mat[j][i] = temp;
				}
			}

//		reverse the array
			for (int i = 0; i < n; i++) {
				for (int j = 0, k = n - 1; j < k; j++, k--) {
					int temp = mat[i][j];
					mat[i][j] = mat[i][k];
					mat[i][k] = temp;
				}
			}
			System.err.println("90 Degree rotated array :");
			for(int[] ar:mat) {
				System.out.println(Arrays.toString(ar));
			}
			// check if mat == target,
			if (isMatIsTarget(mat, target, n))
				return true;
			
		}

		return false;

	}

	static boolean isMatIsTarget(int[][] mat, int[][] target, int n) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j<n; j++) {
				if (mat[i][j] != target[i][j])
					return false;
			}
		}
		return true;
	}
}
