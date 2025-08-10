package day_5_arrays.problems;

import java.util.HashMap;

public class NumberofGoodPairs {
//	1512. Number of Good Pairs
	public static void main(String[] args) {
		/*
		 * Input: nums = [1,2,3,1,1,3] Output: 4
		 */
//		int arr[] = { 1, 2, 3, 1, 1, 3 }; //4
		int arr[] = { 1,1,1,1 }; //6 => (0,1) (0,2) (0,3) (1,2) (1,3 (2,3)
		System.out.println(numIdenticalPairs(arr));
	}

//	Instead of checking every pair, count the occurrences of each number.
//	If a number appears k times, the number of good pairs it forms is:
//	Pairs = (k* (k-1))/2;
	public static int numIdenticalPairs(int[] nums) {
		int count = 0;

		HashMap<Integer, Integer> map = new HashMap();
		for(int num:nums) {
			map.put(num, map.getOrDefault(num,0)+1);
		}
		
		for(int num:map.values()) {
			count=count+(num*(num-1))/2;
			System.out.println(count);
		}
		return count;
	}
	
	public static int numIdenticalPairs1(int[] nums) {
		int count = 0;

		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if(nums[i] == nums[j]) {
					count++;
				}
			}
		}

		return count;
	}
}

/*
 * You are given an array of integers nums.
 * 
 * You need to count how many pairs (i, j) are "good".
 * 
 * ✅ Definition of a Good Pair: A pair (i, j) is called good if:
 * 
 * nums[i] == nums[j] — values at those indices are equal.
 * 
 * i < j — the first index is less than the second one.
 * 
 * ✅ Example: java Copy Edit Input: nums = [1, 2, 3, 1, 1, 3] We need to find
 * all pairs (i, j) such that:
 * 
 * nums[i] == nums[j]
 * 
 * i < j
 * 
 * Check all possible pairs:
 * 
 * (0, 3): 1 == 1 ✅
 * 
 * (0, 4): 1 == 1 ✅
 * 
 * (3, 4): 1 == 1 ✅
 * 
 * (2, 5): 3 == 3 ✅
 * 
 * So total good pairs = 4
 * 
 * 
 */