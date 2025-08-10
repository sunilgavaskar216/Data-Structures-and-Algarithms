package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.List;

public class Permutaions {

	public static void main(String[] args) {

		String p="";
		String up="abc";
		permutaions(p, up);
//		System.out.println(permutaionsList(p, up));
//		System.out.println(permutaionsCount(p, up));
//		number of permutations == numb! e.x 5!=120
	}

	static void permutaions(String p, String up) {
		if (up.isEmpty()) {
			System.out.println(p);
			return;
		}

		char c = up.charAt(0);
		for (int i = 0; i <= p.length(); i++) {
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

//			permutaions(f + c + s, up.substring(1)); //cba
			permutaions(s + c + f, up.substring(1)); // abc
		}

	}

	static List<String> permutaionsList(String p, String up) {
		if (up.isEmpty()) {
			List<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}
		List<String> list = new ArrayList<>();
		char c = up.charAt(0);
		for (int i = 0; i <= p.length(); i++) {
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

			list.addAll(permutaionsList(s + c + f, up.substring(1)));
		}
		return list;
	}

	static int permutaionsCount(String p, String up) {
		if (up.isEmpty()) {
			return 1;
		}
		List<String> list = new ArrayList<>();
		char c = up.charAt(0);
		int count = 0;
		for (int i = 0; i <= p.length(); i++) {
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

			count = count + permutaionsCount(s + c + f, up.substring(1));
		}
		return count;
	}
}
