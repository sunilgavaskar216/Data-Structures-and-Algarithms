package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Sort_Colors {
//	75. Sort Colors

	public static void main(String[] args) {

//		int[] arr= {2,0,2,1,1,0};
		int[] arr = { 1, 0 };
		sortColors(arr);
	}

	public static void sortColors(int[] nums) {

		int length = nums.length;
		int start = 0, mid = 0, end = length - 1;
		while (mid <= end) {

			if (nums[mid] == 2) {
				int temp = nums[mid];
				nums[mid] = nums[end];
				nums[end] = temp;
				end--;
			} else if (nums[mid] == 0) {
				int temp = nums[start];
				nums[start] = nums[mid];
				nums[mid] = temp;
				start++;
				mid++;
			} else {
				mid++;
			}

		}
		/*💡 Solution (Dutch National Flag Algorithm):
		 * If nums[mid] == 0: swap with low, then low++ and mid++.
		 * If nums[mid] == 1: just mid++.
		 * If nums[mid] == 2: swap with high, then high-- (don’t move mid immediately
		 * because swapped element could be 0 or 1).
		 */
		System.out.println(Arrays.toString(nums));
	}

	public static void sortColors_1(int[] nums) {

		for (int i = 0; i < nums.length - 1; i++) {

			for (int j = 1; j < nums.length; j++) {
				if (nums[j] < nums[j - 1]) {
					int temp = nums[j];
					nums[j] = nums[j - 1];
					nums[j - 1] = temp;

				}
			}
		}
		System.out.println(Arrays.toString(nums));
	}
}
