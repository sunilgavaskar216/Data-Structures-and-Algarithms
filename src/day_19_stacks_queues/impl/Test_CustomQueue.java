package day_19_stacks_queues.impl;

public class Test_CustomQueue {

	public static void main(String[] args) throws Exception {
		CustomQueue q = new CustomQueue(5);
		q.insert(10);
		q.insert(20);
		q.insert(30);

		System.out.println(q);
		// peek
		System.out.println("Top element: " + q.front()); // 30
		System.out.println(q); // [10, 20, 30]

		// pop
		System.out.println("Popped: " + q.remove()); // 30
		System.out.println(q); // [10, 20]
		System.out.println("Top after pop: " + q.front()); // 20
		System.out.println(q); // [10, 20]

		System.out.println("Is stack empty ? " + q.isEmpty()); // false

		// size
		System.out.println("Size of stack: " + q.size()); // 2
	}
}
