package day_18_linkedlist.problems;

public class HappyNumber {
//	202. Happy Number
	public static void main(String[] args) {
		System.err.println(isHappy(19)); // true
		System.err.println(isHappy(12)); // false
		System.err.println(isHappy(5));
		System.err.println(isHappy(7));
	}

	public static boolean isHappy(int num) {
		
		int fast = num;
		int slow = num;
		do {
			slow = findSquare(slow);
			fast = findSquare(fast);
			System.out.print(slow+" "+fast);
			fast = findSquare(fast);
			System.out.print(" "+fast);
			System.out.println();
		}while(slow != fast);
		return slow == 1;
	}

	static int findSquare(int num) {
		int sum = 0;
		while(num>0) {
			int rem = num%10;
			sum+=rem*rem;
			num/=10;
		}
		return sum;
	}
	public static boolean isHappy2(int num) {
		int sum = 0;
		while (num != 0 && num > 9) {
			while (num != 0) {
				int r = num % 10;
				sum = (int) (sum + Math.pow(r, 2));
				num = num / 10;
			}
			num = sum;
			sum = 0;
		}
		return num == 1;
	}
}
