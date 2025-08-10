package day_14_recursion.back_tracking;

public class NQueens {

	public static void main(String[] args) {
		int n=4;
		boolean[][] board = new boolean[n][n];
		System.out.println(nQueens(board,0));
	}

	static int nQueens(boolean[][] board, int row) {// every time column starts from 0

		if (row == board.length) { // when it's reaches the end
			display(board);
			System.out.println();
			return 1;
		}

		int count = 0;
//		placing the queen and checking for every row and column
		for (int col = 0; col < board.length; col++) {
			if (isSafe(board, row, col)) {
				board[row][col] = true;
				count += nQueens(board, row + 1);// check if below rows contains queens at right place
				board[row][col] = false; // backtracking
			}
		}
		return count;
	}

	private static boolean isSafe(boolean[][] board, int row, int col) {
		// check vertical row
		for (int i = 0; i < row; i++) {
			if (board[i][col]) {
				return false;
			}
		}
		// check diagonal left
		int maxLeft = Math.min(row, col);
		for (int i = 1; i <= maxLeft; i++) { //i=1 because we have to reduce the row and column
			if (board[row - i][col - i]) {
				return false;
			}
		}
		// check diagonal left
		int maxRight = Math.min(row, board.length - col - 1);
		for (int i = 1; i <= maxRight; i++) { //i=1 because we have to reduce the row and column
			if (board[row - i][col + i]) {
				return false;
			}
		}
		return true;
	}

	private static void display(boolean[][] board) {
		for (boolean[] row : board) {
			for (boolean ele : row) {
				if (ele) {
					System.out.print("Q ");
				} else {
					System.out.print("X ");
				}
			}
			System.out.println();
		}

	}
}
