package day_5_arrays.problems;

public class FindNumberswithEvenNumberofDigits {
//	1295. Find Numbers with Even Number of Digits

	public static void main(String[] args) {
		int[] arr = { 12, 345, 2, 6, 7896 }; // 1
		System.out.println(findNumbers(arr));
	}

	public static int findNumbers(int[] nums) {

		return evenDigits(nums, 0, 0);
	}

	public static int evenDigits(int[] arr, int index, int count) {

		if (index == arr.length)
			return count;

		if (isEven(arr[index]))
			count++;

		return evenDigits(arr, index + 1, count);
	}

	public static boolean isEven(int num) {

		return countDigits(num) % 2 == 0;
	}

	public static int countDigits(int num) {
		if (num == 0)
			return 0;
		return 1 + countDigits(num / 10);

	}

	public static int findNumbers_1(int[] nums) {
		int evenNumCount = 0;
		for (int i = 0; i < nums.length; i++) {
			if (("" + nums[i]).length() % 2 == 0) {
				evenNumCount++;
			}
		}
		return evenNumCount;
	}
}
