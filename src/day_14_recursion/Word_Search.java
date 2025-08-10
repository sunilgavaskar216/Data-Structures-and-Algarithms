package day_14_recursion;

public class Word_Search {
//	79. Word Search

	public static void main(String[] args) {
		char[][] board = { { 'A', 'B', 'C', 'E' }, { 'S', 'F', 'C', 'S' }, { 'A', 'D', 'E', 'E' } };
		String word = "ABCCED";

		System.out.println(exist(board, word)); // Output: true
	}

	public static boolean exist(char[][] board, String word) {

		int rows = board.length;
		int cols = board[0].length;

		// the word can start from any where in the matrix (CBA)
		for (int row = 0; row < rows; row++) {
			for (int col = 0; col < cols; col++) {

				if (dfs(board, row, col, word, 0)) { // 0=>count the matching character
					return true;
				}
			}
		}
		return false;
	}

//	depth first search method
	private static boolean dfs(char[][] board, int row, int col, String word, int count) {

		if (count == word.length()) {
			return true;
		}

		if (row < 0 || row >= board.length || col < 0 || col >= board[0].length
				|| board[row][col] != word.charAt(count)) {
			return false;
		}
		char temp = board[row][col];
		board[row][col] = '#'; // mark as a visited

		// Step 5: Try all four directions
		boolean found = dfs(board, row + 1, col, word, count + 1) || // up
				dfs(board, row - 1, col, word, count + 1) || // down
				dfs(board, row, col + 1, word, count + 1) || // right
				dfs(board, row, col - 1, word, count + 1) // left
		;
		// Step 6: Restore the original value for backtracking
		board[row][col] = temp;
		return found;
	}

	static boolean isPresent(char[][] board, String word, char c) {

		return true;
	}
}
