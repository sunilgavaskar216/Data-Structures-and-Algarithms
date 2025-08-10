package day_14_recursion.sortings;

import java.util.Arrays;

public class MergerSort {

	public static void main(String[] args) {
		int arr[] = { 1, 4, 3, 2, 12, 31, 0, 7, 9, 3, 2 };
		System.out.println(Arrays.toString(mergeSort(arr)));
//		System.out.println(Arrays.toString(mergeSort_1(arr)));
	}

	static int[] mergeSort(int[] arr) {

		if (arr.length == 1)
			return arr;

		int mid = arr.length / 2;

		int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
		int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

		return merge(left, right);
	}

	private static int[] merge(int[] left, int[] right) {
		int[] arr = new int[left.length + right.length];
		int i = 0;
		int j = 0;
		int k = 0;
		while (i < left.length && j < right.length) {

			if (left[i] < right[j]) {
				arr[k] = left[i];
				i++;

			} else {
				arr[k] = right[j];
				j++;
			}
			k++;
		}

//		it is the possible that one of the array is not complete
		while (i < left.length) {
			arr[k] = left[i];
			i++;
			k++;
		}
		while (j < right.length) {
			arr[k] = right[j];
			j++;
			k++;
		}
		return arr;
	}
	
	static int[] mergeSort_1(int[] arr) {

		if (arr.length == 1)
			return arr;
		int mid = arr.length / 2;

		int[] left = mergeSort_1(Arrays.copyOfRange(arr, 0, mid));
		int[] right = mergeSort_1(Arrays.copyOfRange(arr, mid, arr.length));

		return merge_1(left, right);

	}

	static int[] merge_1(int[] left, int[] right) {

		int[] mix = new int[left.length + right.length];
		int i = 0, j = 0, k = 0;

		while (i < left.length && j < right.length) {

			if (left[i] < right[j]) {
				mix[k] = left[i];
				i++;
			} else {
				mix[k] = right[j];
				j++;
			}
			k++;
		}

		while (i < left.length) {
			mix[k++] = left[i++];
		}
		while (j < right.length) {
			mix[k++] = right[j++];
		}

		return mix;
	}
}
