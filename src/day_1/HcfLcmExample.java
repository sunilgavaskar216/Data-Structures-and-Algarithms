package day_1;

public class HcfLcmExample {

	public static void main(String[] args) {
		int a = 12;
		int b = 18;
		int hcfORgcd = findHcf(a, b);
		int findLcm = findLcm(a, b);
		System.err.println("hcfORgcd " + hcfORgcd);
		System.err.println("findLcm " + findLcm);

	}

	public static int findLcm(int a, int b) {
		return (a * b) / findHcf(a, b);
	}

	private static int findHcf(int a, int b) {

		while (b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}

	/*
	 * ### 1. Core Concepts
	 * 
	 * #### **HCF (Highest Common Factor)** **Also known as:** GCD (Greatest Common
	 * Divisor). **What it is:** The largest positive integer that divides two or
	 * more integers without leaving a remainder. **Example:** For the numbers `12`
	 * and `18`: Factors of 12 are: 1, 2, 3, 4, **6**, 12 Factors of 18 are: 1, 2,
	 * 3, **6**, 9, 18 The highest common factor is **6**.
	 * 
	 * #### **LCM (Lowest Common Multiple)** **What it is:** The smallest positive
	 * integer that is a multiple of two or more integers. **Example:** For the
	 * numbers `4` and `6`: Multiples of 4 are: 4, 8, **12**, 16, 20, 24...
	 * Multiples of 6 are: 6, **12**, 18, 24... The lowest common multiple is
	 * **12**.
	 * 
	 * ---
	 * 
	 * ### 2. The Relationship Between HCF and LCM
	 * 
	 * There is a very important and useful mathematical formula that connects HCF
	 * and LCM for any two positive integers `a` and `b`:
	 * 
	 * `a * b = HCF(a, b) * LCM(a, b)`
	 * 
	 * This means if you can calculate the HCF, you can easily find the LCM using
	 * this formula:
	 * 
	 * `LCM(a, b) = (a * b) / HCF(a, b)`
	 * 
	 * This is the most efficient way to calculate the LCM in programming.
	 * 
	 * ---
	 * 
	 * ### 3. How to Calculate HCF in Java (The Euclidean Algorithm)
	 * 
	 * The most efficient and popular method for finding the HCF (or GCD) is the
	 * **Euclidean Algorithm**.
	 ** 
	 * The Logic:** 1. Take two numbers, `a` and `b`. 2. Divide `a` by `b` and get
	 * the remainder, `r`. 3. Replace `a` with `b` and `b` with `r`. 4. Repeat this
	 * process until the remainder `r` is 0. 5. The HCF is the last non-zero value
	 * of `b`.
	 ** 
	 * Example: HCF of 54 and 24** `54 % 24` = `6` (remainder) Now, we use `24` and
	 * `6`. `24 % 6` = `0` (remainder) Since the remainder is 0, the HCF is the last
	 * divisor, which is **6**.
	 * 
	 * There are two common ways to implement this in Java: using a loop (iterative)
	 * or using recursion.
	 * 
	 * #### **HCF - Recursive Method** This is a very elegant and direct translation
	 * of the algorithm's logic.
	 * 
	 * ```java public class MathUtils {
	 * 
	 * // Recursive method to find HCF (GCD) public static int calculateHCF(int a,
	 * int b) { if (b == 0) { return a; // Base case: when the second number becomes
	 * 0, the first is the HCF } // Recursive step: call the method with b and the
	 * remainder of a/b return calculateHCF(b, a % b); } }
	 */
}
