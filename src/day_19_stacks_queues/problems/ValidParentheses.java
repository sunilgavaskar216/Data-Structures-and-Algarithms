package day_19_stacks_queues.problems;

import java.util.Stack;

public class ValidParentheses {
//	20. Valid Parentheses

	public static void main(String[] args) {
		System.out.println(isValid("()[]"));
	}

	public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            System.out.println((int) c);
            if (c == '{' || c == '[' || c == '(') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                if (c == '}' && stack.pop() != '{') {
                    return false;
                }
                if (c == ']' && stack.pop() != '[') {
                    return false;
                }
                if (c == ')' && stack.pop() != '(') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
//	public static boolean isValid(String s) {
//		Stack<Character> stack = new Stack<>();
//		for (char c : s.toCharArray()) {
//			System.out.println((int) c);
//			if (c == '{' || c == '[' || c == '(') {
//				stack.push(c);
//			} else {
//				if (stack.isEmpty()) {
//					return false;
//				} 
//				if (c == '}' && stack.peek() == '{') {
//					stack.pop();
//				} else if (c == ']' && stack.peek() == '[') {
//					stack.pop();
//				} else if (c == ')' && stack.peek() == '(') {
//					stack.pop();
//				} else {
//					return false;
//				}
//			}
//		}
//		return stack.isEmpty();
//	}
}
