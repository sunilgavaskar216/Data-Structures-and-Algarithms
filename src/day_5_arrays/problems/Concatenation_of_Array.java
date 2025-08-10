package day_5_arrays.problems;

import java.util.Arrays;

public class Concatenation_of_Array {
//	1929. Concatenation of Array
	public static void main(String[] args) {
//		Input: nums = [1,2,1]
//		Output: [1,2,1,1,2,1]
		int[] arr= {1,2,1};
		System.out.println(Arrays.toString(getConcatenation(arr)));
	}
	public static int[] getConcatenation(int[] nums) {
		int len = nums.length;
        int[] arr=new int[2*nums.length];
        System.arraycopy(nums, 0, arr, 0, nums.length);
        System.arraycopy(nums, 0, arr, len, nums.length);
        return arr;
//        for(int i=0;i<nums.length;i++){
//            arr[i]=nums[i];
//
//            arr[nums.length+i]=nums[i];
//            System.out.println();
//        }
//        return arr;
//        @param        src      the source array.
//        * @param      srcPos   starting position in the source array.
//        * @param      dest     the destination array.
//        * @param      destPos  starting position in the destination data.
//        * @param      length   the number of array elements to be copied.
    }
}
