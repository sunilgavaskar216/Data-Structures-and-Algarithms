package day_5_arrays.problems;

public class Convert_1D_Array_Into_2D_Array {
//	2022. Convert 1D Array Into 2D Array

	public static void main(String[] args) {
		/*
		 * Input: original = [1,2,3,4], m = 2, n = 2 
		 * Output: [[1,2],[3,4]]
		 */
		int arr[]= {1,2,3,4};
		int m= 2,n= 2;
		construct2DArray(arr,m,n);
	}

	public static int[][] construct2DArray(int[] original, int m, int n) {

		if (m * n != original.length)
			return new int[][] {  };

		int[][] arr = new int[m][n];
		int index=0;
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j]=original[index];
			}
			index++;
					
		}

		return arr;
	}
	public static int[][] construct2DArray_1(int[] original, int m, int n) {

		if (m * n != original.length)
			return new int[][] {  };

		int[][] arr = new int[m][n];

		for (int i = 0; i < original.length; i++) {
			arr[i / n][i % n] = original[i];
		}

		return arr;
	}
}
