package day_19_stacks_queues.problems;

import java.util.Arrays;
import java.util.Stack;

public class LargestRectangleinHistogram {
//	84. Largest Rectangle in Histogram

	public static void main(String[] args) {
//		int[] arr = new int[] { 2, 1, 5, 6, 2, 3, 1 };
//		int[] arr = new int[] { 2, 0, 2 };
//		System.out.println(largestRectangleArea1(arr));
//		findLeftSmaller(arr);
//		System.out.println();
//		findRightSmaller(arr);
//		System.out.println(largestRectangleArea(arr));

//		int[] arr = new int[] {3,2,10,11,5,10,6,3};
		int[] arr = new int[] { 2, 4 };
		System.out.println(efficeintWay(arr));
	}

	static int efficeintWay(int[] arr) {
		int maxRectAngle = 0;
//		int[] ans = new int[arr.length];
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < arr.length; i++) {

			while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
				int index = stack.pop();
				int left = stack.isEmpty() ? -1 : stack.peek();
				int rectAngle = arr[index] * (i - left - 1);
//				ans[index]  = arr[index]*(i-left-1);
				maxRectAngle = Math.max(maxRectAngle, rectAngle);
			}
			stack.push(i);
		}
//		if stack is not empty means still reactAngle needs to be count for some ele
		while(!stack.isEmpty()) {
			int index=stack.pop();
			int nse=arr.length;
			int pse=stack.isEmpty()?-1:stack.peek();
			maxRectAngle=Math.max(maxRectAngle, (nse-pse-1)*arr[index]);
		}
		return maxRectAngle;
	}

	public static int largestRectangleArea(int[] arr) {
		int maxRectAngle = 0; // because rectangle is 0 initially
		int[] leftSmall = findLeftSmaller(arr);
		int[] rightSmall = findRightSmaller(arr);
		for (int i = 0; i < arr.length; i++) {
			int width = rightSmall[i] - leftSmall[i] + 1;
			int max = width * arr[i];
			maxRectAngle = Math.max(maxRectAngle, max);
		}
		return maxRectAngle;
	}

	static int[] findLeftSmaller(int[] arr) {
		int[] leftSmall = new int[arr.length];
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < arr.length; i++) {

			while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
				stack.pop();
			}
			if (stack.isEmpty()) {
				leftSmall[i] = 0;
//				when the stack is empty the there is no left small elements 
//				and the first index become left small
			} else {
				leftSmall[i] = stack.peek() + 1;
//				+1 means boundary starts from leftSmall+1
			}
			stack.push(i);
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(leftSmall));
		return leftSmall;
	}

	static int[] findRightSmaller(int[] arr) {
		int[] rightSmall = new int[arr.length];
		Stack<Integer> stack = new Stack<>();
		int lastIndex = arr.length - 1;
		for (int i = arr.length - 1; i >= 0; i--) {

			while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
				stack.pop();
			}
			if (stack.isEmpty()) {
				rightSmall[i] = lastIndex;
//				when the stack is empty the there is no right small elements 
//				and the last index become right Small 
			} else {
				rightSmall[i] = stack.peek() - 1;
//				+1 means boundary starts from rightSmall - 1
			}
			stack.push(i);
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(rightSmall));
		return rightSmall;
	}

	public static int largestRectangleArea2(int[] arr) {
//		int maxRectAngle = Integer.MIN_VALUE;
		int maxRectAngle = 0; // because rectangle is 0 initially
		for (int i = 0; i < arr.length; i++) {
			int height = arr[i];

			int left = i;
			int right = i;

//			expand left
			while (left > 0 && arr[left - 1] >= height) {
				left--;
			}
//			expand right
			while (right < arr.length - 1 && arr[right + 1] >= height) {
				right++;
			}

			int width = right - left + 1; // 🧠 The Reason for +1: Inclusive Boundaries
			maxRectAngle = Math.max(maxRectAngle, width * height);
		}
		return maxRectAngle;
	}
}
