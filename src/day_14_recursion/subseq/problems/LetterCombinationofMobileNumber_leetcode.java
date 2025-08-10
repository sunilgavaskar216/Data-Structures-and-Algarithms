package day_14_recursion.subseq.problems;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinationofMobileNumber_leetcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(subSet("", "9"));
	}

	static List<String> subSet(String p, String up) {
		List<String> list = new ArrayList<>();
		if (up.isEmpty()) {
			list.add(p);
			return list;
		}

		int digit = up.charAt(0) - '0';
		int start = (digit - 2) * 3;
		int end = (digit - 1) * 3;
		if (digit == 7 || digit == 9 || digit == 8) {
			if(digit==9) {
				end = end + 2;
			}else {
				end = end + 1;
			}
		}
		if (digit == 8 || digit == 9) {
			start = start + 1;
		}
		for (int i = start; i < end; i++) {

			char c = (char) ('a' + i);
			list.addAll(subSet(p + c, up.substring(1)));
		}
		return list;
	}
}
