package day_5_arrays.problems;

public class Maximum_Subarray {
//	53. Maximum Subarray

	public static void main(String[] args) {
//		int[] arr= {-2,1,-3,4,-1,2,1,-5,4}; //6
		int[] arr = { 5, 4, -1, 7, 8 }; // 23
		/*
		 * -2 -2+1 -2+1-3
		 */
		System.out.println(maxSubArray(arr));
	}

	public static int maxSubArray(int[] nums) {
		int maxSum=Integer.MIN_VALUE;
		int currentSum=0;
		
		for(int i=0;i<nums.length;i++) {
			/*
			 * You're trying to find the maximum sum of a contiguous sub-array, so at every step, 
			 * you face this decision:
			   “Should I continue the sub-array I’ve been building so far, or 
			   start fresh from this new number?”
			 */
			currentSum = currentSum+nums[i];
			if(currentSum<0) currentSum=0;
			maxSum = Math.max(maxSum, currentSum);
		}
		
		return maxSum;
	}
	
	public static int maxSubArray_1(int[] nums) {
		int maxSum=nums[0];
		int currentSum=nums[0];
		
		for(int i=1;i<nums.length;i++) {
			/*
			 * You're trying to find the maximum sum of a contiguous sub-array, so at every step, 
			 * you face this decision:
			   “Should I continue the sub-array I’ve been building so far, or 
			   start fresh from this new number?”
			 */
			currentSum = Math.max(nums[i], currentSum+nums[i]);
			maxSum = Math.max(maxSum, currentSum);
		}
		
		return maxSum;
	}

	public static int maxSubArray_2(int[] nums) {

		int maxSum = nums[0];
		int currentSum = 0;
		for (int i = 0; i < nums.length; i++) {
			currentSum = 0;
			for (int j = i; j < nums.length; j++) {
				currentSum += nums[j];
				if (currentSum > maxSum) {
					maxSum = currentSum;
//					System.out.println(maxSum);
				}

			}
		}

		return maxSum;
	}
}

/*
 * ✅ Kadane's Algorithm (Efficient Solution): This algorithm finds the maximum
 * sub-array sum in O(n) time.
 * 
 * 🔸 Logic: You go through each element.
 * 
 * Keep track of:
 * 
 * currentSum: maximum sum ending at the current index.
 * 
 * maxSum: overall maximum sum found so far.
 */
