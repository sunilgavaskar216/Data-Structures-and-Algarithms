package day_14_recursion.skip_character_string;

public class Skip_The_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.err.println(skipString("apple sunil eaten apple").trim());
//		System.err.println(keepString_1("apple sunil eaten apple").trim());
		System.err.println(keepString_2("apple sunil eaten appleapp").trim());
	}

	static String skipString(String name) {
		if (name.isBlank())
			return "";

		if (name.startsWith("apple")) {
			return skipString(name.substring(5));
		} else {
			return name.charAt(0) + skipString(name.substring(1));
		}
	}
	
	static String keepString_1(String name) {
		if (name.isBlank())
			return "";

		if (name.startsWith("apple")) {
			return name.substring(0, 5)+" "+keepString_1(name.substring(5));
//			start index + (end+1) index
		} else {
			return keepString_1(name.substring(1));
		}
	}
	
	
	// ignore app when it's not start with apple
	static String keepString_2(String name) {
		if (name.isBlank())
			return "";

		if (name.startsWith("app") && !name.startsWith("apple")) {
			return keepString_2(name.substring(3));
//			start index + (end+1) index
		} else {
			return name.charAt(0)+keepString_2(name.substring(1));
		}
	}
}
