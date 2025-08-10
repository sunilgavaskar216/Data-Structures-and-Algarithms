package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.List;

public class AsciiValue {

	public static void main(String[] args) {
//		subSequenceOfAsciiReturn("", "abc");
		System.out.println(subSequenceOfAsciiReturn("", "abc"));
	}

	static void subSequenceOfAscii(String p,String up) {
		if(up.isEmpty()) {
			System.out.println(p);
			return;
		}
		char c = up.charAt(0);
		subSequenceOfAscii(p+c, up.substring(1));
		subSequenceOfAscii(p, up.substring(1));
		subSequenceOfAscii(p+(c+0), up.substring(1)); //ASCII value
		
	}
	
	static List<String> subSequenceOfAsciiReturn(String p,String up) {
		if(up.isEmpty()) {
			List<String> list = new ArrayList<>();
			list.add(p);
			return list;
		}
		char c = up.charAt(0);
		List<String> list1 = subSequenceOfAsciiReturn(p+c, up.substring(1));
		List<String> list2 = subSequenceOfAsciiReturn(p, up.substring(1));
		List<String> list3 = subSequenceOfAsciiReturn(p+(c+0), up.substring(1)); //ASCII value
		
		list1.addAll(list2);
		list1.addAll(list3);
		
		return list1;
	}
}
