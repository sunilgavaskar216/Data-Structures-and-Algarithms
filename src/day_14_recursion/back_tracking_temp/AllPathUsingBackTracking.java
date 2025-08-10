package day_14_recursion.back_tracking_temp;

public class AllPathUsingBackTracking {

	public static void main(String[] args) {
		boolean[][] maze = { { true, true, true }, { true, true, true }, // restricting the block
				{ true, true, true } };
		allPathWithBackTracking("", maze, 0, 0);
	}

	static void allPathWithBackTracking(String p, boolean[][] maze, int r, int c) {

		if (r == maze.length - 1 && c == maze[0].length - 1) {
			System.out.println(p);
			return;
		}

		if (!maze[r][c]) { // when the cell is all ready visited stop the recursion because same function
							// again will start which lead to stack overflow
			return;
		}
		/*
		 * In backtracking: make necessary changes before the recursive call, // and
		 * undo (revert) those changes after returning from the recursive call.
		 * 
		 */
		maze[r][c] = false; // mark the visited cell to
		if (r < maze.length - 1) {
			allPathWithBackTracking(p + 'D', maze, r + 1, c);
		}
		if (c < maze[0].length - 1) {
			allPathWithBackTracking(p + 'R', maze, r, c + 1);
		}

		if (r > 0) {
			allPathWithBackTracking(p + 'U', maze, r - 1, c);
		}
		if (c > 0) {
			allPathWithBackTracking(p + 'L', maze, r, c - 1);
		}
		maze[r][c] = true;
	}
}


/*

✅ Backtracking Problem Statement:
Find all possible paths from the top-left corner (0, 0) to the bottom-right corner (2, 2) in a 
3x3 maze, moving in 4 directions — Down, Right, Up, Left, and prevent revisiting the same cell.
________________________________________
📦 Code Breakdown:
public class AllPathUsingBackTracking {
Defines the main class.
________________________________________
public static void main(String[] args) {
	boolean[][] maze = {
		{ true, true, true },
		{ true, true, true },
		{ true, true, true }
	};
	allPathWithBackTracking("", maze, 0, 0);
}
•	You define a 3x3 maze with all cells set to true, meaning all cells are initially 
open/unvisited.
•	Start the recursive function at position (0, 0), with an empty path ("").
________________________________________
🧠 Recursive Function Intuition:
static void allPathWithBackTracking(String p, boolean[][] maze, int r, int c)
•	p = the path taken so far (e.g., "DRD" means Down, Right, Down)
•	maze = current state of visited/unvisited cells
•	r, c = current row and column
________________________________________
✅ Base Case:
if (r == maze.length - 1 && c == maze[0].length - 1) {
	System.out.println(p);
	return;
}
•	If we reach the bottom-right cell (2,2), print the path and return.
________________________________________
🛑 Invalid Cell Check:
if (!maze[r][c]) {
	return;
}
•	If the current cell is already visited (false), stop recursion from this path — avoids 
infinite loops or stack overflow.
________________________________________
⚙️ Backtracking Logic:
maze[r][c] = false; // Mark current cell as visited
•	Before going into deeper recursive calls, mark the cell as visited (i.e., not usable again 
for the same path).
________________________________________
🔄 Try All 4 Directions:
java
CopyEdit
if (r < maze.length - 1) {
	allPathWithBackTracking(p + 'D', maze, r + 1, c); // Move Down
}
if (c < maze[0].length - 1) {
	allPathWithBackTracking(p + 'R', maze, r, c + 1); // Move Right
}
if (r > 0) {
	allPathWithBackTracking(p + 'U', maze, r - 1, c); // Move Up
}
if (c > 0) {
	allPathWithBackTracking(p + 'L', maze, r, c - 1); // Move Left
}
•	The function tries each possible direction from the current cell.
•	Each recursive call adds the direction letter ('D', 'R', 'U', 'L') to the path string p.
________________________________________
🔁 Backtrack Step (Undo the Change):
maze[r][c] = true; // Unmark cell (Backtracking)
•	After all directions are explored, revert the visited cell to true.
•	This allows other paths (from different routes) to reuse this cell again.
________________________________________
🔁 Summary of Intuition (Step-by-step):
1.	Start at (0,0) with empty path.
2.	At each cell:
o	Mark as visited (false)
o	Try all 4 valid directions (down, right, up, left)
o	After all recursive calls, undo the visit (set it back to true)
3.	Whenever you reach bottom-right (2,2), print the path.
4.	The function explores all paths using this recursive+backtracking strategy.
________________________________________
✅ Example Output Paths:
Some possible outputs:

DDRR
DRDR
DRRD
RDDR
RDRD
RRDD
...
Each string represents one valid path from (0,0) to (2,2).


*/