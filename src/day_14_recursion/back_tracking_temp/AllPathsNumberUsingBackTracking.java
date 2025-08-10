package day_14_recursion.back_tracking_temp;

import java.util.Arrays;

public class AllPathsNumberUsingBackTracking {

	public static void main(String[] args) {
		boolean[][] maze = { { true, true, true }, { true, true, true }, // restricting the block
				{ true, true, true } };
		int[][] path = new int[maze.length][maze[0].length];
//		allPathsNumberUsingBackTracking_1("", maze, 0, 0,1);
		allPathsNumberUsingBackTracking("", maze, 0, 0, path,1);
	}

	static void allPathsNumberUsingBackTracking(String p, boolean[][] maze, int r, int c,int[][] path, int step) {

		if (r == maze.length - 1 && c == maze.length - 1) {
			path[r][c]=step;
			for(int[] arr:path) {
				System.out.println(Arrays.toString(arr));
			}
			System.out.println(p);
			System.out.println();
			return;
		}
		if (!maze[r][c]) {
			return;
		}

		maze[r][c] = false;
		path[r][c]=step;
		if (r < maze.length - 1) {
			allPathsNumberUsingBackTracking(p + 'D', maze, r + 1, c,path, step+1);

		}
		if (c < maze[0].length - 1) {
			allPathsNumberUsingBackTracking(p + 'R', maze, r, c + 1, path, step+1);

		}

		if (r > 0) {
			allPathsNumberUsingBackTracking(p + 'U', maze, r - 1, c, path, step+1);
		}
		if (c > 0) {
			allPathsNumberUsingBackTracking(p + 'L', maze, r, c - 1, path, step+1);
		}
		maze[r][c] = true;
		path[r][c]=0;

	}

	static void allPathsNumberUsingBackTracking_1(String p, boolean[][] maze, int r, int c, int count) {

		if (r == maze.length - 1 && c == maze.length - 1) {
			System.out.print(p + " ");
			for (int i = 1; i <= p.length(); i++) {
				System.out.print(i + "");
			}
			System.out.println();
			return;
		}
		if (!maze[r][c]) {
			return;
		}

		maze[r][c] = false;
//		count=1;
		if (r < maze.length - 1) {
//			System.out.println(count++);
			allPathsNumberUsingBackTracking_1(p + 'D', maze, r + 1, c, count);

		}
		if (c < maze[0].length - 1) {
//			System.out.println(count++);
			allPathsNumberUsingBackTracking_1(p + 'R', maze, r, c + 1, count);

		}

		if (r > 0) {
//			System.out.println(count++);
			allPathsNumberUsingBackTracking_1(p + 'U', maze, r - 1, c, count);
		}
		if (c > 0) {
//			System.out.println(count++);
			allPathsNumberUsingBackTracking_1(p + 'L', maze, r, c - 1, count);
		}
		maze[r][c] = true;
//		count=1;
//		System.out.println(count);

	}
}
