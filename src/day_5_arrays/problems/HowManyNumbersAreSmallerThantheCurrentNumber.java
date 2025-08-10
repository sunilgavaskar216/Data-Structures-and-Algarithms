package day_5_arrays.problems;

import java.util.Arrays;

import javax.swing.text.StyleContext.SmallAttributeSet;

public class HowManyNumbersAreSmallerThantheCurrentNumber {
//	1365. How Many Numbers Are Smaller Than the Current Number
	public static void main(String[] args) {
		// Input: nums = [8,1,2,2,3]
//		Output: [4,0,1,1,3]
		int arr[] = { 8, 1, 2, 2, 3 };
		System.out.println(Arrays.toString(smallerNumbersThanCurrent(arr)));
	}

//	optimized solution 
	public static int[] smallerNumbersThanCurrent(int[] nums) {
//		0 <= nums[i] <= 100 mentioned in the problem values contains 0-100 which means size is 101
		int count[] = new int[101];
		int result[] = new int[nums.length];
		for (int n : nums) {
			count[n]++;
		}

//		set how may values are less than or equal to i
		for (int i = 1; i < count.length; i++) {
			count[i] = count[i] + count[i - 1];
			// adding count[i] because it also contains values like 2 repeated 2 time
//			so when we want to know the values less than 3 then 2 contains 2 values and 1 
//			contains 2 values  which is 2+2 =4 values less than 3 like(1,2,1,2)
		}

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == 0) {
				result[i] = 0;
			} else {
				result[i] = count[nums[i] - 1];
				// nums[i]-1 contains count of numbers which are smaller than nums[i
			}
		}
		return result;
	}

	public static int[] smallerNumbersThanCurrent_1(int[] nums) {
		int arr[] = new int[nums.length];

		for (int i = 0; i < nums.length; i++) {
			int count = 0;
			for (int j = 0; j < nums.length; j++) {
				if (i != j && nums[i] > nums[j]) {
					count++;
				}
			}
			arr[i] = count;
		}
		return arr;
	}
}
