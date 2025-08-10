package day_5_arrays.problems.medium;

import java.util.Arrays;

public class FindFirstandLastPositionofElementinSortedArray {
//34	Find First and Last Position of Element in Sorted Array

	public static void main(String[] args) {

//		int arr[]= {5,7,7,8,8,10};
//		int target=8;
		int arr[]= {1};
		int target=1;
		System.out.println(Arrays.toString(searchRange(arr,target)));
	}

	public static int[] searchRange(int[] nums, int target) {

		int first = findIndex(nums,target,true);
		if(first==-1) return new int[] {-1,-1};
		int last=findIndex(nums,target,false);
		return new int[] {first,last};
	}

	private static int findIndex(int[] nums, int target, boolean isFirst) {
		
		int start=0,end=nums.length-1;
		int index=-1;
		while(start<=end) {
			int mid=start+(end-start)/2;
			
			if(nums[mid] == target) {
				index=mid;
				if(isFirst) {
					end=mid-1;
				}else {
					start=mid+1;
				}
			}else if(nums[mid] > target) {
				end=mid-1;
			}else {
				start=mid+1;
			}
		}
		return index;
	}
}
