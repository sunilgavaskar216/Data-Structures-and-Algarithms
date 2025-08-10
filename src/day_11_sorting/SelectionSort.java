package day_11_sorting;

import java.util.Arrays;

public class SelectionSort {

	/*
	 * Selection Sort is a simple comparison-based sorting algorithm. It works by
	 * repeatedly selecting the smallest (or largest) element from the unsorted
	 * portion of the array and moving it to its correct position in the sorted
	 * portion.
	 */
	public static void main(String[] args) {
		int[] arr = { 7, 1, 4, 3 };
//		int[] arr = { 7, 1, 4, 3, 2, 5, 6 };
//		selectionSort(arr);
		selectionSort2(arr);
		System.err.println(Arrays.toString(arr));

	}

	public static void selectionSort(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			int min = i;

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) { //ascending order 
//				if (arr[j] > arr[min]) { //descending order 
					min = j;
				}
			}
			int temp=arr[i];
			arr[i] = arr[min];
			arr[min]=temp;
		}
	}
	
	public static void selectionSort2(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			int last = arr.length-i-1;
			int maxIndex=findMaximumElement(arr,0,last);
			swapTwoIndeces(arr,last,maxIndex);
		}

	}

	private static int findMaximumElement(int[] arr, int start, int end) {
		int max=start;
		
		for(int i=start;i<=end;i++) {
//			if(arr[i] > arr[max]) {
			if(arr[max] < arr[i]) {
				max=i;
			}
		}
		return max;
	}
	
	static void swapTwoIndeces(int[] arr,int start,int end) {
		int temp=arr[start];
		arr[start] = arr[end];
		arr[end]=temp;
	}
}
