package day_18_linkedlist.problems;

public class RemoveNodesFromLinkedList {
//	2487. Remove Nodes From Linked List

	public static void main(String[] args) {
		ListNode test = new ListNode();

		ListNode list1 = test.createList(new int[] { 5, 2, 13, 3, 8 });
		ListNode list2 = removeNodesNaive(list1);
		ListNode.printList(list2);
	}

	public ListNode removeNodes(ListNode head) {
		if (head == null || head.next == null) {
			return head;
		}
		ListNode reverse = reverse(head);
		int max = Integer.MIN_VALUE;
		ListNode dummy = new ListNode(0); // dummy always stays at the beginning.
		ListNode current = reverse, tail = dummy;
		while (current != null) {
			if (current.val >= max) {
				tail.next = current;
				tail = current;
				max = current.val;
			}
			current = current.next;
		}
		// Disconnect remaining nodes after tail
		tail.next = null;
		return reverse(dummy.next);
	}

	static ListNode reverse(ListNode head) {

		ListNode prev = null;
		ListNode pres = head;
		ListNode next = head.next;
		while (pres != null) {
			pres.next = prev;
			prev = pres;
			pres = next;
			if (next != null) {
				next = next.next;
			}
		}
		return prev;
	}

	public static ListNode removeNodesNaive(ListNode head) {
		ListNode dummy = new ListNode(0); // dummy node before head
		dummy.next = head;

		ListNode current = dummy;

		while (current.next != null) {
			ListNode check = current.next.next; // node to the right of current
			boolean shouldRemove = false;

			// Check if any node to the right is greater
			while (check != null) {
				if (check.val > current.next.val) {
					shouldRemove = true;
					break;
				}
				check = check.next;
			}

			if (shouldRemove) {
				// Remove the current node
				current.next = current.next.next;
			} else {
				current = current.next;
			}
		}
		return dummy.next;
	}

}
