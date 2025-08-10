package day_18_linkedlist.problems;

public class MiddleoftheLinkedList {
//	876. Middle of the Linked List
	
	public static void main(String[] args) {
		ListNode test = new ListNode();
		ListNode list =test.createList(new int[] {1,2,3,4,5});
		ListNode mid = middleNode(list);
		ListNode.printList(mid);
	}
	public static  ListNode middleNode(ListNode head) {
		ListNode fast = head;
		ListNode slow = head;
		do {
			slow=slow.next;
			fast=fast.next.next;
		}while(fast.next!=null);
		slow.next=null;
		return slow;
	}
}

