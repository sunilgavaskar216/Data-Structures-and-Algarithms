package day_5_arrays.problems;

import java.util.Arrays;

public class FindNUniqueIntegersSumuptoZero {
//	1304. Find N Unique Integers Sum up to Zero

	public static void main(String[] args) {
		
		System.out.println(Arrays.toString(sumZero(5)));
	}

	public static int[] sumZero(int n) {

		int[] arr = new int[n];
		
		int num=1;
		for(int i=0;i<arr.length/2;i++) {
			arr[i] = -num;
			arr[arr.length-1-i] = num;
			num++;
		}
		
		return arr;
	}
}
