package day_5_arrays.problems.medium;

import java.util.Iterator;

public class Jump_Game {
//	55. Jump Game
	
	
	public static void main(String[] args) {
		System.out.println(canJump(new int[] {2,3,1,1,4}));
	}
	
	public static boolean canJump(int[] nums) {
	   
		int forward = 0;
		
		for(int i=0;i<nums.length;i++) {
			if(i>forward) return false;
			forward=Math.max(forward, i+nums[i]);
 		}
		
		return true;
	}
}

