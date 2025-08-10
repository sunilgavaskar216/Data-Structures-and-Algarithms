package day_14_recursion.back_tracking;

public class Sudoku {

	public static void main(String[] args) {
		int[][] board = {
			    {5, 3, 0, 0, 7, 0, 0, 0, 0},
			    {6, 0, 0, 1, 9, 5, 0, 0, 0},
			    {0, 9, 8, 0, 0, 0, 0, 6, 0},
			    {8, 0, 0, 0, 6, 0, 0, 0, 3},
			    {4, 0, 0, 8, 0, 3, 0, 0, 1},
			    {7, 0, 0, 0, 2, 0, 0, 0, 6},
			    {0, 6, 0, 0, 0, 0, 2, 8, 0},
			    {0, 0, 0, 4, 1, 9, 0, 0, 5},
			    {0, 0, 0, 0, 8, 0, 0, 7, 9}
			};
//		System.out.println(solve(board));
		if(solveSudoku(board)) {
			display(board);
		}
	}

	static boolean solveSudoku(int[][] board) {
		int n = board.length;
		int row = -1;
		int col = -1;
		boolean emptyLeft = true;
//		 this is how we are replacing the r,c from the arguments
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (board[i][j] == 0) {
					row = i;
					col = j;
					emptyLeft = false;
					break;
				}
			}
//			 if you found the empty element in the row then break
			if (emptyLeft == false) {
				break;
			}
		}
		if (emptyLeft == true) {
			return true;
//			if none of the empty is found then sudoko is solved
		}

		for (int number = 1; number <= 9; number++) {
			if (isSafe(board, row, col, number)) {
				board[row][col] = number;
				if (solveSudoku(board)) {
//					found the answer
//					display(board);
					return true;
				} else {
					board[row][col] = 0; // backtrack
				}
			}
		}
		return false;
	}
	static void display(int[][] board) {
		for(int[] row:board) {
			for(int num:row) {
				System.out.print(num+" ");
			}
			System.out.println();
		}
	}

	static boolean isSafe(int[][] board, int row, int col, int num) {
//		check if the number is in the row
		for (int i = 0; i < board.length; i++) {
			if (board[row][i] == num) {
				return false;
			}
		}

//		check if the number is in the column
		for (int[] ele : board) {
			if (ele[col] == num) {
				return false;
			}
		}
		/*
		 * formula to find the start index of row and column is for row = row -
		 * row%sqrt(arr.length) for col = col - col%sqrt(arr.length)
		 */
		int sqrt = (int) (Math.sqrt(board.length));
		int rStart = row - row % sqrt;
		int cStart = col - col % sqrt;

		for (int r = rStart; r < rStart + sqrt; r++) {
			for (int c = cStart; c < cStart + sqrt; c++) {
				if (board[r][c] == num) {
					return false;
				}
			}
		}
		return true;
	}
}
