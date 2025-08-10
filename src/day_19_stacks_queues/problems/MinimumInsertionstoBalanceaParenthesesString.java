package day_19_stacks_queues.problems;

public class MinimumInsertionstoBalanceaParenthesesString {
//	1541. Minimum Insertions to Balance a Parentheses String

	public static void main(String[] args) {
//		System.out.println(minInsertions("(())())))")); //balanced
//		System.out.println(minInsertions("())))")); // not balanced
	}

	public int minInsertions(String s) {
		int insertion = 0;
		int i = 0;
		int open = 0;
		char[] c = s.toCharArray();
		while (i < s.length()) {
			char ch = c[i];
			if (ch == '(') {
				open++;
				i++;
			} else { // ch == ')'
				if (i + 1 < s.length() && c[i + 1] == ')') {
					// Found a pair "))"
					if (open > 0) {
						open--;
					} else {
						insertion++; // need to insert one '('
					}
					i += 2;
				} else {
					// Single ')'
					if (open > 0) {
						open--;
						insertion++; // need to insert one ')'
					} else {
						insertion += 2; // insert one '(' and one ')'
					}
					i++;
				}
			}
		}
		insertion += open * 2; // Each unmatched '(' needs two ')'
		return insertion;
	}
}

/*
 * Example 1: Input: s = "(()))" Output: 1 Explanation: The second '(' has two
 * matching '))', but the first '(' has only ')' matching. We need to add one
 * more ')' at the end of the string to be "(())))" which is balanced. Example
 * 2: Input: s = "())" Output: 0 Explanation: The string is already balanced.
 * Example 3: Input: s = "))())(" Output: 3 Explanation: Add '(' to match the
 * first '))', Add '))' to match the last '('.
 */
