package day_19_stacks_queues.impl;

public class Test_CustomStack {

	public static void main(String[] args) throws StackException {
//		CustomStack stack = new CustomStack();
//		CustomStack stack = new DynamicStack(2);
		CustomStack stack = new CustomStack(2);
		// push
		stack.push(10);
		stack.push(20);
		stack.push(30);
//		stack.push(40);
//		stack.push(50);
//		stack.push(60);

		System.out.println("Top element: " + stack.peek()); // 30
		System.out.println(stack); // [10, 20, 30]

		System.out.println("Popped: " + stack.pop()); // 30
		System.out.println(stack); // [10, 20]
		System.out.println("Top after pop: " + stack.peek()); // 20
		System.out.println(stack); // [10, 20]

		System.out.println("Is stack empty ? " + stack.isEmpty()); // false

		System.out.println("Size of stack: " + stack.size()); // 2
	}
}
