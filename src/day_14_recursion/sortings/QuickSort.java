package day_14_recursion.sortings;

import java.util.Arrays;

//best case : O(n log(n))
//worst case: O(n2)
public class QuickSort {
	public static void main(String[] args) {

		int[] arr = { 5, 4, 7, 3, 2, 1 };
		quickSort(arr, 0, arr.length - 1);
		System.err.println(Arrays.toString(arr));
	}

	static void quickSort(int[] arr, int low, int high) {

//		if(high - low == 1) { // low<high
		if (low >= high) {
			return;
		}
		int s = low;
		int e = high;
		int mid = low + (high - low) / 2;
		int pivot = arr[mid];

		while (s <= e) {
			while (arr[s] < pivot) {
				s++;
			}
			while (arr[e] > pivot) {
				e--;
			}
//			when ele are in wrong position 
			if (s <= e) {
				int temp = arr[s];
				arr[s] = arr[e];
				arr[e] = temp;
				s++;
				e--;
			}
		}
		// now the pivot is at correct index now sort 2 halfs
		quickSort(arr, low, e); 
		// sort the left part (we can't use s as a last index because s exceeds the
		// pivot index and the pivot is located at correct position no need to change it,the e is at before pivot
		quickSort(arr, s, high); // sort the right part
//		s is at after the pivot index

	}
}
