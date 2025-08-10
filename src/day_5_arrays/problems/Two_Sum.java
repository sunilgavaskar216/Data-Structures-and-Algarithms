package day_5_arrays.problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Two_Sum {
//	1. Two Sum
	/*
	 * Input: nums = [2,7,11,15], target = 9 Output: [0,1] Explanation: Because
	 * nums[0] + nums[1] == 9, we return [0, 1].
	 */

	public static void main(String[] args) {
		int[] nums = { 2, 7, 11, 15 };
		int target = 9;
		
		System.out.println(Arrays.toString(twoSum(nums,target)));
	}

	public static int[] twoSum(int[] nums, int target) {

		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < nums.length; i++) {
//			a+b = target => b=target-a;
			int b = target - nums[i];

			if (map.containsKey(b)) {
				return new int[] { map.get(b), i }; // map.get(b) => Returns the value to which the specified key is
													// mapped,
			}
			map.put(nums[i], i);
		}

//		for(int i=1;i<nums.length;i++) {
//			if(nums[i]+nums[i-1] == target) return new int[] {i-1,i};
//			
//		}
		return new int[] { -1, -1 };
	}
}
