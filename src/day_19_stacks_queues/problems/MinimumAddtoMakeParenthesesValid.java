package day_19_stacks_queues.problems;

import java.util.Stack;

public class MinimumAddtoMakeParenthesesValid {
//	921. Minimum Add to Make Parentheses Valid

	public static void main(String[] args) {
		System.out.println(minAddToMakeValid("()))(("));
	}

	public static int minAddToMakeValid(String s) {

		int open = 0;
		int close = 0;
		for (char c : s.toCharArray()) {
			if (c == '(')
				open++;
			else {
				if (open > 0)
					open--;
				else
					close++;
			}
		}
		return open + close;
//		Stack<Character> stack = new Stack<>();
//		for (char c : s.toCharArray()) {
//			if (!stack.isEmpty() && (
//					((c == '}' && stack.peek() == '{') || (c == '{' && stack.peek() == '}'))
//				||  ((c == ']' && stack.peek() == '[') || (c == '[' && stack.peek() == ']'))
//				||  ((c == ')' && stack.peek() == '(') || (c == '(' && stack.peek() == ')'))
//				
//				)) {
//				stack.pop();
//			} else {
//				stack.push(c);
//			}
//		}
//		return stack.size();
	}
}
