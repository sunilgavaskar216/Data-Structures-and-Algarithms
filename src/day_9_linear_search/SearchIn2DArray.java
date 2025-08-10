package day_9_linear_search;

import java.util.Arrays;

public class SearchIn2DArray {

	public static void main(String[] args) {
//		int[][] arr= new int[][]{
		int[][] arr= {
				{23,4,11},	
				{18,12,3,9},	
				{78,99,34,56},	
				{18,12},	
				
		};
		System.out.println(Arrays.toString(linearSearch(arr,99)));
		System.err.println(minValue(arr,99));
	}
	
	static int[] linearSearch(int[][] arr,int target) {
		if(arr.length==0) return new int[0];
	for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]==target) return new int[] {i,j};
			}
		}
		
		return new int[0];
	}
	
	static int minValue(int[][] arr,int target) {
		if(arr.length==0) return Integer.MIN_VALUE;
		int min=arr[0][0];
	for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]<min) {
					min = arr[i][j];
				}
			}
		}
		return min;
	}

}
