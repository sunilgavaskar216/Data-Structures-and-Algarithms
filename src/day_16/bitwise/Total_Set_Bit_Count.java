package day_16.bitwise;

public class Total_Set_Bit_Count {

	public static void main(String[] args) {

		int n = 1997;
		System.err.println(Integer.toBinaryString(n));
//		System.out.println(setBitCount(n));
//		setBitCount(n);
		System.out.println(setBitCount_2(n));
	}

//	Brian Kernighan’s Algorithm, which removes the rightmost set bit in 
//	every iteration.
	public static int setBitCount(int n) {
		int count = 0;

		while (n > 0) {
			count++;
			System.out.println(n & -n);
			n = n - (n & -n);
			/*
			 * n & -n gives the right most set bit ex: 10 = 1010 rmsb is 10 which is 
			 * 2 n &
			 * -n isolates the rightmost set bit of n
			 * Subtracting it from n removes that bit This reduces the number of set
			 *  bits by 1 each time
			 */
		}

		return count;
	}
	public static int setBitCount_2(int n) {
		int count = 0;

		while (n > 0) {
			count++;
			n=n&(n-1);
		}

		return count;
	}
}
