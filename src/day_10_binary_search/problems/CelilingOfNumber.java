package day_10_binary_search.problems;

public class CelilingOfNumber {

	public static void main(String[] args) {
//		int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
//		System.out.println(ceiling(arr, 15));
		
		int[] arr = { 2, 4 };
		System.out.println(ceiling(arr, 5));
		System.out.println(floor(arr, 5));
	}

	/*
	 * Ceiling of a number : smallest element in an array greater than or equals
	 * to that number Arr= {2,3,5,9,14,16,18} target=15 15 is the ceiling number
	 * >=target
	 */
	private static int ceiling(int[] arr, int target) {
		int start = 0, end = arr.length-1;
//		if the target is greater than the greatest number in the array
		if(target>arr[arr.length-1]) {
			return -1;
		}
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
		return start;
	}
	private static int floor(int[] arr, int target) {
		int start = 0, end = arr.length-1;
//		if the target is smaller than the smallest number in the array
		if(target<arr[0]) {
			return -1;
		}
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
		return end;
	}

}
