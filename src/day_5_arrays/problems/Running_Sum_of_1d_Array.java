package day_5_arrays.problems;

import java.util.Arrays;

public class Running_Sum_of_1d_Array {
//	1480. Running Sum of 1d Array
//	Input: nums = [1,2,3,4]
//	Output: [1,3,6,10]
//	Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4 };
		System.out.println(Arrays.toString(runningSum(arr)));
	}

	public static int[] runningSum(int[] nums) {

		int sum=0;
		for(int i=1;i<nums.length;i++) {
			nums[i]=nums[i-1]+nums[i];
		}
//		for(int i=0;i<nums.length;i++) {
//			sum=sum+nums[i];
//			nums[i]=sum;
//		}
		return nums;
	}
}
