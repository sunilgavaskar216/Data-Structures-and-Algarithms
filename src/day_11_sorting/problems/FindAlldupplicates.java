package day_11_sorting.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//442. Find All Duplicates in an Array

public class FindAlldupplicates {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 7, 8, 2, 3, 1 };
		System.out.println(findDuplicates(arr));
		System.err.println(Arrays.toString(arr));
	}

	public static List<Integer> findDuplicates(int[] arr) {
		List<Integer> list = new ArrayList<>();

		int i = 0;
		while (i < arr.length) {
			int rightPosition = arr[i] - 1; // nums starts from 1-n
			if (arr[i] != arr[rightPosition]) {
				swap(arr, i, rightPosition);
			} else {
				i++;
			}
		}
		for (int j = 0; j < arr.length; j++) {
			if (j + 1 != arr[j]) {
				list.add(arr[j]);
			}
		}
		return list;
	}
//	 public static List<Integer> findDuplicates(int[] arr) {
//	        
//		 List<Integer> list = new ArrayList<>();
//		 
//		 int i=0;
//		 while(i<arr.length) {
//			 if(arr[i]!=i+1) {
//				 int rightPosition = arr[i]-1;
//				 if(arr[i] != arr[rightPosition]) {
//					 swap(arr,i,rightPosition);
//				 }else {
//					 list.add(arr[i]);
//					 i++;
//				 }
//			 }else {
//				 i++;
//			 }
//		 }
//		 
//		 return list;
//	    }

	private static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;

	}
}
