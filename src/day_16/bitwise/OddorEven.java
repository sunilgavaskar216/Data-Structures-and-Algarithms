package day_16.bitwise;

public class OddorEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isOdd(6));
	}

	public static boolean isOdd(int n) {
		System.out.println((n&1));
		return (n&1)==1;
	}
}
//✅ Example 1: n = 6
//Binary of 6: 0110
//Binary of 1: 0001
//
//markdown
//Copy
//Edit
//  0110
//& 0001
//-------
//  0000  → result is 0 (even)