package day_18_linkedlist.problems;

public class SortList {
//	148. Sort List
	public static void main(String[] args) {
		SortList m = new SortList();
		ListNode head = createList(new int[] { 4, 2, 1, 3 });
//		ListNode head = createList(new int[] {2, 1});
//		ListNode result = m.sortList(head);
//		bubbleSort(head);
		bubbleSortRec(head, null);
		printList(head);
	}

	static void bubbleSortRec(ListNode head, ListNode end) {

		if (head == null || head.next == null || head == end) {
			return;
		}
		ListNode current = head;
		while (current.next != end) {

			if (current.val > current.next.val) { 
				// every time the highest value will goes to the last place
				int value = current.val;
				current.val = current.next.val;
				current.next.val = value;
			}
			current = current.next;
		}
		bubbleSortRec(head, current);
	}

	public static void bubbleSort(ListNode head) {

		ListNode end = null;
		boolean sorted = false;
		do {
			sorted = false;
			ListNode current = head;
			while (current.next != end) {
				if (current.val == 3 && current.next.val == 4) {
					System.out.println(current.val + " " + current.next.val + " " + end);
				}
				if (current.val > current.next.val) {
					int value = current.val;
					current.val = current.next.val;
					current.next.val = value;
					sorted = true;
				}
				current = current.next;
			}
			end = current;
		} while (sorted);
	}

	public ListNode sortList(ListNode head) {
		if (head == null || head.next == null) {
			return head;
		}
		ListNode mid = getMidAndSplit(head);
		ListNode left = sortList(head);
		ListNode right = sortList(mid);
		return mergeSort(left, right);
	}

	public ListNode mergeSort(ListNode list1, ListNode list2) {
		ListNode dummyHead = new ListNode();
		ListNode tail = dummyHead; // always points to last node
		while (list1 != null && list2 != null) {
			if (list1.val < list2.val) {
				tail.next = list1;
				list1 = list1.next;
				tail = tail.next;
			} else {
				tail.next = list2;
				list2 = list2.next;
				tail = tail.next;
			}
		}
		tail.next = (list1 != null) ? list1 : list2;
		return dummyHead.next;
	}

	// Finds middle node and splits the list into two halves
	private ListNode getMidAndSplit(ListNode head) {
		ListNode prev = null;
		ListNode slow = head;
		ListNode fast = head;
		// Standard fast-slow pointer technique
		while (fast != null && fast.next != null) {
			prev = slow;
			slow = slow.next;
			fast = fast.next.next;
		}
		// Disconnect the first half from the second half 1 2 3 4 5 6
		if (prev != null) {
			prev.next = null;
		}
		slow.next = null;
		return slow; // 'slow' is the start of second half
	}

	// Helper method to create list
	public static ListNode createList(int[] values) {
		if (values.length == 0)
			return null;
		ListNode head = new ListNode(values[0]);
		ListNode curr = head;
		for (int i = 1; i < values.length; i++) {
			curr.next = new ListNode(values[i]);
			curr = curr.next;
		}
		return head;
	}

	// Helper method to print list
	public static void printList(ListNode head) {
		ListNode curr = head;
		System.out.print("[");
		while (curr != null) {
			System.out.print(curr.val);
			if (curr.next != null)
				System.out.print(", ");
			curr = curr.next;
		}
		System.out.println("]");
	}
}


