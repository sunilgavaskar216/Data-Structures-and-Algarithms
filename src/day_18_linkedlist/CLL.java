package day_18_linkedlist;

public class CLL {

	private Node head;
	private Node tail;
	int size;

	CLL() {
		this.head = null;

	}

	public void addFirst(int value) {

		Node node = new Node(value);
		if (head == null) {
			head = node;
			tail = node;
		} else {
			node.next = head;
			head = node;
			tail.next = node;
		}
	}

	public void display() {
		if (head == null) {
			System.out.println("[]");
			return;
		}
		Node temp = head;
		System.out.print("[");
		do {
			System.out.print(temp.next != head ? temp.value + "," : temp.value);
			temp = temp.next;
		} while (temp != head);
		System.out.println("]");
	}

	public void delete(int value) {
		if (head == null) {
			return;
		}
		if (head.value == value) {
			head = head.next;
			tail.next = head;
			return;
		}
		Node temp=head;
		do {
			Node n=temp.next;
			if(n.value == value) {
				temp.next=n.next;
				return;
			}
		}while(temp !=head);
	}

	class Node {
		int value;
		Node next;

		Node(int value) {
			this.value = value;
		}
	}
}
