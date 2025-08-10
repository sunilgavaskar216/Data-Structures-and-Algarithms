package day_14_recursion.back_tracking_temp;

public class Maze {

	
	public static void main(String[] args) {
//		System.out.println(maze(3,3));  //possible ways to reach the end point 
		System.out.println(maze2(1,1));  //possible ways to reach the end point 
//		mazePth(1,1,"");  //possible ways to reach the end point 
	}
	
	static int maze(int r,int c) {
		if(r==1 || c==1) { // at end position right/bottom end
			return 1;
		}
		
		int right=maze(r, c-1);  //moving right
		int bottom=maze(r-1, c); //moving bottom
		
		return right+bottom; // total paths
	}
	static int maze2(int r,int c) {
		if(r==3 || c==3) { // at end position right/bottom end
			return 1;
		}
		
		int right=maze2(r, c+1);  //moving right
		int bottom=maze2(r+1, c); //moving bottom
		
		return right+bottom; // total paths
	}
	static void mazePth(int r,int c,String path) {
		if(r==3 || c==3) { // at end position right/bottom end
			System.out.println(path);
			return;
		}
		
		mazePth(r, c+1,path+"R");  //moving right
		mazePth(r+1, c,path+"D"); //moving bottom
		
	}
}
