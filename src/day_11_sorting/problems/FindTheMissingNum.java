package day_11_sorting.problems;

import java.util.Arrays;

public class FindTheMissingNum {

	public static void main(String[] args) {
//		int arr[] = { 3, 0, 1 };
		int arr[] = { 9, 6, 4, 2, 3, 5, 7, 0, 1 };
		System.out.println(missingNum(arr));
		System.out.println("Modified Array: " + Arrays.toString(arr));
	}

	public static int missingNum(int[] arr) {
		/*
		 * when the value is start from ZERO then index number == value when the value
		 * is start from ONE then index number == value - 1
		 */

		int i = 0;
		while (i < arr.length) {
			if (arr[i] < arr.length && arr[i] != i) {
				swap(arr, i, arr[i]);
			} else {
				i++;
			}
		}
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] != j)
				return j;
		}
		return arr.length;
		/*
		 * This code swaps once and moves on, regardless of whether the swapped value is
		 * now in the right position. 
		 * ➡️ It may leave incorrect values at wrong
		 * positions if multiple swaps are need
		 */
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] < arr.length && arr[i] != i) {
//				swap(arr, i, arr[i]);
//			}
//		}
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] != i)
//				return i;
//		}
//		return arr.length;
		// if the element if not present then size will become the missing element
//		[0,1,2,3] 4 will be the missing element
	}

	public static void swap(int arr[], int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}
}
