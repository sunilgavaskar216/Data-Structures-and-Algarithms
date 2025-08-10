package day_10_binary_search.problems;

public class SearchInMountain {
/// 1095 leetcode
	public static void main(String[] args) {
//		int[] arr = { 0, 1, 1, 2, 0 ,1,2,3};
//		int[] arr = { 1,5,2}; //2
		int[] arr = { 0,5,3,1}; //1
		System.out.println(searchInMountain(arr,1));
		
	}
	static int searchInMountain(int[] arr,int target) {
		int peak=peakElement(arr);
		int start = 0;
		int index=binarySearch(arr,start,peak,target);
		if(index!=-1) {
			return index;
		}
		return orderAgnosticBnarySearch(arr, peak+1, arr.length-1, target);
	}
	
	static int binarySearch(int[] arr,int start,int end,int target) {
		while(start<=end) {
			int mid=start+(end-start)/2;
			if(arr[mid]==target) {
				return mid;
			}else if(arr[mid]<target) {
				start=mid+1;
			}else {
				end=mid-1;
			}
		}
		return -1;
	}
	static int orderAgnosticBnarySearch(int[] arr,int start,int end,int target) {
		while(start<=end) {
			int mid=start+(end-start)/2;
			if(arr[mid]==target) {
				return mid;
			}else if(arr[mid]<target) {
				end=mid-1;
			}else {
				start=mid+1;
			}
		}
		return -1;
	}
	static int peakElement(int[] arr) {
		int start = 0, end = arr.length - 1;

		while (start < end) { 
//    <= is not there because there is no target and the peak element is
//		max number in an array when both start and end pointing to same element then it is a peak element

			int mid = start + (end - start) / 2;

			if (arr[mid] > arr[mid + 1]) {
				end = mid;
			} else {
				start = mid + 1;
			}
		}
//		both are pointing at the same index 
		return start;
	}
}
