package day_14_recursion.array.problems;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 48, 54 };
		int target = 6;
		System.err.println(linearSearch(arr, target, 0));
		System.err.println(linearSearch_1(arr, target, arr.length-1));
	}

	static int linearSearch(int[] arr, int target, int index) {

		if (index == arr.length)
			return -1;
		if (arr[index] == target)
			return index;

//		return  (arr[index] == target) || linearSearch(arr, target, index + 1);
		return linearSearch(arr, target, ++index);
	}

	static int linearSearch_1(int[] arr, int target, int index) {

		if (index == -1)
			return -1;
		if (arr[index] == target)
			return index;

//		return  (arr[index] == target) || linearSearch(arr, target, index + 1);
		return linearSearch_1(arr, target, --index);
	}

}
