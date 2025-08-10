package day_14_recursion.back_tracking_temp;

import java.util.Arrays;

public class TEST_1 {

	
	public static void main(String[] args) {
//		mazeCount("", 3, 3);
//		boolean[][] maze=new boolean[3][3];
//		maze[1][1]=true;
//		mazeRestrict("",maze, 0, 0);
		
		boolean[][] maze=new boolean[3][3];
		int[][] arr=new int[3][3];
		mazeAllPath("",maze,0,0,arr,1);
		
//		mazeDiagonal("", 0,0);
	}
	
	static void mazeDiagonal(String p, int r,int c) {
		if(r==2 && c==2) {
			System.out.println(p);
			return ;
		}
		if(r<2 && c<2) {
			mazeDiagonal(p+'D',r+1, c+1);
		}
		if(r<3) {
			mazeDiagonal(p+'V',r+1, c);
		}
		
		if(c<2) {
			mazeDiagonal(p+'H',r, c+1);
		}
	}
	
	static void mazeAllPath(String p,boolean[][] maze, int r,int c,int[][] arr,int step) {
		if(r==maze.length-1 && c==maze.length-1) {
			arr[r][c]=step;
			System.out.println(p);
			for(int[] num:arr) {
				System.out.println(Arrays.toString(num));
			}
			return ;
		}
		if(maze[r][c]) {
			return;
		}
		maze[r][c]=true;
		arr[r][c]=step;
		if(r<maze.length-1) {
			mazeAllPath(p+'D',maze,r+1, c,arr,step+1); // move down
		}
		if(c<maze.length-1) {
			mazeAllPath(p+'R',maze,r, c+1,arr,step+1); // move right
		}
		
		if(r>0) {
			mazeAllPath(p+'U',maze,r-1, c,arr,step+1); // move up
		}
		if(c>0) {
			mazeAllPath(p+'L',maze,r, c-1,arr,step+1); // move left
		}
		
		maze[r][c]=false;
		step=0;
	}
	
	static void mazeRestrict(String p,boolean[][] maze, int r,int c) {
		if(r==maze.length-1 && c==maze.length-1) {
			System.out.println(p);
			return ;
		}
		if(maze[r][c]) {
			return;
		}
		if(r<maze.length-1) {
			mazeRestrict(p+'D',maze,r+1, c);
		}
		if(c<maze.length-1) {
			mazeRestrict(p+'R',maze,r, c+1);
		}
	}
	
	static void mazeCount(String p,int r,int c) {
		if(r==1 && c==1) {
			System.out.println(p);
			return ;
		}
		
		if(r>1) {
			  mazeCount(p+'D',r-1, c);
		}
		if(c>1) {
			 mazeCount(p+'R',r, c-1);
		}
	}
}
