package day_14_recursion.subseq.problems;

public class TEST_1 {

	public static void main(String[] args) {
//		letterCombinationNumber("", "12");
//		System.out.println(letterCombinationNumberCount("", "12"));
		numberOfDice("",4);
	}
	
	static void numberOfDice(String p,int up) {
		if(up==0) {
			System.out.println(p);
			return;
		}
		
		for(int i=1;i<=up;i++) {
			
			numberOfDice(p+i, up-i);
		}
	}
	static int letterCombinationNumberCount(String p,String up) {
		if(up.isBlank()) {
			return 1;
		}
		int count=0;
		int digit=up.charAt(0)-'0';
		for(int i=(digit-1)*3;i<digit*3;i++) {
			
			char c = (char)('a'+i);
			count = count+letterCombinationNumberCount(p+c, up.substring(1));
		}
		return count;
	}
	
	static void letterCombinationNumber(String p,String up) {
		if(up.isBlank()) {
			System.out.println(p);
			return;
		}
		
		int digit=up.charAt(0)-'0';
		for(int i=(digit-1)*3;i<digit*3;i++) {
			
			char c = (char)('a'+i);
			letterCombinationNumber(p+c, up.substring(1));
		}
	}
}
