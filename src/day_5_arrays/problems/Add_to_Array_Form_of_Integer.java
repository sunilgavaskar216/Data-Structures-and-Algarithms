package day_5_arrays.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;


public class Add_to_Array_Form_of_Integer {
//	989. Add to Array-Form of Integer
	/*
	 * Example 1:
	 * 
	 * Input: num = [1,2,0,0], k = 34 Output: [1,2,3,4] Explanation: 1200 + 34 =1234
	 * Example 2: Input: num = [2,7,4], k = 181 Output: [4,5,5] Explanation: 274 +
	 * 181 = 455
	 */

	public static void main(String[] args) {
//		int[] num = {1,2,0,0};
//		int k=34;
//		int[] num = { 1, 2, 6, 3, 0, 7, 1, 7, 1, 9, 7, 5, 6, 6, 4, 4, 0, 0, 6, 3 };
//		int k = 516;
		
		// example input for count>0 
		int[] num= {2,1,5};
		int k = 806;
		for (Integer i : addToArrayForm(num, k)) {
			System.err.print(i);
		}
	}

	public static List<Integer> addToArrayForm(int[] num, int k) {
		LinkedList<Integer> list = new LinkedList();
        int l = num.length;
        int count = k;

        int i = l;
        while (--i >= 0 || count > 0) {
            if (i >= 0) {
                count += num[i];
            }

            list.addFirst(count % 10); /// no need to reverse the array
            count /= 10;
        }
        return list;
	}
	public static List<Integer> addToArrayForm_1(int[] num, int k) {
		List<Integer> list = new ArrayList();
		int l = num.length;
		int count = k;

		int i = l;
		while (--i >= 0 || count > 0) {
			if (i >= 0) {
				count = count + num[i];
			}

			list.add(count % 10);
			count /= 10;
		}
		Collections.reverse(list);
		return list;

		// WON'T WORK FOR LARGET VALUES
//		because it gives negative values (-23982372225452)
//		long totalSum = totalArrayCount(num, 0, 0) + k;
//		List<Integer> list = new ArrayList<>();
//		for (String c : ("" + Math.abs(totalSum)).split("")) {
//			list.add(Integer.parseInt(c));
//		}
//		return list;
	}

	public static long totalArrayCount(int[] nums, int index, long sum) {
		if (nums.length == index)
			return sum;

		return totalArrayCount(nums, index + 1, sum * 10 + nums[index]);
	}
}
