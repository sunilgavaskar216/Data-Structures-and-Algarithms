package LEVEL_1;

import java.util.Arrays;

public class QuickSort {
	static int check(int[] arr,int low,int high) {
		int pivot=arr[low];
		int i=low-1;
		for(int j=low;j<high;j++) {
			if(arr[j]>pivot) {
				i++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		int temp=arr[i+1];
		arr[i+1]=pivot;
		arr[low]=temp;
		Arrays.stream(arr).forEach(ele->System.out.print(ele+" "));
		System.out.println();
		return i+1;
	}

	static int partitionLow(int[] arr, int low, int high) {
        // Find the minimum element in the current subarray and use it as pivot
        int pivotIndex = low;
        for (int i = low + 1; i <= high; i++) {
            if (arr[i] < arr[pivotIndex]) {
                pivotIndex = i;
            }
        }

        // Move pivot to the start (low position)
        int temp = arr[low];
        arr[low] = arr[pivotIndex];
        arr[pivotIndex] = temp;

        int pivot = arr[low];
        int i = low;

        for (int j = low + 1; j <= high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j]
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Swap pivot to correct position
        temp = arr[i];
        arr[i] = arr[low];
        arr[low] = temp;

        // Print array after partition (for debugging)
        Arrays.stream(arr).forEach(ele -> System.out.print(ele + " "));
        System.out.println();

        return i;
    }
	static void quickSort(int[] arr,int low,int high) {
//		System.err.println(low+" "+high);
		if(low<high) {
//			int pivot=partition(arr, low, high);
			int pivot=partition(arr, low, high);
			quickSort(arr,low,pivot-1);
			quickSort(arr,pivot+1,high);
			
		}
	}
	static int partition(int[] arr,int low,int high) {
		int i=low-1;
		int pivot=arr[high];
		for(int j=low;j<high;j++) {
			if(arr[j]<pivot) {
				i++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		int temp=arr[i+1];
		arr[i+1]=arr[high];
		arr[high]=temp;
		Arrays.stream(arr).forEach(ele->System.out.print(ele+" "));
		System.out.println();
		return i+1;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] arr= {8,7,1,2,4,3,5};
		int[] arr= {7,4,3,1,9,5};
		quickSort(arr,0,arr.length-1);
	}

}
