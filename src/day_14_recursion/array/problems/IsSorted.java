package day_14_recursion.array.problems;

public class IsSorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 4, 5, 8, 9, 12 };
//		System.out.println(isSorted(arr, 0, arr.length - 1));
//		System.out.println(isSorted_1(arr, 0));
		System.out.println(isSorted_2(arr, 0));
	}

	static boolean isSorted_2(int[] arr, int index) {
		if (index == arr.length - 1)
			return true;
		return arr[index] < arr[index + 1] && isSorted_2(arr, ++index);
	}

	static boolean isSorted_1(int[] arr, int index) {
		if (index < arr.length - 1) {
			if (arr[index] > arr[index + 1]) {
				return false;
			} else {
				return isSorted_1(arr, ++index);
			}
		}

		return true;
	}

	static boolean isSorted(int[] arr, int start, int end) {
		if (start == end && arr[start] > arr[end + 1])
			return false;
		else if (start > end)
			return true;
		else if (arr[start] > arr[end])
			return false;

		return isSorted(arr, ++start, --end);
	}
}
