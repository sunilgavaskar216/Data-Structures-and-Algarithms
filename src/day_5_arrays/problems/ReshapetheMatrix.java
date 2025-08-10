package day_5_arrays.problems;

public class ReshapetheMatrix {
//	566. Reshape the Matrix

	public static void main(String[] args) {
// 		rows=2,col=2
		int[][] mat = { 
				{ 1 , 2 },
//				 0,0 0,1
				{ 3 , 4 }
//				 1,0  1,1
		};
	}

	public int[][] matrixReshape(int[][] mat, int r, int c) {
		int m=mat.length;
		int n=mat[0].length;
		if(m*n != r*c) return mat;
		
		int[][] arr=new int[r][c];
		
		for(int i=0;i<m*n;i++) {
			arr[i/c][i%c] = mat[i/n][i%n];
			/*
			 * i/col gives the row index value
			 * i%col gives the col index value
			 */
		}
		
		
		return arr;
		
	}
}
