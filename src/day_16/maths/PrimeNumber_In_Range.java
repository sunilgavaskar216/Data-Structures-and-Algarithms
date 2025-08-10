package day_16.maths;

public class PrimeNumber_In_Range {
	/*
	 * Sieve of Eratosthenes algorithm: 
	 * Time Complexity: O(n log log n) 
	 * Space Complexity: O(n) 
	 * Takes an integer n and a boolean array primes[].
	 * Marks all non-prime numbers (composites) as true in the array.
	 * Any index i that remains false is a prime number.
	 * Prints all such prime numbers from 2 to n.
	 */

	public static void main(String[] args) {

		int n = 40;
		boolean[] primes = new boolean[n + 1]; // n+1 because starts from 0

		seive(n, primes);
	}

	private static void seive(int n, boolean[] primes) {

		for (int i = 2; i * i <= n; i++) {

			if (!primes[i]) {
				for (int j = i * 2; j <= n; j = j + i) {
					primes[j] = true;
				}
			}
		}
		for (int i = 2; i <= n; i++) {
			if (!primes[i])
				System.out.print(i + " ");
		}

	}

}
