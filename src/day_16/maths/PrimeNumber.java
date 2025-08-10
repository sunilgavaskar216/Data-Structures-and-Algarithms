package day_16.maths;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 20;
		for (int i = 1; i <= n; i++) {
			System.out.println(i + " is " + isPrime(i));
		}
	}

	public static boolean isPrime(int n) {

		if (n <= 1)
			return false;

//		for(int i=2;i<=Math.sqrt(n);i++) {
//			if(n%i==0) return false;
//		}

		int num = 2;
		while (num * num <= n) {
			if (n % num == 0) {
				return false;
			}
			num++;
		}
		return true;
	}
}
