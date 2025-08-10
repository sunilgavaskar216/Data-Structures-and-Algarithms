package day_10_binary_search.problems;

public class RotationCount {

//	the minimum element in the array will become the total count of rotation
	
	public static void main(String[] args) {
//		int[] arr= {4,5,6,7,0,1,2};//4 times
//		int[] arr= {1,2,3,4,5};
		int[] arr= {1,2,4,0};
		System.err.println(rotationCount(arr));
	}

//	public static int findPivot(int[] arr) {
//		int start=0,end=arr.length-1;
//		
//		while(start<=end) {
//			int mid=(start+end)/2;
//			
//			if(mid<end && arr[mid]>arr[mid+1]) {
//				return mid;
//			}else if(mid>start && arr[mid])
//		}
//	}
	public static int rotationCount(int[] arr) {
		int start=0,end=arr.length-1;
		
		while(start<end) {
			int mid=start+(end-start)/2;
			
//			to find smallest number 
			  // minimum is in right half
			if(arr[mid]>arr[end]) {
				start=mid+1;
			}else {
				  // minimum is in left half
				end=mid;
			}
			
//			to find biggest number 
//			if(arr[mid] > arr[mid+1]) {
//				end=mid;
//			}else {
//				start=mid+1;
//			}
//			OR 
//			if(arr[mid]<arr[end]) {
//				start=mid+1;
//			}else {
//				  // minimum is in left half
//				end=mid;
//			}
		}
		return  start;
	}
}
