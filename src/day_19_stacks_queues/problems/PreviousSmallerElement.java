package day_19_stacks_queues.problems;

import java.util.Arrays;
import java.util.Stack;

public class PreviousSmallerElement {

	public static void main(String[] args) {
		int[] arr1 = new int[] { 2,1,5,6,2,3,1 };
		int[] arr2 = new int[] { 4, 12, 5, 3, 1, 2, 5, 3, 1, 2, 4, 6 };
//		previousSmallerElement1(arr2);
		previousSmallerElement1(arr1);
//		previousSmallerElement2(arr2);
	}

//	O(2n) => O(n)
	static void previousSmallerElement1(int[] arr) {
		int[] previousSmaller = new int[arr.length];
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < arr.length; i++) {
			while(!stack.isEmpty() && stack.peek()>=arr[i]) {
				stack.pop();
			}
			if (stack.isEmpty()) {
				previousSmaller[i] = -1;
			} else {
				previousSmaller[i] = stack.peek();
			}
			stack.push(arr[i]);
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(previousSmaller));
	}

//	O(n²)
	static void previousSmallerElement2(int[] arr) {
		int[] previousSmaller = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			for (int j = i - 1; j >= 0; j--) {
				if (arr[j] < arr[i]) {
					previousSmaller[i] = arr[j];
					break;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(previousSmaller));
	}
}
