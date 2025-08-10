package LEVEL_1;

import java.util.Arrays;

public class Sorting {
	
	

	public static void main(String[] args) {

		int[] nums = { 6, 8, 9, 2, 4, 5 };
//		bubbleSort(nums);
//		selectionSort(nums);
		insertionSort(nums);
	}

	static void insertionSort(int[] arr) {
		
		int key=-1;
		int j=0;
		for(int i=1;i<arr.length;i++) {
			key=arr[i];
			j=i-1;//{4,2,7,8,1,5,3,9};
//			2 4 7 8
			
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
			Arrays.stream(arr).forEach(ele->System.out.print(ele+" "));
			System.out.println();
		}
	}
	private static void selectionSort(int[] nums) {
//		selecting minimum value 
		try {
			
		
		int minIndex=-1;
				for(int i=0;i<nums.length-1;i++) {//for  number of iterations,
					//nums.length-1 last or first index will sort automatically
					minIndex=i;
					for(int j=i+1;j<nums.length;j++) {
//						if(nums[j]>nums[minIndex]) { descending order
						if(nums[minIndex]>nums[j]) { //ascending order
							minIndex=j;
						}
					}
					int temp=nums[i];
					nums[i]=nums[minIndex];
					nums[minIndex]=temp;
					Arrays.stream(nums).forEach(ele->System.out.print(ele+" "));
					System.out.println();
				}
//				Arrays.stream(nums).forEach(System.out::println);//time complexity O(n^2)
		}
				 catch (Exception e) {
					 e.printStackTrace();
				 }
			}

	private static void bubbleSort(int[] nums) {
		int steps = 0;
		for (int i = 0; i < nums.length - 1; i++) {// for number of iterations
			for (int j = 0; j < nums.length - 1 - i; j++) { // for swaping steps=(length*length-1)/2
//			for(int j=0;j<nums.length-1;j++) {//steps=length*length-1
				// nums.length-1-i represents last value is sorted already
				steps++;
				if (nums[j] > nums[j + 1]) {
					int temp = nums[j];
					nums[j] = nums[j + 1];
					nums[j + 1] = temp;
				}
			}
		}
		System.out.println(steps);
		Arrays.stream(nums).forEach(System.out::println);// time complexity O(n^2)
	}

}
