package day_10_binary_search.problems;

public class SearchinRotatedSortedArray {

	public static void main(String[] args) {
//		int[] arr = { 4,5,6,7,8,1,2}; //  5
//		int[] arr = { 7,8,8,1,2,4,5,6}; //  5
		int[] arr = { 2,2,2,4,2,2,3}; //  	 For target=3  for duplicate
		System.out.println(searchInRotatedSortedArray(arr,3));
	}
	
	static int searchInRotatedSortedArray(int[] arr, int target) {
	    int s = 0, e = arr.length - 1;

	    while (s <= e) {
	        int m = s + (e - s) / 2;

	        if (arr[m] == target)
	            return m;

	        // To remove duplicate ambiguity
	        if (arr[m] == arr[s] && arr[m] == arr[e]) {
                // skip the duplicates
                // NOTE: what if these elements at start and end were the pivot??
                // check if start is pivot
                if (arr[s] > arr[s + 1]) {
                    return s;
                }
                s++;

                // check whether end is pivot
                if (arr[e] < arr[e - 1]) {
                    return e - 1;
                }
                e--;
            }
	        
	        else if (arr[s] <= arr[m]) { // left sorted
	            if (target >= arr[s] && target < arr[m])
	                e = m - 1;
	            else  
	                s = m + 1;
	        }
	        else { // right sorted
	            if (target > arr[m] && target <= arr[e])
	                s = m + 1;
	            else
	                e = m - 1;
	        }
	    }
	    return -1;
	}

}
