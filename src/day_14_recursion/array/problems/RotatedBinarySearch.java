package day_14_recursion.array.problems;

public class RotatedBinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 4 };
		int target = 2;
		System.err.println(rotatedBinarySearch(arr, target));
		System.out.println(rotatedBinarySearch_1(arr, target, 0, arr.length - 1));
	}

	static int rotatedBinarySearch_1(int[] arr, int target, int start, int end) {

		if (start > end)
			return -1;

		int mid = start + (end - start) / 2;
		if (arr[mid] == target) {
			return mid;
		} else if (arr[mid] >= arr[start]) {
			if (target >= arr[start] && target < arr[mid]) {
				return rotatedBinarySearch_1(arr, target, start, mid - 1);
			} else {
				return rotatedBinarySearch_1(arr, target, mid + 1, end);
			}
		} else {
			if (target > arr[mid] && target <= arr[end]) {
				return rotatedBinarySearch_1(arr, target, mid + 1, end);
			} else {
				return rotatedBinarySearch_1(arr, target, start, mid - 1);
			}
		}

	}

	static int rotatedBinarySearch(int arr[], int target) {

		int start = 0, end = arr.length - 1;

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] == target) {
				return mid;
			} else if (arr[start] <= arr[mid]) {

				if (target < arr[mid] && target >= arr[start]) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}

			} else {
				if (target > arr[mid] && target <= arr[end]) {
					start = mid + 1;
				} else {
					end = mid - 1;
				}
			}
		}

		return -1;

	}
}
