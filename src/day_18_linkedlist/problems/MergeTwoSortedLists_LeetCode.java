package day_18_linkedlist.problems;


public class MergeTwoSortedLists_LeetCode {
//	21. Merge Two Sorted Lists
	public static void main(String[] args) {
		ListNode test = new ListNode();
		ListNode list1 = test.createList(new int[] { 1, 5, 4 });
		ListNode list2 = test.createList(new int[] { 2, 3, 7 });
		ListNode list3 =mergeTwoLists(list1, list2);
		ListNode.printList(list3);
	}

	public static  ListNode mergeTwoLists(ListNode list1, ListNode list2) {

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

	// Helper to print linked list
	

	

}

