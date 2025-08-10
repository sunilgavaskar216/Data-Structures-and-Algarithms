package day_19_stacks_queues.impl;

public class CustomQueue {
	protected int data[];
	private static final int DEFAULT_SIZE = 10;
	public static int end = 0;

	public CustomQueue() {
		this.data = new int[DEFAULT_SIZE];
	}

	public CustomQueue(int size) {
		this.data = new int[size];
	}

	public boolean insert(int item) {
		if (isFull()) {
			return false;
		}
		data[end++] = item;
		return true;
	}

	public int remove() throws Exception {
		if (isEmpty()) {
			throw new Exception("Cannot remove from empty QUEUE !!");
		}
		int item = data[0];
//		shift the elements to the left
		for (int i = 1; i < end; i++) {
			data[i - 1] = data[i];
		}
		end--;
		return item;
	}

	public int front() throws Exception {
		if (isEmpty()) {
			throw new Exception("Cannot get ele from empty QUEUE !!");
		}
		return data[0];
	}

	public boolean isFull() {
		return end == data.length;
	}

	public boolean isEmpty() {
		return end == 0;
	}

	public int size() {
		return end == 0 ? 0 : end;
	}

	@Override
	public String toString() {
		if (isEmpty())
			return "[]";

		StringBuilder str = new StringBuilder();
		for (int i = 0; i < end; i++) {
			boolean nextPresent = i + 1 < end ? true : false;
			str.append(nextPresent ? data[i] + "," : data[i]);
		}
		return "[" + str + "]";
	}
}
