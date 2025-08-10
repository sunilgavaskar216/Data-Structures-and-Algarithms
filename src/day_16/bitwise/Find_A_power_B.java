package day_16.bitwise;

public class Find_A_power_B {

	public static void main(String[] args) {
		a_power_b(2, 4);
	}

	public static void a_power_b(int base, int power) {
		int ans = 1;

		while (power > 0) {
			if ((power & 1) != 0) {
				ans = ans * base;
//				12
//				1 1 0 0 
//				8 4 0 0 ==> 12 
//				the current bit contributes to the final result.
				System.err.println(ans);
			}
			base = base * base;
			power = power >> 1;
		}
		System.out.println(ans);
	}
	/*
	 * 🔸 Background: Binary Representation of Exponents Any number (like power =
	 * 13) can be written in binary form:
	 * 
	 * ruby Copy Edit 13 (decimal) = 1101 (binary) => 13 = 8 + 4 + 0 + 1 => 13 = 2^3
	 * + 2^2 + 0 + 2^0 So:
	 * 
	 *  base^13 = base^(2^3 + 2^2 + 2^0) = base^8 * base^4 * base^1
	 * This means: ➡️ We only multiply the powers of base where the binary digit is
	 * 1.
	 * 
	 * 🔸 The if ((power & 1) != 0) Line (power & 1) checks if the least significant
	 * bit (LSB) of power is 1 → meaning the current bit contributes to the final
	 * result.
	 */
}
