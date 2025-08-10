package day_10_binary_search.problems;

import java.util.Arrays;

public class FirstLastPositionofElementSortedArray {

	public static void main(String[] args) {
		int[] arr = { 5, 7, 7, 7, 7, 8, 8, 10 };
		// 0 1 2 3 4 5 6 7
		System.out.println(Arrays.toString(firstAndLastAccurence(arr, 100)));
		
		int[] arr1= {5,7,7,8,8,10};
		          // 0 1 2 3 4  5  
		System.out.println(Arrays.toString(searchRange(arr1, 8)));
	}

	// beat % will change for same code 

    // =============================>4RTH optimised one
    public static int[] searchRange(int[] arr, int target) {
       if(arr.length==0) return new int[]{-1,-1};
       int first=findBound(arr,target,true);

       if(first==-1) return new int[]{-1,-1};

       int last=findBound(arr,target,false);

       return new int[]{first,last};
    }

    private static int findBound(int[] arr, int target, boolean isFirst) {
        int start = 0, end = arr.length - 1;
        int index = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                index = mid;
                if (isFirst)
                    end = mid - 1;
                else
                    start = mid + 1;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return index;
    }
    
    // =============================>2ND
//   	public static int[] searchRange(int[] arr, int target) {
//   		if (arr.length == 0)
//   			return new int[] { -1, -1 };
//   		int first = findFirst(arr, target);
//   		int last = findLast(arr, target);
//   		return new int[] { first, last };
//
//   	} 
//	static int findFirst(int[] arr, int target) {
//		int index = -1;
//		int start = 0, end = arr.length-1;
//
//		while (start <= end) {
//			int mid = start + (end - start) / 2;
//			if (arr[mid] >= target) {
//				end = mid - 1;
//			} else {
//				start = mid + 1;
//			}
//			if (arr[mid] == target)
//				index = mid;
//		}
//		return index;
//	}
//
//	static int findLast(int[] arr, int target) {
//		int index = -1;
//		int start = 0, end = arr.length-1;
//
//		while (start <= end) {
//			int mid = start + (end - start) / 2;
//
//			if (arr[mid] <= target) {
//				start = mid + 1;
//			} else {
//				end = mid - 1;
//			}
//			if (arr[mid] == target)
//				index = mid;
//		}
//		return index;
//	}
	
//=================================>FIRST MINE CODE
	private static int[] firstAndLastAccurence(int[] arr, int target) {
		if (arr.length == 0)
			return new int[] { -1, -1 };
		int start = 0, end = arr.length - 1;
		int mid = 0;
		while (start <= end) {
			mid = start + (end - start) / 2;
			if (arr[mid] == target)
				break;
			else if (arr[mid] < target) {
				start = start + 1;
			} else {
				end = mid - 1;
			}
		}
		if (arr[mid] == target) {
			int l = mid, r = mid;
			while (l > 0) {
				if (arr[l - 1] == target) {
					l--;
				} else {
					break;
				}
			}
			while (r < arr.length - 1) {
				if (arr[r + 1] == target) {
					r++;
				} else {
					break;
				}
			}
			return new int[] { l, r };
		}
		return new int[] { -1, -1 };
	}

}
