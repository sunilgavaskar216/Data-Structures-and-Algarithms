package day_14_recursion;

public class BinarySearch_TEST1 {
	public static void main(String[] args) {
		int[] nums = { -1, 0, 3, 5, 9, 12 };
		int target = 10;
		System.out.println(search(nums, target));
	}

	public static int search(int[] nums, int target) {
		int start = 0;
		int end = nums.length - 1;
		return binarySearch(nums, target, start, end);
	}

	static int binarySearch(int[] nums, int target, int start, int end) {
		if (start > end) {
			return -1;
		}
		int mid = start + (end - start) / 2;
		if (nums[mid] == target) {
			return mid;
		} else if (nums[mid] > target) {
			return binarySearch(nums, target, start, mid - 1);
		} else {
			return binarySearch(nums, target, mid + 1, end);
		}
	}
}
