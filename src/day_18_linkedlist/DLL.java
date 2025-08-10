package day_18_linkedlist;

public class DLL {

	Node head;
	Node tail;
	int size;

	public void addFirst(int value) {
		Node node = new Node(value);

		node.next = head;
		if (head != null) {
			head.previous = node;
		}
		head = node;
		if (tail == null) {
			tail = head;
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
	public void displayReverse() {
		Node temp = tail;
		System.out.print("[");
		while (temp != null) {
			System.out.print(temp.previous != null ? temp.value + "," : temp.value);
			temp = temp.previous;
		}
		System.out.println("]");
	}

	public void addLast(int value) {
		if (size == 0) {
			addFirst(value);
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			Node node = new Node(value);
			temp.next = node;
			node.previous = temp;
			tail = node;
			size++;
		}

	}

	public void addAt(int value, int index) {
		if (index == 0) {
			addFirst(value);
		} else if (index == size) {
			addLast(value);
		} else {

			Node temp = head;
			for (int i = 1; i < index; i++) {
				temp = temp.next;
			}
			Node node = new Node(value, temp.next);
			temp.next.previous = node;
			temp.next = node;
			size++;
		}
	}
	
	public int removeLast() {
		tail=tail.previous;
		tail.next=null;
		size--;
		return tail.value;
	}

	private class Node {
		int value;
		Node next;
		Node previous;

		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next) {
			this.value = value;
			this.next = next;
		}
	}
}
