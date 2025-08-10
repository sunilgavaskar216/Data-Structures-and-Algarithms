package day_14_recursion.skip_character_string;

public class Skip_The_Character {

	public static void main(String[] args) {

//		System.out.println(skipCharacter_1("kumar", 0));
//		skipCharacter_2("kumar", "");
//		System.err.println(skipCharacter_3("kumar", ""));
//		System.err.println(skipCharacter_4("kumar"));
		
	}

	static String skipCharacter_4(String result) {
		if (result.isEmpty()) {
			return "";
		}
		char c = result.charAt(0);
		if (c == 'a') {
			return skipCharacter_4(result.substring(1));
		} else {
			return c + skipCharacter_4(result.substring(1));
		}
	}
	
	static String skipCharacter_3(String origional, String result) {
		if (origional.isEmpty()) {
			return result;
		}
		char c = origional.charAt(0);
		if (c == 'a') {
			return skipCharacter_3(origional.substring(1), result);
		} else {
			return skipCharacter_3(origional.substring(1), result + c);
		}
	}
	static void skipCharacter_2(String origional, String result) {
		if (origional.isEmpty()) {
			System.out.println(result);
			return;
		}
		char c = origional.charAt(0);
		if (c == 'a') {
			skipCharacter_2(origional.substring(1), result);
		} else {
			skipCharacter_2(origional.substring(1), result + c);
		}
	}

	static String skipCharacter_1(String name, int i) {
		String result = "";
		if (i == name.length()) {
			return result;
		}
		if (name.charAt(i) != 'a') {
//			result = name.charAt(i) + result; //fine
			result =result +name.charAt(i) ; //fine
		}
		result = result + skipCharacter_1(name, ++i);

		return result;
	}

}
