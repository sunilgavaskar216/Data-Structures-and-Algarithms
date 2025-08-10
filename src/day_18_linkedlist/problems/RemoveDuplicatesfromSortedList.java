package day_18_linkedlist.problems;

import day_18_linkedlist.LL;

public class RemoveDuplicatesfromSortedList {
//	83. Remove Duplicates from Sorted List
	
	
	public static void main(String[] args) {
		LL ll=new LL();
		int[] arr= {1,1,1};
//		int[] arr= {1,1,2,3,3};
		for(int i=0;i<arr.length;i++) {
			ll.addLast(arr[i]);
		}
		ll.display();
		ll.removeDuplicates();
		ll.display();
	}
}

