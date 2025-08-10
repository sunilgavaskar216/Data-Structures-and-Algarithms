package day_14_recursion.pattern_sort.problems;

import java.util.Arrays;

public class BubbleSort {

	static int count = 0;

	public static void main(String[] args) {

		int[] arr = { 1, 23, 2, 14, 6, 5, 9, 7, 8 };
		bubbleSort_1(arr, 0, 1);

//		int[] arr = { 1, 2,3,4,5,6,7 };
//		bubbleSort_2(arr, 0, 1,false);
		bubbleSort_1(arr, 0, 1);
		System.err.println(Arrays.toString(arr));
	}

	static void bubbleSort_1(int[] arr, int i, int j) {
		System.out.println(++count);
		if (i == arr.length - 1) {
			return;
		}
		if (j < arr.length) {
			if (arr[j] < arr[j - 1]) {
				swap(arr, j, j - 1);
			}
			bubbleSort_1(arr, i, ++j);
		} else {
			bubbleSort_1(arr, ++i, ++i); //j starts from i
		}
	}

	static void bubbleSort_2(int[] arr, int i, int j, boolean isSorted) {
		System.out.println(++count);
		if (i == arr.length - 1) {
			return;
		}

		if (j < arr.length) {
			if (arr[j] < arr[j - 1]) {
				swap(arr, j, j - 1);
				bubbleSort_2(arr, i, ++j, true);
			} else {
				bubbleSort_2(arr, i, ++j, false);
			}
		} else {
			if (isSorted == false)
				return;
			bubbleSort_2(arr, ++i, ++i, false);
		}
	}

	static void swap(int[] arr, int first, int last) {

		int temp = arr[first];
		arr[first] = arr[last];
		arr[last] = temp;
	}
}
