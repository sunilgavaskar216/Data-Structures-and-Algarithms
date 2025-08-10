package day_10_binary_search.problems;

public class SplitArraylargestSum {
//	410. Split Array Largest Sum
	/*
	 * Example 1:
	 * 
	 * Input: nums = [7,2,5,10,8], k = 2 Output: 18 Explanation: There are four ways
	 * to split nums into two subarrays. The best way is to split it into [7,2,5]
	 * and [10,8], where the largest sum among the two subarrays is only 18. 
	 * 
	 * Example :
	 * Input: nums = [1,2,3,4,5], k = 2 Output: 9 Explanation: There are four ways
	 * to split nums into two subarrays. The best way is to split it into [1,2,3]
	 * and [4,5], where the largest sum among the two subarrays is only 9.
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 7, 2, 5, 10, 8 };
		System.err.println(splitArray(arr, 2));
	}

	public static int splitArray(int[] arr, int k) {
//		k= how many sub-array
		int start = 0; // start is the maximum number in an array
		int end = 0; // end is the sum of total elements

		for (int i = 0; i < arr.length; i++) {
			start = Math.max(start, arr[i]);
			end += arr[i];
		}

		while (start < end) {

			int mid = start + (end - start) / 2;
			int sum = 0;
			int pieces = 1;
			for (int num : arr) {
				if (sum + num > mid) {
					sum = num;
					pieces++;
				} else {
					sum += num;
				}
			}

			if (pieces > k) {
				start = mid + 1;
			} else {
				end = mid;
			}
		}

		return end;// both end and start are pointing at same index
	}
}
