package day_19_stacks_queues.impl;

public class CustomStack {
	protected int data[];
	private static final int DEFAULT_SIZE = 10;
	public static int ptr = -1;

	public CustomStack() {
		this.data = new int[DEFAULT_SIZE];
	}

	public CustomStack(int size) {
		this.data = new int[size];
	}

	public boolean push(int item) {
		if (isFull()) {
			System.err.println("Stack is full !!");
			return false;
		}
//		ptr++;
		this.data[++ptr] = item;
		return true;
	}

	public int pop() throws StackException {
		if (isEmpty()) {
			throw new StackException("Cannot pop from empty stack!!");
		}
		return data[ptr--];
	}

	public int peek() throws StackException {
		if (isEmpty()) {
			throw new StackException("Cannot peek from empty stack!!");
		}
		return data[ptr];
	}

	public boolean isFull() {
		return ptr >= data.length - 1;
	}

	public boolean isEmpty() {
		return ptr == -1;
	}

	public int size() {
		return ptr < 0 ? 0 : ptr + 1;
	}

	@Override
	public String toString() {
		if (isEmpty())
			return "[]";
		StringBuilder str = new StringBuilder();
		for (int i = 0; i <= ptr; i++) {
			boolean nextPresent = i + 1 <= ptr ? true : false;
			str.append(nextPresent ? data[i] + "," : data[i]);
		}
		return "[" + str + "]";
	}
}
