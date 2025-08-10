package day_10_binary_search;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch2DArray {

	public static void main(String[] args) {
		int[][] arr = { { 10, 20, 30, 40 }, { 15, 25, 35, 45 }, { 28, 29, 37, 49 },
//		{33,34,38,50}
		};
//		System.out.println("binarySearchIn2DArray: "+Arrays.toString(binarySearchIn2DArray(arr, 37)));
//		System.out.println(Arrays.toString(binarySearchInFlattenedSortedArray(arr, 37)));

		//EXAMPLE WHY Perfectly Flattened Sorted Matrix NOT GOOD FOR binarySearchIn2DArray
		int[][] arr1 = {
//				{-5,-4 ,-3 ,-2}, //11->2DArray=5 steps ,FlattenedSortedArray=1
			    {1 , 3 , 5 , 7},
			    {9 , 11, 13, 15},
//			    {17, 19, 21, 23},
//			    {25, 27, 29, 31}
			};

			System.out.println("binarySearchInFlattenedSortedArray: "+Arrays.toString(binarySearchInFlattenedSortedArray(arr1, 11)));
			System.out.println("binarySearchIn2DArray: "+Arrays.toString(binarySearchIn2DArray(arr1, 11)));
	}

//	=======>START 
	public static int[] binarySearchIn2DArray(int[][] arr, int target) {
		int r = 0;
		int c = arr[0].length - 1;
		int steps = 0;/// count steps
		while (r < arr.length && c >= 0) {
			steps++;
//			System.err.println(arr[r][c]);
			if (arr[r][c] == target) {
				System.err.println("Number of steps: " + steps);
				return new int[] { r, c };
			} else if (arr[r][c] < target) {
				r++;
			} else {
				c--;
			}
		}

		return new int[] {};
	}
//	=====> END 

//	=======>start
	private static int[] binarySearchInFlattenedSortedArray(int[][] arr, int target) {
		int n = arr.length;
		int m = arr[0].length;
		int steps = 0;/// count steps
		int left = 0, right = (m * n) - 1;

		while (left <= right) {steps++;
//			int mid = (left + right) / 2;
			int mid = left+(right-left)/2;
			int row = mid / m;
			int col = mid % m;
			System.err.println(arr[row][col]);
			if (arr[row][col] == target) {
				System.err.println("Number of steps: " + steps);
				return new int[] { row, col };
			} else if (arr[row][col] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}

		return new int[0];
	}

	/*
	 * The 2D array is sorted in a special way: Each row is sorted left to right,
	 * and the first element of each row is greater than the last element of the
	 * previous row. For example: 1 3 5 7 9 11 (7 > 5) 13 15 17 (13 > 11) So if we
	 * flatten it, the resulting 1D array is fully sorted: csharp Copy Edit [1, 3,
	 * 5, 7, 9, 11, 13, 15, 17]
	 */
//	=======>END
}
