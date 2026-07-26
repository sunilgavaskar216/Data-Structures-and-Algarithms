package day_19_stacks_queues.problems;

import java.util.Stack;

public class ImplementQueueUsingStacks {
//	232. Implement Queue using Stacks
	public static void main(String[] args) {
		MyQueue queue = new MyQueue();

		queue.push(10);
		queue.push(20);
		queue.push(30);

		System.out.println("Peek: " + queue.peek()); // Should print 10
		System.out.println("Pop: " + queue.pop()); // Should print 10

		queue.push(40);

		System.out.println("Pop: " + queue.pop()); // Should print 20
		System.out.println("Peek: " + queue.peek()); // Should print 30
		System.out.println("Is empty: " + queue.empty()); // false

		queue.pop(); // 30
		queue.pop(); // 40

		System.out.println("Is empty: " + queue.empty()); // true

	}
}

class MyQueue {
	private final Stack<Integer> stack1;
	private final Stack<Integer> stack2;

	public MyQueue() {
		stack1 = new Stack<Integer>();
		stack2 = new Stack<Integer>();
	}

	// efficient pop and peek
	public void push(int x) {
		while (!stack1.isEmpty()) {
			stack2.push(stack1.pop());
		}
		stack2.push(x);
		while (!stack2.isEmpty()) {
			stack1.push(stack2.pop());
		}
	}

	public int pop() {

		return stack1.pop();
	}

	public int peek() {
		return stack1.peek();
	}

	// efficient push
//    public void push(int x) {
//        stack1.push(x);
//    }
//
//    public int pop() {
//
//        while(!stack1.isEmpty()){
//            stack2.push(stack1.pop());
//        }
//        int poped = stack2.pop();
//         while(!stack2.isEmpty()){
//            stack1.push(stack2.pop());
//        }
//
//        return poped;
//    }
//
//    public int peek() {
//         while(!stack1.isEmpty()){
//            stack2.push(stack1.pop());
//        }
//        int peeked = stack2.peek();
//         while(!stack2.isEmpty()){
//            stack1.push(stack2.pop());
//        }
//
//        return peeked;
//    }
//
	public boolean empty() {
		return stack1.isEmpty();
	}
}

/**
 * Your MyQueue object will be instantiated and called as such: MyQueue obj =
 * new MyQueue(); obj.push(x); int param_2 = obj.pop(); int param_3 =
 * obj.peek(); boolean param_4 = obj.empty();
 */
