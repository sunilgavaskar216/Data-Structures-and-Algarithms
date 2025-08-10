package day_14_recursion.skip_character_string;

public class TEST {

	public static void main(String[] args) {
		
//		skipWordString("", "sunil eaten a apple and apples");
//		System.out.println(skipWordString("", "sunil eaten a apple and apples"));
		System.out.println(skipWordStringNew("sunil eaten a apple and apples"));
	}
	
	static String skipWordStringNew(String up) {
		if(up.isBlank()) {
			return "";
		}
		
		if(up.startsWith("apple") && (up.length()==5 || up.charAt(5)==' ')) {
			return skipWordStringNew(up.substring(5));
		}else {
			return up.charAt(0)+ skipWordStringNew(up.substring(1));
		}
	}
	
	static String skipWordString(String p,String up) {
		if(up.isBlank()) {
			return p;
		}
		
		if(up.startsWith("apple") && (up.length()==5 || up.charAt(5)==' ')) {
			return skipWordString(p, up.substring(5));
		}else {
			return skipWordString(p+up.charAt(0), up.substring(1));
		}
	}
	
	
	static void skipWord(String p,String up) {
		if(up.isBlank()) {
			System.out.println(p);
			return;
		}
		
		if(up.startsWith("apple") && (up.length()==5 || up.charAt(5)==' ')) {
			skipWord(p, up.substring(5));
		}else {
			skipWord(p+up.charAt(0), up.substring(1));
		}
	}
}
