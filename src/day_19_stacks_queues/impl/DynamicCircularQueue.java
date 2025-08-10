package day_19_stacks_queues.impl;

public class DynamicCircularQueue extends CustomCircularQueue {
	public DynamicCircularQueue(int i) {
		super(i);
	}
	@Override
	public boolean insert(int item) {
		if (isFull()) {
			int[] temp = new int[size * 2];
			for (int i = 0; i < data.length; i++) {
				int first = (f + i) % data.length; // starts from front
				temp[i] = data[first];
			}
			e = data.length;
			f = 0;
			data = temp;
		}
		return super.insert(item);
	}
}
