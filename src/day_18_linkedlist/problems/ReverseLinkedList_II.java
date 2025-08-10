package day_18_linkedlist.problems;


public class ReverseLinkedList_II {
//	92. Reverse Linked List II

	public static void main(String[] args) {
		ReverseLinkedList_II test = new ReverseLinkedList_II();
//		ListNode list1 = test.createList(new int[] { 1,2,3,4,5 });
		ListNode list1 = test.createList(new int[] { 1,2,3,4});
		reverseBetween(list1, 2,3);
//		reverseBetween(list1, 3, 5);
		printList(list1);
	}

	public static ListNode reverseBetween(ListNode head, int left, int right) {
		if (head == null || left == right) {
			return head;
		}
//		 skip the first left-1 elements if starts from 0
		ListNode present = head;
		ListNode prev = null;
		for (int i = 0; present != null && i < left - 1; i++) {
			prev = present;
			present = present.next;
		}
		ListNode last = prev;
		ListNode newEnd = present; /// where the reversal starts
//		reverse between left and right 1 2 3 4 5 
		ListNode next = present.next;
		for(int i=0;present!=null && i<=right-left;i++) {
			present.next=prev;
			prev=present;
			present=next;
			if(next!=null) {
				next=next.next;
			}
			
		}
		if(last != null) { //means the list not starts from 1
			last.next=prev;
		}else {
			head=prev;
		}
		newEnd.next=present;
		return head;

	}
	public  ListNode createList(int[] values) {
		if (values.length == 0)
			return null;

		ListNode head = new ListNode(values[0]);
		ListNode current = head;

		for (int i = 1; i < values.length; i++) {
			current.next = new ListNode(values[i]);
			current = current.next;
		}

		return head;
	}
	public static void printList(ListNode head) {
		while (head != null) {
			System.out.print(head.val + (head.next != null ? " -> " : ""));
			head = head.next;
		}
		System.out.println();
	}
	
}
