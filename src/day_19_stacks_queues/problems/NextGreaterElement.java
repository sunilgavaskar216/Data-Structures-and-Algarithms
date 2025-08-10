package day_19_stacks_queues.problems;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {
	public static void main(String[] args) {
		int[] arr1 = new int[] { 2,1,5,6,2,3,1 };
		int[] arr2 = new int[] { 4, 12, 5, 3, 1, 2, 5, 3, 1, 2, 4, 6 };
//		nextGreaterElement(arr2);
		nextGreaterElement(arr1);
//		nextGreater(arr2);
	}
	static void nextGreater(int[] arr) {
//		arr = 4, 12, 5, 3, 1, 2, 5, 3, 1, 2, 4, 6
//		search on right side
		int[] nextGreater = new int[arr.length];
		Stack<Integer> stack = new Stack<>();
		for (int i = arr.length - 1; i >= 0; i--) {
//			while (!stack.isEmpty() && arr[i] >= stack.peek()) {
			while (!stack.isEmpty() && stack.peek() <= arr[i]) {
				stack.pop();
			}
			if (stack.isEmpty()) {
				nextGreater[i] = -1;
			} else {
				nextGreater[i] = stack.peek();
			}
			stack.push(arr[i]);
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(nextGreater));
	}
	// )(n square)
	static void nextGreaterElement(int[] arr) {
		int[] nextGreater = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] > arr[i]) {
					nextGreater[i] = arr[j];
					break;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(nextGreater));
	}
}
