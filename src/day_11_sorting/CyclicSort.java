package day_11_sorting;

import java.util.Arrays;

public class CyclicSort {

//	ARRAY FROM 1 TO N 
	public static void main(String[] args) {
//		int[] arr = { 5, 3, 4, 1, 2 };
		int[] arr = { 1, 2, 3, 4, 6, 5 };
		System.out.println("Original Array: " + Arrays.toString(arr));
		cyclicSort(arr);
		System.out.println("Modified Array: " + Arrays.toString(arr));

	}

	/*
	 * This implementation is more robust and avoids the potential for infinite
	 * loops. It checks if the current element is in the correct position before
	 * performing a swap. If it is, it increments the index i, ensuring that the
	 * loop progresses.
	 */
	public static void cyclicSort(int[] arr) {
		int i = 0;
		while (i < arr.length) {
			int correcrIdex = arr[i] - 1;
			if (arr[i] != arr[correcrIdex]) {
				swap(arr, i, correcrIdex);
			} else {
				i++;
			}
		}
	}

	/*
	 * This implementation can lead to an infinite loop in certain cases if the
	 * array contains duplicate elements or if the elements are not in the expected
	 * range (e.g., if the elements are not all positive integers starting from 1).
	 * The inner while loop continues to swap until the current index matches the
	 * expected value, which can cause issues.
	 */
	public static void cyclicSort2(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			while (i != arr[i] - 1) {
				swap(arr, i, arr[i] - 1);
			}
		}
	}

	public static void swap(int arr[], int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}
}
