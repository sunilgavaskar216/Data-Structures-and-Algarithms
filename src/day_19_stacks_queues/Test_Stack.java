
package day_19_stacks_queues;
import java.util.Stack;

public class Test_Stack {

	
	public static void main(String[] args) {
		
		 Stack<String> stack = new Stack<>();

	        // push
	        stack.push("Java");
	        stack.push("Python");
	        stack.push("C++");

	        // peek
	        System.out.println("Top element: " + stack.peek()); // C++
	        System.out.println(stack);

	        // pop
	        System.out.println("Popped: " + stack.pop()); // C++
	        System.out.println(stack);
	        System.out.println("Top after pop: " + stack.peek()); // Python
	        System.out.println(stack);

	        // search
	        System.out.println("Position of 'Java': " + stack.search("Java")); // 2 (case sensitive)

	        // isEmpty
	        System.out.println("Is stack empty? " + stack.isEmpty()); // false

	        // size
	        System.out.println("Size of stack: " + stack.size()); // 2
	}
}