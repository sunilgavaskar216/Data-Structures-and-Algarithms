package day_18_linkedlist.problems;

import day_18_linkedlist.LL;

public class ReverseList_Recursion {

	
	public static void main(String[] args) {
		LL l=new LL();
		for(int i=3;i>=1;i--) {
			l.addLast(i);
		}
		l.display();
//		l.reverseList(l.head);
		l.reverseListWithoutHeadTail();
		l.display();
	}
}
