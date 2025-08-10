package day_11_sorting.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindtheDuplicateNumber {

	public static void main(String[] args) {
		int arr[] = { 1, 3, 4, 2, 2 };
//		System.out.println(findtheDuplicateNumber(arr));
		System.out.println(findDupplicate(arr));
		System.err.println(Arrays.toString(arr));
	}

	public static int findDupplicate(int[] arr) {
		int i = 0;
		while (i < arr.length) {
			if (arr[i] != i + 1) { // Check If Current Element Is at the Right Position
				int correctIndex = arr[i] - 1;
				if (arr[i] != arr[correctIndex]) { // Check for Duplicate
					swap(arr, i, arr[i] - 1);
				} else {
//					The current value is a duplicate, because two values point to the 
//					same correct index.
					return arr[i];
				}
			} else {
				i++;
			}
		}
		return arr.length;
	}

	public static List<Integer> findtheDuplicateNumber(int[] arr) {
		int i = 0;
		while (i < arr.length) {
			int rightPosition = arr[i] - 1;
			if (arr[i] < arr.length && arr[i] != arr[rightPosition]) {
//				handles  the dupplicates values and insert it in missing element position
//				arr[i] < arr.length when the array has greater value than array size
				swap(arr, i, rightPosition);
			} else {
				i++;
			}

		}
		List<Integer> list = new ArrayList<>();
		for (int j = 0; j < arr.length; j++) {
			if (j + 1 != arr[j]) {
				list.add(arr[j]);
			}
		}
		return list;
	}

	private static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;

	}

}
//✅ Algorithm: Find Duplicate Using Cyclic Sort
//Step 1: Initialize Pointer
//Start with index i = 0.
//
//Step 2: Loop Through Array
//Repeat while i < arr.length:
//
//Step 3: Check If Current Element Is at the Right Position
//For each element at index i, check:
//
//Is arr[i] equal to i + 1?
//
//If yes, the current element is in the correct position, so move to next: i++
//
//If no, proceed to next step.
//
//Step 4: Compute Correct Index
//Compute the correct index where arr[i] should be:
//correctIndex = arr[i] - 1
//
//Step 5: Check for Duplicate
//If arr[i] != arr[correctIndex], the number is not yet in the correct position:
//
//Swap arr[i] and arr[correctIndex].
//
//If arr[i] == arr[correctIndex], then:
//
//The current value is a duplicate, because two values point to the same correct index.
//
//Return arr[i] as the duplicate.
//
//Step 6: End of Loop
//If no duplicate is found (shouldn’t happen in this problem), return arr.length as default.
//
