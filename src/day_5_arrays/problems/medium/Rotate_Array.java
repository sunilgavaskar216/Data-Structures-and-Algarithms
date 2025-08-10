package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Rotate_Array {
//	189. Rotate Array

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
		int arr2[] = { 1, 2, 3, 4, 5, 6, 7 };
//		            0 1 2 3 4 5 6
		int k = 3;
		rotateRight(arr, k);
		rotateLeft(arr2, k);
	}

	static void reverseArray(int[] nums, int start, int end) {
		while (start < end) {
			int temp = nums[start];
			nums[start] = nums[end];
			nums[end] = temp;
			start++;
			end--;
		}
	}

	public static void rotateRight(int[] nums, int k) {
		int end = nums.length;
		k = k % end;
		reverseArray(nums, 0, end-1); // reverse whole array
		System.out.println(Arrays.toString(nums));
		reverseArray(nums, 0, k-1);
		System.out.println(Arrays.toString(nums));
		reverseArray(nums, k, end-1);
		System.out.println(Arrays.toString(nums));

	}

	private static void rotateLeft(int[] nums, int k) {
		int n = nums.length;
		k = k % n;
		/*
		 * If k == n, a full rotation brings the array back to its original form.
		 * If k > n, rotating more than the array's length is unnecessary. You only need
		 * to rotate k % n times.
		 */

		reverseArray(nums, 0, k-1); // Reverse first k elements
		System.err.println(Arrays.toString(nums));
		reverseArray(nums, k, n-1);// Reverse the rest
		System.err.println(Arrays.toString(nums));
		reverseArray(nums, 0, n-1);// Reverse the whole array
		System.err.println(Arrays.toString(nums));
		
//		reverseArray(nums, 0, k - 1); // Reverse first k elements
//		reverseArray(nums, k, n - 1); // Reverse the rest
//		reverseArray(nums, 0, n - 1); // Reverse the whole array

	}
}
