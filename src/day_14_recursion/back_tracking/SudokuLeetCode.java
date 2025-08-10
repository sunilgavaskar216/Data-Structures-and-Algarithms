package day_14_recursion.back_tracking;

public class SudokuLeetCode {

	public static void main(String[] args) {
		char[][] board = {
			    {'5','3','.','.','7','.','.','.','.'},
			    {'6','.','.','1','9','5','.','.','.'},
			    {'.','9','8','.','.','.','.','6','.'},
			    {'8','.','.','.','6','.','.','.','3'},
			    {'4','.','.','8','.','3','.','.','1'},
			    {'7','.','.','.','2','.','.','.','6'},
			    {'.','6','.','.','.','.','2','8','.'},
			    {'.','.','.','4','1','9','.','.','5'},
			    {'.','.','.','.','8','.','.','7','9'}
			};
		if(solveSudoku(board)) {
			display(board);
		}
	}
	
	static boolean solveSudoku(char[][] board) {
		int n = board.length;
		int row = -1;
		int col = -1;
		boolean emptyLeft = true;
//		 this is how we are replacing the r,c from the arguments
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (board[i][j] == '.') {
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

		for (char  number = '1'; number <= '9'; number++) {
			if (isSafe(board, row, col, number)) {
				board[row][col] = number;
				if (solveSudoku(board)) {
//					found the answer
//					display(board);
					return true;
				} else {
					board[row][col] = '.'; // backtrack
				}
			}
		}
		return false;
	}
	static void display(char[][] board) {
		for(char[] row:board) {
			for(char num:row) {
				System.out.print(num+" ");
			}
			System.out.println();
		}
	}

	static boolean isSafe(char[][] board, int row, int col, char num) {
//		check if the number is in the row
		for (int i = 0; i < board.length; i++) {
			if (board[row][i] == num) {
				return false;
			}
		}

//		check if the number is in the column
		for (char[] ele : board) {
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
