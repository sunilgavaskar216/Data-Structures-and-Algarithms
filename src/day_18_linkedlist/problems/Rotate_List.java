package day_18_linkedlist.problems;

public class Rotate_List {
//	61. Rotate List
	
	public static void main(String[] args) {
		ListNode head = ListNode.createList(new int[] {1,2,3,4,5});
		ListNode.printList(head);
		ListNode result = rotateRight(head,2);
		ListNode.printList(result);
	}
	
	public static ListNode rotateRight(ListNode head, int k) {
        // Base case: if list is empty, has only one node, or no rotation needed
        if (head == null || head.next == null || k == 0)
            return head;


        // Step 1: Find the length of the list and get the last node
        int length = 1;
        ListNode last = head;
        while (last.next != null) {
            last = last.next;
            length++;
        }
        // Step 2: Connect the last node to the head to make the list circular
        last.next = head; // e.g., 5 -> 1
        // Step 3: Compute effective rotation (k might be larger than length)
        int rotationCount = k % length;
        // Step 4: Find the new tail (node before new head)
        // Move (length - rotationCount - 1) steps from head
        ListNode current = head;
        for (int i = 1; i < length - rotationCount; i++) {
            current = current.next;
        }
        // Step 5: Break the loop and set the new head
        ListNode newHead = current.next; // next node becomes new head
        current.next = null; // break the circular link
        // Step 6: Return the new head of the rotated list
        return newHead;
    }

}

