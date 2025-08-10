package day_8_arrays;

import java.util.Arrays;

public class SwapArrayElements {

	public static void main(String[] args) {
		int[] arr= {5,8,9,7,1,2,4};
		
//		swapElement(arr,0,6);
		swapArray(arr);
		System.out.println(Arrays.toString(arr));

	}

	private static void swapArray(int[] arr) {
		int start=0;
		int end=arr.length-1;
		
//		while(start<end) {
//			swapElement(arr,start,end);
//			start++;
//			end--;
//		}
		
		for(int i=0,j=arr.length-1;i<j;i++,j--) {
			swapElement(arr,i,j);
		}
		
	}

	private static void swapElement(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}

}
