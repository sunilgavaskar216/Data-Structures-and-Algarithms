package day_18_linkedlist.problems;

import day_18_linkedlist.LL;
import day_18_linkedlist.LL.Node;

public class MergeTwoSortedLists {
//21	Merge Two Sorted Lists
	
	public static void main(String[] args) {
		LL l1=new LL();
		int[] arr= {1,2,3};
		for(int i=0;i<arr.length;i++) {
			l1.addLast(arr[i]);
		}
		l1.display();
		LL l2=new LL();
		int[] arr2= {4,5,6};
//		int[] arr= {1,1,2,3,3};
		for(int i=0;i<arr.length;i++) {
			l2.addLast(arr2[i]);
		}
		l2.display();
		
		LL l3 =  mergeTwoLists(l1, l2);
		l3.display();
		
	}
	
	public static LL mergeTwoLists(LL list1, LL list2) {
		Node f = LL.head;
		Node s = LL.head;
		LL ans = new LL();
		
		while(f!=null && s!=null) {
			if(f.value<s.value) {
				ans.addLast(f.value);
				f=f.next;
			}else {
				ans.addLast(s.value);
				s=s.next;
			}
		}
		
		while(f!=null) {
			ans.addLast(f.value);
			f=f.next;
		}
		while(s!=null) {
			ans.addLast(s.value);
			s=s.next;
		}
		return ans;
	}
}

