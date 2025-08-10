package day_19_stacks_queues.impl;

public class CustomCircularQueue {
	protected int data[];
	protected static final int DEFAULT_SIZE = 10;
	protected static int e = 0;
	protected static int f = 0;
	protected int size = 0;

	public CustomCircularQueue() {
		this.data = new int[DEFAULT_SIZE];
	}

	public CustomCircularQueue(int size) {
		this.data = new int[size];
	}

	public boolean insert(int item) {
		if (isFull()) {
			return false;
		}
		data[e++] = item;
		e = e % data.length;// circular queue
		size++;
		return true;
	}

	public int remove() throws Exception {
		if (isEmpty()) {
			throw new Exception("Cannot remove from empty QUEUE !!");
		}
		int item = data[f++];
		f = f % data.length;
		size--;
		return item;
	}

	public int front() throws Exception {
		if (isEmpty()) {
			throw new Exception("Cannot get ele from empty QUEUE !!");
		}
		return data[f];
	}

	public boolean isFull() {
		return size == data.length;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public int size() {
		return size;
	}

	@Override
	public String toString() {
		if (isEmpty())
			return "[]";
		StringBuilder str = new StringBuilder();
		int i = f;
		do {
			str.append(data[i]);
			i++;
			i = i % data.length;
			if (i != e) {
				str.append(",");
			}

		} while (i != e);

		return "[" + str + "]";
	}
}
