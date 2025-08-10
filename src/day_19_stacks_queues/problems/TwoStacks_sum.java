package day_19_stacks_queues.problems;

import java.util.Arrays;

public class TwoStacks_sum {

	public static void main(String[] args) {
//		int value = 50;
//		int[] a = { 10, 20, 30 };
//		int[] b = { 5, 15, 25 };
		
		int value = 10;
		int[] a = { 1,2,3,4,5 };
		int[] b = { 6,7,8,9 };
		int maxCount = findMaxCount(value, a, b, 0, 0);
		System.out.println("Maximum count: " + maxCount);
	}

	private static int findMaxCount(int value, int[] a, int[] b, int sum, int count) {

		System.out.println("a=> " + Arrays.toString(a) + " sum=> " + sum + " count=> " + count);
		System.out.println("b=> " + Arrays.toString(b) + " sum=> " + sum + " count=> " + count);
		if (sum > value) {
			return count - 1;// when count exceed the actual value we'll do -1
		}
		if (a.length == 0 || b.length == 0) {
			return count;
		}
//		This copies the sub-array of a from index 1 (inclusive) to a.length (exclusive).
//		Arrays.copyOfRange(a, 1, a.length)
		int firstCount = findMaxCount(value, Arrays.copyOfRange(a, 1, a.length), b, sum + a[0], count + 1);
		int secondCount = findMaxCount(value, a, Arrays.copyOfRange(b, 1, b.length), sum + b[0], count + 1);

		return Math.max(firstCount, secondCount);

	}
}
