package day_11_sorting.problems;

import java.util.Arrays;

//41. First Missing Positive
public class FirstMissingPositive {

	public static void main(String[] args) {
//		int[] arr= {3,4,-1,1};
		int[] arr = { 1, 2, 0 };// 3
//		insertionSort(arr);
//		System.out.println(insertionSort(arr));

		System.err.println(cyclicSortFirstMissingPositive(arr));
		System.err.println(Arrays.toString(arr));
	}

	public static int cyclicSortFirstMissingPositive(int[] arr) {
		int i = 0;
		while (i < arr.length) {
			int correct = arr[i] - 1;
			if (arr[i] > 0 && arr[i] <= arr.length && arr[i] != arr[correct]) {
				swap(arr, i, correct);
			} else {
				i++;
			}
		}
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] != j + 1) {
				return j + 1;
			}
		}
		return arr.length + 1; // when everything sorted next will be the missing number
	}

	/*
	 * REASON FOE THIS CONDITION arr[i] <= arr.length 
	 * int[] arr = {7, 1, 2, 3}; 🔍
	 * Step-by-Step Breakdown (Without arr[i] <= arr.length) arr.length = 4
	 * On first iteration:
	 * arr[i] = 7
	 * correct = arr[i] - 1 = 6 → ❌ Index 6 is out of bounds 
	 * swap(arr, i, correct);
	 */
	public static int insertionSort(int[] arr) {

		for (int i = 1; i < arr.length; i++) {
			int key = arr[i];
			int j = i - 1;

			while (j >= 0 && arr[j] > key) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = key;
		}
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0 && arr[i] != i + 1) {
				return i + 1;
			}
		}
		return arr[0] - 1;
	}

	private static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;

	}
}
