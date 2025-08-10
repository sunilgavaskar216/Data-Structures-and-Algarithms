package day_18_linkedlist.problems;

public class PalindromeLinkedList {
//	234. Palindrome Linked List

	public static void main(String[] args) {
//		ListNode head = ListNode.createList(new int[] {2,3,4,5,6,7});
		ListNode head = ListNode.createList(new int[] {1,2,2,1});
		System.out.println(isPalindrome(head));
//		ListNode mid = findMid(head);
//		ListNode.printList(mid);
//		ListNode reverse = reverse(mid);
//		ListNode.printList(reverse);
		
	}

	public static boolean isPalindrome(ListNode head) {
		ListNode mid = findMid(head);
		ListNode reverse = reverse(mid);
		while(head!=null && reverse!=null) {
			if(head.val!=head.val) {
				return false;
			}
			head=head.next;
			reverse=reverse.next;
		}
		return true;
	}
	static ListNode reverse(ListNode head) {
		ListNode prev=null;
		ListNode pres=head;
		ListNode next=head.next;
		while(pres!=null) {
			pres.next=prev;
			prev=pres;
			pres=next;
			if(next!=null) {
				next=next.next;
			}
		}
		return prev;
	}
	static ListNode findMid(ListNode head) {
		ListNode fast=head;
		ListNode slow=head;
		ListNode prev=null;
		while(fast!=null && fast.next!=null) {
			prev=slow;
			slow=slow.next;
			fast=fast.next.next;
		}
		prev.next=null;
		return slow;
	}
}
