package day_5_arrays.problems;

import java.util.Arrays;

public class Shuffle_the_Array {
//	1470. Shuffle the Array
	/*
	 * Example 1:
	 * 
	 * Input: nums = [2,5,1,3,4,7], n = 3 Output: [2,3,5,4,1,7] 
	 * Explanation: Since x1=2, x2=5, x3=1, y1=3, y2=4, y3=7 then the answer 
	 * is [2,3,5,4,1,7]. 
	 * Example 2:
	 * Input: nums = [1,2,3,4,4,3,2,1], n = 4 Output: [1,4,2,3,3,2,4,1] 
	 * Example 3:
	 * 
	 * Input: nums = [1,1,2,2], n = 2 Output: [1,2,1,2]
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,5,1,3,4,7};
		int n=3;
		System.out.println(Arrays.toString(shuffle(arr,n)));
	}

	public static int[] shuffle(int[] nums, int n) {
       int arr[]=new int[nums.length];
       int k=0;
		for(int i=0;i<arr.length/2;i++) {
			arr[k++] = nums[i];  //k++ post increment i,e increments after operation
//			k++;
			arr[k++]=nums[n+i];
//			k++;
		}
		return arr;
    }
}
