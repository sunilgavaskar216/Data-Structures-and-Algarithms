package day_5_arrays.problems;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesfromSortedArray {
//	26. Remove Duplicates from Sorted Array

	public static void main(String[] args) {
		int arr[]= {1,1,2};
		System.out.println(removeDuplicates(arr));
	}

	public static int removeDuplicates(int[] nums) {
		int unique = 0;
		Set<Integer> set = new HashSet<>();

		for (int i = 0; i < nums.length; i++) {
			if (!set.contains(nums[i])) {
				unique++;
				set.add(nums[i]);
			}
		}
		return unique;

	}
}
