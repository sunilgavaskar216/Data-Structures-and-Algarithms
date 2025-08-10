package day_19_stacks_queues.impl;

public class DynamicStack extends CustomStack {

	public DynamicStack() {
//		super(); //implicitly calls parent constructor
	};

	public DynamicStack(int size) {
		this.data = new int[size];
	};

	@Override
	public boolean push(int item) {
		if (this.isFull()) {
			int[] temp = new int[data.length * 2]; // double the size of an array
			for (int i = 0; i < data.length; i++) {
				temp[i] = data[i];
			}
			data = temp;
		}
		return super.push(item); // parent class method
	}
}
