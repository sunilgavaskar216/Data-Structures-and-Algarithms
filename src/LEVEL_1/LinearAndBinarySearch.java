package LEVEL_1;

import java.time.Instant;
import java.util.Scanner;

public class LinearAndBinarySearch {

	static int linearSearch(int[] list,int target,int steps) {
		for(int i=0;i<list.length-1;i++) {
			steps++;
			if(list[i]==target) {
				System.out.println("Septs taken by lineat search is: "+steps);
				return i;
			}
		}
		return -1;
	}
	static int binarySearch(int[] list,int target) {
		int left=0;
		int right=list.length-1;
		while(left<=right) {
			int mid=(left+right)/2;//1 4 6 12 34 45 50 66
			if(list[mid]==target) {
				return mid;
			}else if(list[mid]<target) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
		return -1;
	}
	static int binarySearch2(int[] list,int target,int left,int right,int steps) {
		if(left<=right) {
			steps++;
			int mid=(left+right)/2;//1 4 6 12 34 45 50 66
			if(list[mid]==target) {
				System.out.println("Septs taken by binary search is: "+steps);
				return mid;
			}else if(list[mid]<target) {
				return binarySearch2(list,target,mid+1,right,steps);
			}else {
				return binarySearch2(list,target,left,mid-1,steps);
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] list= {1,3,5,6,7,8,12,14,15};
//		System.out.println("linearSearch start: "+Instant.now().toEpochMilli());
//		System.err.println("linearSearch: "+linearSearch(list, 12));
//		System.out.println("linearSearch end: "+Instant.now().toEpochMilli());
//		System.out.println();
//		System.out.println("binarySearch start: "+Instant.now().toEpochMilli());
//		System.err.println("binarySearch: "+binarySearch(list, 12));
//		System.out.println("binarySearch end: "+Instant.now().toEpochMilli());
		int target=12;
		int steps=0;
		System.err.println("binarySearch2: "+binarySearch2(list,target,0,list.length-1,steps));
		steps=0;
		System.err.println("binarySearch2: "+linearSearch(list,target,steps));
		
		
	}
}
