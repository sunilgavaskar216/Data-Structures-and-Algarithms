package day_19_stacks_queues.impl;

public class Test_DynamicStack {

	public static void main(String[] args) throws StackException {
		DynamicStack stack = new DynamicStack(2);

		stack.push(10);
		stack.push(20);
		stack.push(30);

		// peek
		System.out.println("Top element: " + stack.peek()); // 30
		System.out.println(stack); // [10, 20, 30]

		// pop
		System.out.println("Popped: " + stack.pop()); // 30
		System.out.println(stack); // [10, 20]
		System.out.println("Top after pop: " + stack.peek()); // 20
		System.out.println(stack); // [10, 20]


		// isEmpty
		System.out.println("Is stack empty ? " + stack.isEmpty()); // false

		// size
		System.out.println("Size of stack: " + stack.size()); // 2

		stack.push(10);
		stack.push(20);
		stack.push(30);

		// peek
		System.out.println("Top element: " + stack.peek()); // 30
		System.out.println(stack); // [10, 20, 30]

		// pop
		System.out.println("Popped: " + stack.pop()); // 30
		System.out.println(stack); // [10, 20]
		System.out.println("Top after pop: " + stack.peek()); // 20
		System.out.println(stack); // [10, 20]

		// search

		// isEmpty
		System.out.println("Is stack empty ? " + stack.isEmpty()); // false

		// size
		System.out.println("Size of stack: " + stack.size()); // 2
	}
}
