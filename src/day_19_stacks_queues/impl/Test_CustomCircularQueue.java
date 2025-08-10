package day_19_stacks_queues.impl;

public class Test_CustomCircularQueue {
	public static void main(String[] args) throws Exception {
//		CustomCircularQueue cq = new DynamicCircularQueue(3);
		DynamicCircularQueue cq = new DynamicCircularQueue(3);
		cq.insert(10);
		cq.insert(20);
		cq.insert(30);

//		cq.insert(10);
//		cq.insert(20);
//		cq.insert(30);

		System.out.println(cq);
		// front
		System.out.println("First element: " + cq.front()); // 30
		System.out.println(cq); // [10, 20, 30]

		// remove
		System.out.println("Removed: " + cq.remove()); // 30
		System.out.println(cq); // [10, 20]
		System.out.println("First after remove: " + cq.front()); // 20
		System.out.println(cq); // [10, 20]
		System.out.println("Is CircularQueue empty ? " + cq.isEmpty()); // false
		System.out.println("Size of CircularQueue: " + cq.size()); // 2
	}
}
