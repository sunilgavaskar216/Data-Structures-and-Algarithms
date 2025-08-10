package day_18_linkedlist;

public class DLL_2 {
	Node head;
	int size;

	public void addFirst(int value) {
		Node node = new Node(value);

		node.next = head;
		if (head != null) {
			head.previous = node;
		}
		head = node;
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
		if (size == 1) {
			System.out.println("[" + head.value + "]");
		} else {
			Node temp = head;
			Node last = null;
			while (temp.next != null) {
				temp = temp.next;
			}
			System.out.print("[");
			while (temp != null) {
				System.out.print(temp.previous != null ? temp.value + "," : temp.value);
				temp = temp.previous;
			}
			System.out.println("]");
		}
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
			size++;
		}

	}

	public void addAfter(int afterValue,int value) {
		Node temp = find(afterValue);
		if(temp == null ) {
			return;
		}else {
			Node node = new Node(value);
			node.next=temp.next;
			if(temp.next !=null) {
				temp.next.previous=node;
			}
			temp.next=node;
			node.previous=temp;
		}
	}
	public Node find(int value) {
		if(head == null) {
			return null;
		}else if (head.value == value) {
			return head;
		} else {
			Node temp = head;
			while (temp != null) {
				if (temp.value == value) {
					size++;
					return temp;
				}
				temp = temp.next;
			}
			return null;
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
		if (size == 1) {
			return removeFirst();
		} else {
			Node temp = head;

			while (temp.next != null) {
				temp = temp.next;
			}
			int value = temp.value;
			temp.previous.next = null;
			size--;
			return value;
		}

	}

	public int removeFirst() {
		int value = head.value;
		head.next.previous = null;
		head = head.next;

		size--;
		return value;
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
