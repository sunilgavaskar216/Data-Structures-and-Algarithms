package day_5_arrays.problems;

import java.util.Arrays;

import day_16.bitwise.OddorEven;

public class CellswithOddValuesinaMatrix {
//	1252. Cells with Odd Values in a Matrix
	public static void main(String[] args) {
//		 int m = 2, n = 3;
//		 int[][] indices = {{0,1},{1,1}};  //6
		
		int m = 2, n = 2;
		 int[][] indices = {{1,1,},{0,0}};
		 
//		 System.out.println(oddCells_brute_force(m,n,indices));
		 System.out.println(oddCells(m,n,indices));
	}

	public static int oddCells(int m, int n, int[][] indices) {
		
		int count=0;
		int[] rows = new int[m];
		int[] cols = new int[n];
		
		// we can create a 2D array by adding 2 arrays (MxN) addition operation 
		/*like
		 * first row first column ,first row second column,first row third column
		 * second row first column ,second row second column,second row third column
		 */
		for(int[] ind:indices) {
			rows[ind[0]]++;
			cols[ind[1]]++;
		}
		
		for(int i=0;i<rows.length;i++) {
			for(int j=0;j<cols.length;j++) {
				System.out.println(rows[i]+" "+cols[j]);
				System.err.println(rows[i]+cols[j]);
				if((rows[i]+cols[j]) %2 !=0) {
					count++;
				}
			}
		}
		return count;
		
		/*
		 * | i | j | row\[i] | col\[j] | matrix\[i]\[j] |
		   | - | - | ------- | ------- | -------------- |
           | 0 | 0 | 1       | 0       | 1              |
		   | 0 | 1 | 1       | 2       | 3              |
		   | 0 | 2 | 1       | 0       | 1              |
		   | 1 | 0 | 1       | 0       | 1              |
		   | 1 | 1 | 1       | 2       | 3              |
		   | 1 | 2 | 1       | 0       | 1              |

		 */
	}
	public static int oddCells_brute_force(int m, int n, int[][] indices) {

		int count = 0;
		int[][] arr = new int[m][n];

		for (int[] ind : indices) {
			int row = ind[0];
			int col = ind[1];

//			  increase the row values 
			for (int i = 0; i < n; i++) {
				arr[row][i]++;
			}
//			  increase the col values 
			for (int i = 0; i < m; i++) {
				arr[i][col]++;
			}
		}

		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (arr[i][j] % 2 != 0) {
					count++;
				}
			}
		}

		return count;
	}
}
