package day_14_recursion.sortings;

import java.util.Arrays;

public class MrgerSort_2 {

	public static void main(String[] args) {

		int arr[] = { 1, 4, 3, 2, 12, 31, 0, 7, 9, 3, 2 };
		mergeSort(arr, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
	}

	static void mergeSort(int[] arr, int left, int right) {

		if (left < right) {

			int mid = (left + right) / 2;

			mergeSort(arr, 0, mid);   // splits the left part
			mergeSort(arr, mid + 1, right); // splits the right part

			merge(arr, left, right, mid); // sort and merge the left and right part
		}
	}

	private static void merge(int[] arr, int left, int right, int mid) {

		int leftArraySize = mid - left + 1; // +1 because index starts from 0 if array size is 1 then left is 0 so

		int rightArraySize = right - mid;

		int[] first = new int[leftArraySize];
		int[] last = new int[rightArraySize];

		for (int i = 0; i < leftArraySize; i++) {
			first[i] = arr[left + i]; // the left index is always not starts from 0 (0-mid)
		}
		for (int i = 0; i < rightArraySize; i++) {
			last[i] = arr[mid + 1 + i];// the right array index starts from mid+1 (mid+1 - right)
		}

		int i = 0, j = 0, k = left; // k=left left is the starting spot where you're supposed to place the sorted
									// toys.

		while (i < first.length && j < last.length) {
			if (first[i] < last[j]) {
				arr[k++] = first[i++];
			} else {
				arr[k++] = last[j++];
			}
		}

		while (i < first.length) {
			arr[k++] = first[i++];
		}
		while (j < last.length) {
			arr[k++] = last[j++];
		}
	}
}
