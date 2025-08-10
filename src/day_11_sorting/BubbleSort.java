package day_11_sorting;

import java.util.Arrays;

/*
 
 Bubble Sort is a simple sorting algorithm that repeatedly steps through the list, compares 
 adjacent elements, and swaps them if they are in the wrong order.
 It keeps "bubbling" the largest (or smallest) element to its correct position in each pass,
  like bubbles rising to the top.



 */
public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = { 7, 1, 4, 3, 2, 5, 6 };
//		            0 1 2 3 4 5 6
		bubbleSort(arr);
		System.err.println(Arrays.toString(arr));

	}

	public static void bubbleSort(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			boolean isSorted=false;
			for (int j = 1; j < arr.length - i; j++) {
				if (arr[j] < arr[j - 1]) {
					isSorted = true;
					int temp = arr[j - 1];
					arr[j - 1] = arr[j];
					arr[j] = temp;
				}
			}
			if(!isSorted) {
				break;
			}
		}
	}
}
