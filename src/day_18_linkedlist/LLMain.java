package day_18_linkedlist;

import day_18_linkedlist.LL.Node;

public class LLMain {

	
	public static void main(String[] args) {
		LL l=new LL();
//		l.addFirst(10);
//		l.addFirst(20);
//		l.addLast(70);
//		l.addAt(100, 2); //2 index value
//		l.display();
//		l.removeFirst();
//		l.removeLast();  //O(n)
//		System.out.println(l.removeAt(2));;
//		l.display();
//		l.removeFirst();
//		l.display();
//		Node node = l.get(100);
//		System.out.println(node);
		
//		recursion
		l.addLast(1);
		l.addLast(4);
		l.addLast(7);
		l.addLast(8);
		l.display();
		l.insertRec(9, 3);
		l.display();
	}
}
