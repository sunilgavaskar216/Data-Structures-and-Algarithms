package day_10_binary_search.problems;

import java.util.Arrays;

public class FindElementIninfiniteSortedArray {

	public static void main(String[] args) {
		String inpu="test";
		String inpu2="tset";
		char[] c1=inpu.toCharArray();
		char[] c2=inpu2.toCharArray();
		Arrays.sort(c1);
		Arrays.sort(c2);;
		System.err.println(Arrays.equals(c1, c2));
		int[] arr= { 3,5,7,9,10,90,100,130,140,160,170 };
		System.out.println(findElementIninfiniteSortedArray(arr,10));
	}

	static int findElementIninfiniteSortedArray(int[] arr, int target) {
		int start = 0;
		int end = 1;

		// condition to check weather the target is lies between the range
//		while (arr[end] < target) {
		while (target > arr[end]) {
			int newStart = end + 1;
//			double the box value 
//			end = previous end + (size of box)*2
			/*
	values	 4 5 6 7 8 9
	index	 0 1 2 3 4 5
	           s       e =>(5-1+1) = 5 (5,6,7,8,9)
	           from window =>end - (start-1) =>end-start+1
			 */
			end = end + (end - start + 1) * 2;
			start = newStart;
		}
		return binarySearch(arr, start, end, target);
	}

	private static int binarySearch(int[] arr, int start, int end, int target) {

		while (start <= end) {
			int mid = start + (end - start) / 2;

			if (arr[mid] == target)
				return mid;
			else if (target > arr[mid]) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return -1;
	}
}
