package day_10_binary_search.problems;

public class PeakIndexInMountainArray {

	public static void main(String[] args) {
		int[] arr= { 0,1,1,2,0 };
		System.out.println(peakIndexInMountainArray(arr));

	}
public static int peakIndexInMountainArray(int[] arr) {
        
	int start = 0, end = arr.length - 1;
    int mid = -1;
    while (start < end) {
        mid = start + (end - start) / 2;
        if (arr[mid] > arr[mid + 1]) {
        	end = mid;
//        	return arr[mid];
        } else {
            start=mid+1;
        }
    }
    return end;
    }
}
