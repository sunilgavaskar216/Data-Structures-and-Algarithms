package day_14_recursion.subseq.problems;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinationofMobileNumber {

	public static void main(String[] args) {
//		letterCombinationofMobileNumber("", "12");
		System.out.println(letterCombinations("12"));
	}

	static void letterCombinationofMobileNumber(String p, String up) {

		if (up.isBlank()) {
			System.out.println(p);
			return;
		}

//		0 1 2 =>1 (a,b,c)
//		3 4 5 =>2 (d,e,f)
//		6 7 8 =>3 (g,h,i)
//		characters from 0-25 (26)
		int digit = up.charAt(0) - '0'; // to get digit from the string
//inclusive	(digit-1)*3    exclusive(digit*3)   
//		1=> (1-1)*3=0				(1)*3=3
//		2=> (2-1)*3=3				(2)*3=6
//		3=> (3-1)*3=6				(3)*3=9

		for (int i = (digit - 1) * 3; i < digit * 3; i++) {

			char c = (char) ('a' + i); // 97+0=a 97+1=b 97+2=c ....
			letterCombinationofMobileNumber(p + c, up.substring(1));
//			letterCombinationofMobileNumber(p, up.substring(1)); // all letters should be there so
		}

	}

	public static List<String> letterCombinations(String digits) {
		return letterCombinationofMobileNumberList("", digits);
	}

	static List<String> letterCombinationofMobileNumberList(String p, String up) {
		List<String> list = new ArrayList<>();
		if (up.isBlank()) {
			list.add(p);
			return list;
		}

//		0 1 2 =>1 (a,b,c)
//		3 4 5 =>2 (d,e,f)
//		6 7 8 =>3 (g,h,i)
//		characters from 0-25 (26)
		int digit = up.charAt(0) - '0'; // to get digit from the string
//inclusive	(digit-1)*3    exclusive(digit*3)   
//		1=> (1-1)*3=0				(1)*3=3
//		2=> (2-1)*3=3				(2)*3=6
//		3=> (3-1)*3=6				(3)*3=9

		for (int i = (digit - 1) * 3; i < digit * 3; i++) {

			char c = (char) ('a' + i); // 97+0=a 97+1=b 97+2=c ....
			list.addAll(letterCombinationofMobileNumberList(p + c, up.substring(1)));
//			letterCombinationofMobileNumber(p, up.substring(1)); // all letters should be there so
		}

		return list;

	}

}
