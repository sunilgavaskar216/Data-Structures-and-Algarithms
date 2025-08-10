package LEVEL_1;

import java.util.Arrays;

public class Test {
	public static void selectionsort(int[] arr) {
		int minIndex=-1;
		for(int i=0;i<arr.length-1;i++) {
			minIndex=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[minIndex]) {
					minIndex=j;
				}
//				if(arr[minIndex]>arr[j]) { //ascending order
//					minIndex=j;
//				}
			}
			int temp=arr[i];
			arr[i]=arr[minIndex];
			arr[minIndex]=temp;
		}
		Arrays.stream(arr).forEach(System.out::println);
	}
public static void bubbleSort(int[] arr) {
		
		int minIndex=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;i<arr.length-1;j++) {
				if(arr[j]<arr[minIndex]) {
					minIndex=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[minIndex];
			arr[minIndex]=temp;
		}
		Arrays.stream(arr).forEach(System.out::println);
	}

public static void insertionSort(int arr[]) {
	int key=-1;
	int j=-1;
	
	for(int i=1;i<arr.length;i++) {
		key=arr[i];
		j=i-1;
		
		while(j>=0 && arr[j]>key) {
			arr[j+1]=arr[j];
			j--;
		}
		arr[j+1]=key;
	}
	Arrays.stream(arr).forEach(System.out::println);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,2,7,8,1,5,3,9};
//		bubbleSort(arr);
//		selectionsort(arr);
		insertionSort(arr);
		

}
}
