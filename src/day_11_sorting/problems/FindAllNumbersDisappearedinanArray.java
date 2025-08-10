package day_11_sorting.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//448. Find All Numbers Disappeared in an Array
//in the range [1, n]
public class FindAllNumbersDisappearedinanArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {4,3,2,7,8,2,3,1};  //[5,6]
//		int arr[]= {1,2,3,5};  //[4]
		System.out.println(findDisappearedNumbers(arr));;
		System.err.println(Arrays.toString(arr));
	}


	public static List<Integer> findDisappearedNumbers(int[] arr) {
		
		int i=0;
		while(i<arr.length) {
			int rightPosition = arr[i]-1;
			if( arr[i]!=arr[rightPosition]) {
//				handles  the dupplicates values and insert it in missing element position
//				arr[i] < arr.length when the array has greater value than array size
				swap(arr,i,rightPosition);
			}else {
				i++;
			}
			
		}
		List<Integer> list= new ArrayList<>();
		for(int j=0;j<arr.length;j++) {
			if(j+1!=arr[j]) {
				list.add(j+1);
			}
		}
		return list;
	}


	private static void swap(int[] arr, int start, int end) {
		int temp=arr[start];
		arr[start]=arr[end];
		arr[end]=temp;
		
	}
}
