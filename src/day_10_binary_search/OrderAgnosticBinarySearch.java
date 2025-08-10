package day_10_binary_search;

import java.util.Arrays;

public class OrderAgnosticBinarySearch {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		int[] arr1= {5,4,3,2,1};
		int target=4;
//		if(arr[0]<arr[arr.length-1]) {
//			System.out.println("binarySearch: "+binarySearch(arr,target));
//		}else {
//			System.out.println("agnosticBinarySearch: "+OrderAgnosticBinarySearch(arr1,target));
//		}
		System.out.println("agnosticBinarySearch: "+combinationBinarySearch(arr,target,false));
		System.out.println("agnosticBinarySearch: "+combinationBinarySearch(arr1,target,true));
	}

	private static int OrderAgnosticBinarySearch(int[] arr, int target) {
		int left=0,right=arr.length-1;
		
		while(left<=right) {
			int mid=left+(right-left)/2;
			if(arr[mid] == target) return mid;
			else if(arr[mid]<target) right=mid-1;
			else left=mid+1;
		}
		return -1;
	}

	private static int binarySearch(int[] arr, int target) {
		int left=0,right=arr.length-1;
		
		while(left<=right) {
			int mid=left+(right-left)/2;
			if(arr[mid] == target) return mid;
			else if(arr[mid]<target) left=mid+1;
			else right=mid-1;
		}
		return -1;
	}
	private static int combinationBinarySearch(int[] arr, int target,boolean isAgnosticArray) {
		int left=0,right=arr.length-1;
		
		while(left<=right) {
			int mid=left+(right-left)/2;
			
			if(isAgnosticArray) {
				if(arr[mid] == target) return mid;
				else if(arr[mid]<target) right=mid-1;
				else left=mid+1;
			}else {
				if(arr[mid] == target) return mid;
				else if(arr[mid]<target) left=mid+1;
				else right=mid-1;
			}
		}
		return -1;
	}
}
