package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.List;

public class TEST_1 {
	public static void main(String[] args) {

//		subset1("","abc");
//		considerAssciiValue("","abc");
//		List<List<Integer>> list = dupplicateArray(new int[] { 1, 2, 2 });
//		for (List<Integer> num : list) {
//			System.out.println(num);
//		}
//		permutaions("","abc");
//		System.out.println(permutaionsCount("", "abc"));
		System.out.println(permutaionsCount_1("", "abc",1)-1);
	}

	static int permutaionsCount_1(String p, String up,int count) {

		if (up.isBlank()) {
//			System.out.println(p);
			return count+1;
		}
		char c = up.charAt(0);
		for (int i = 0; i <= p.length(); i++) { // numb of calls depended on length of processed value
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

			count = permutaionsCount_1(f + c + s, up.substring(1),count);
		}
		return count;
	}
	
	static int permutaionsCount(String p, String up) {

		if (up.isBlank()) {
//			System.out.println(p);
			return 1;
		}
		int count = 0;
		char c = up.charAt(0);
		for (int i = 0; i <= p.length(); i++) { // numb of calls depended on length of processed value
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

			count = count + permutaionsCount(f + c + s, up.substring(1));
		}
		return count;
	}

	static void permutaions(String p, String up) {

		if (up.isBlank()) {
			System.out.println(p);
			return;
		}

		char c = up.charAt(0);
		for (int i = 0; i <= p.length(); i++) { // numb of calls depended on length of processed value
			String f = p.substring(0, i);
			String s = p.substring(i, p.length());

			permutaions(f + c + s, up.substring(1));

		}
	}

	static List<List<Integer>> dupplicateArray(int[] arr) {
		List<List<Integer>> list = new ArrayList<>();

		list.add(new ArrayList<>());

		int start = 0;
		int end = 0;
		for (int i = 0; i < arr.length; i++) {
			start = 0;

			if (i > 0 && arr[i] == arr[i - 1]) { // when it is duplicated
				/*
				 * [] [1] =>1 [2] >=2 [1,2]
				 * 
				 * [2] =>2 //duplicate [] and [1] is visiting again [1,2] //duplicate [2,2]
				 * [1,2,2]
				 */
				start = end; /// last index+1
			}
			end = list.size();
			for (int j = start; j < end; j++) {
				List<Integer> inner = new ArrayList<>(list.get(j));
				inner.add(arr[i]);
				list.add(inner);
			}
		}
		return list;
	}

	static void considerAssciiValue(String p, String up) {

		if (up.isBlank()) {
			System.out.println(p);
			return;
		}

		considerAssciiValue(p + up.charAt(0), up.substring(1));

		considerAssciiValue(p, up.substring(1));
		considerAssciiValue(p + ((int) up.charAt(0)), up.substring(1));

	}

	static void subset1(String p, String up) {
		if (up.isEmpty()) {

			System.out.println(p);
			return;
		}
		subset1(p + up.charAt(0), up.substring(1));
		subset1(p, up.substring(1));
	}
}
