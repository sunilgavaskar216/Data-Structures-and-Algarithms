package day_18_linkedlist;

import day_18_linkedlist.LL.Node;

public class LL {

	public static Node head;
	public static Node tail;
	public int size;

	public class Node {
		public int value;
		public Node next;

		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next) {
			this.value = value;
			this.next = next;
		}
	}

	public void addFirst(int value) {
		Node node = new Node(value);
		node.next = head;
		this.head = node;

		if (this.tail == null) {
			this.tail = node;
		}
		size++;
	}

	public void addLast(int value) {
		if (tail == null) {
			addFirst(value);
			return;
		}
		Node node = new Node(value);
		tail.next = node;
		tail = node;
		if (this.tail == null) {
			this.tail = node;
		}
		size++;
	}

	public void addAt(int value, int index) {

		if (index == 0) {
			addFirst(index);
		} else if (index == size) {
			addLast(index);
		} else {
			Node temp = head; // loop the reference
//     		Node temp = head; Create a new reference variable named temp that points 
//			to the same Node object as head.
			for (int i = 1; i < index; i++) {
				temp = temp.next; // getting that object no changes are doing
			}
			Node node = new Node(value, temp.next);
			temp.next = node;
		}
		size++;
	}

	public void display() {
		Node temp = head;
		System.out.print("[");
		while (temp != null) {
			System.out.print(temp.next != null ? temp.value + "," : temp.value);
			temp = temp.next;
		}
		System.out.println("]");
	}

	public int removeFirst() {
		int value = head.value;
		head = head.next;

		if (head == null) { // when only one element is present
			tail = null;
		}
		size--;
		return value;
	}

	public int removeLast() {
		Node temp = head;
		for (int i = 1; i <= size - 2; i++) { // getting 2nd last element
			temp = temp.next; // every time temp will point to new node
		}
		int value = tail.value;
		temp.next = null;
		tail = temp;
		size--;
		return value;
	}

	public int removeAt(int index) {
		if (index == 0) {
			return removeFirst();
		} else if (index == size - 1) {
			return removeLast();
		} else {
			Node temp = head; // 0th index
			for (int i = 1; i <= index - 1; i++) {
				temp = temp.next; // every time temp will point to new node
			}
			int value = temp.next.value;
			temp.next = temp.next.next;
			size--;
			return value;
		}

	}

	public Node get(int value) {

		Node temp = head;
		while (temp != null) {
			if (temp.value == value) {
				return temp;
			}
			temp = temp.next;
		}

		return null;
	}

// insert using recursion
	public void insertRec(int value, int index) {
		head = insertRec(value, index, head);
	}

	private Node insertRec(int value, int index, Node temp) {
		// temp is the place where node needs to be added and the temp will move next
		if (index == 0) {

			Node node = new Node(value, temp);
			size++;
			return node;
		}
		/*
		 * the previous node is still pointing to the temp node so we have the return
		 * newly created node and make previous node.next is returned node
		 * (temp.next=temp)
		 * 
		 */
		// current node.next
		temp.next = insertRec(value, index - 1, temp.next);// sending next node
		return temp; // current node which is head only
	}

	public void removeDuplicates() {
		Node current = head;
		while (current.next != null) {
			if (current.value == current.next.value) {
				current.next = current.next.next;
				size--;
			} else {
				current = current.next;
			}
		}
		tail = current;
		tail.next = null;
	}

	public void reverseList(Node node) { //1 2 3 4 5
		if(node == tail) {
			head = tail;
			return;
		}
		reverseList(node.next);
		tail.next=node;
		tail=node;
		tail.next=null;
	}
	
	public void reverseListWithoutHeadTail() {
		if(size<2) {
			return;
		}
		
		Node prev = null;
		Node pre  = head;
		Node next = head.next;
		
		while(pre!=null) {
			pre.next=prev;
			prev=pre;
			pre=next;
			if(next!=null) {
				next=next.next;
			}
		}
		head = prev; //when pre is null list is over and prev will become head
	}
}
