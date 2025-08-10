package day_9_linear_search;

import java.util.Arrays;

public class SearchInRange {

	public static void main(String[] args) {
//		int[] arr= {18,12,-7,3,14,28};
		int[] arr= {1 ,4 ,6, 12 ,34, 45, 50, 66};
//		 index      0  1  2   3   4   5   6   7
//		 value		1  2  3   4   5   6   7   8
		int start=2,end=6;//values
		System.out.println(binarySearchNumber(arr,45,start-1,end-1));
		System.out.println(linearSearchNumber(arr,45,start-1,end-1));
	}

	private static int binarySearchNumber(int[] arr, int target, int start, int end) {
		if(arr.length==0 || start>end ) return -1;
		
		while(start<=end) {
			int mid=(start+end)/2;
			
			if(arr[mid] == target) return mid;
			else if(arr[mid]<target) {
				start=mid+1;
			}else {
				end=mid-1;
			}
		}
		
		return -1;
	}
	static int linearSearchNumber(int[] arr,int target,int start,int end) {
		if(arr.length==0) return -1;
		for(int i=start;i<=end;i++) {
			if(arr[i]==target) return i;
		}
		return -1;
	}
}
