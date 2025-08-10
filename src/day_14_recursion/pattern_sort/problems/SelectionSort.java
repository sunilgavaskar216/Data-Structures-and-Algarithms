package day_14_recursion.pattern_sort.problems;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = { 1, 23, 2, 14, 6, 5, 9, 7, 8 };
//		int[] arr = { 4,2,5,1 };
		selectionSort(arr, 0, 1, 0);

//		int[] arr = { 1, 2,3,4,5,6,7 };
//		selectionSort(arr, 0, 1,false);
//		selectionSort(arr, 0, 1);
		System.err.println(Arrays.toString(arr));
	}

	static void selectionSort(int[] arr, int i, int j, int min) {

		if (i == arr.length - 1)
			return;
		if (j < arr.length) {
			if (arr[j] > arr[min]) {
				min = j;
			}
			selectionSort(arr, i, ++j, min);
		} else {
			swap(arr, i, min);
			selectionSort(arr, i+1, i+1, i+1);
		}
	}

	static void swap(int[] arr, int first, int last) {

		int temp = arr[first];
		arr[first] = arr[last];
		arr[last] = temp;
	}
}
