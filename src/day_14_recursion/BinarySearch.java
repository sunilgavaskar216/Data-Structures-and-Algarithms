package day_14_recursion;

public class BinarySearch {

	public static void main(String[] args) {
		int[] arr = { 12, 45, 78, 65, 122, 124, 128, 130 };
//		            0   1  2  3  4   5   6   7
		System.err.println(binarySearch(arr, 0, arr.length - 1, 130));

	}

	public static int binarySearch(int[] arr, int start, int end, int target) {

		if (start > end)
			return -1;

		int mid = start + (end - start) / 2;

		if (arr[mid] == target) {
			return mid;
		} else if (arr[mid] < target) {
			return binarySearch(arr, mid + 1, end, target);
		} else {
			return binarySearch(arr, start, mid - 1, target);
		}

//		while(start<=end) {
//			int mid=start+(end-start)/2;
//			
//			if(arr[mid]==target) return mid;
//			else if(arr[mid] < target) {
//				return binarySearch(arr,mid+1,end,target);
//			}else {
//				return binarySearch(arr,start,mid-1,target);
//			}
//		}
//		return -1;
	}
}
