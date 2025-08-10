package Queue;

public class Queue {

	private int[] arr;
	private int front = 0;
	private int rear = -1;
	private int size = 0;

	Queue() {
		this.arr = new int[4];
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public boolean isFull() {
		return size == arr.length;
	}

	public void enqueue(int data) {
		if (!isFull()) {
			rear = (rear + 1) % arr.length;
			arr[rear] = data;
			size++;
		} else {
			throw new RuntimeException("Queue is full");
		}
	}

	public int dequeue() {
		if (!isEmpty()) {
			int data = arr[front];
			System.out.println("Before: "+front);
			front = (front + 1) % arr.length;
			System.out.println(front);
			size--;
			return data;
		} else {
			throw new RuntimeException();
		}
	}
}
