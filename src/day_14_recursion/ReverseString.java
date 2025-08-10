package day_14_recursion;

import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {

//		Input: s = ["h","e","l","l","o"]
//				Output: ["o","l","l","e","h"]
		char[] arr = new char[] { 'h', 'e', 'l', 'l', 'o' };
//		reverseString(arr);
		reverseStringRecursion(arr,0,arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
	
	public static void reverseStringRecursion(char[] s,int start,int end) {
		if(start>end) {
			return;
		}
		char temp = s[start];
		s[start] = s[end];
		s[end] = temp;
		reverseStringRecursion(s,start+1,end-1);
	}

	public static void reverseString(char[] s) {

		int l = 0, r = s.length - 1;

		while (l < r) {
			char temp = s[l];
			s[l] = s[r];
			s[r] = temp;
			l++;
			r--;
		}

		System.out.println(Arrays.toString(s));
	}
}
