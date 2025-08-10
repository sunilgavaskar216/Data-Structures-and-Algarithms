package day_11_sorting;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int[] arr = { 5, 3, 4, 1, 2 };
		int[] arr2 = { 0,-23,5,05,10 };
		System.out.println("Original Array: " + Arrays.toString(arr));
		insertionSort(arr);
		System.out.println("Sorted Array:   " + Arrays.toString(arr));
		insertionSort2(arr2);
		System.out.println("Sorted Array:   " + Arrays.toString(arr2));

	}

	/*
	 * The first implementation (insertionSort) is generally better due to its
	 * efficiency and clarity. It adheres closely to the standard insertion sort
	 * algorithm
	 */
	public static void insertionSort(int[] arr) {
		for(int i=1;i<arr.length;i++) {
			int key=arr[i];  // 
			int j=i-1;
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j--;//
			}
			arr[j+1]=key;
		}
	}

	public static void insertionSort2(int[] arr) {

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j > 0; j--) {
				if (arr[j] < arr[j - 1]) {
					swap(arr, j, j - 1);
				} else { //// when the left hand side is sorted already
					break;
				}
			}
		}

	}

	static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
	}
}
