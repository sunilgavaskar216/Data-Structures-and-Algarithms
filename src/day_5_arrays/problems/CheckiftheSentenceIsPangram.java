package day_5_arrays.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CheckiftheSentenceIsPangram {
//	1832. Check if the Sentence Is Pangram
	public static void main(String[] args) {

//		int sum = 0;
//
//		for (int i = 97; i <= 122; i++) {
//			sum = sum + i;
//		}
//		System.out.println(sum);
		String sentence = "thequickbrownfoxjumpsoverthelazydog";
		System.out.println(checkIfPangram(sentence));
	}

	public static boolean checkIfPangram(String sentence) {
		if (sentence.length() < 26) {
			return false;
		}
		for (char i = 'a'; i <= 'z'; i++) {
			System.out.println(sentence.indexOf(i));
			if (sentence.indexOf(i) < 0) {
				return false;
			}
		}
		return true;

	}

	public static boolean checkIfPangram_2(String sentence) {
		boolean[] seen = new boolean[26];
		int count = 0;
		for (char c : sentence.toCharArray()) {
			int index = c - 'a'; // gives the index value
			if (index >= 0 && index < 26 && !seen[index]) {
				seen[index] = true;
				count++;
				if (count == 26)
					return true;
			}
		}

		return count == 26;
	}

	public static boolean checkIfPangram_3(String sentence) {
		Set<Character> set = new HashSet<>();
		for (Character c : sentence.toLowerCase().toCharArray()) {
			set.add(c);
		}
		System.err.println(set.size());
		return set.size() == 26;
	}
}
