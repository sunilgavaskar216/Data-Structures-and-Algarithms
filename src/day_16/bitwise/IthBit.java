package day_16.bitwise;

public class IthBit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println(ithBitNumber(0b10110110, 9));
//		System.err.println(Integer.toBinaryString(-3));
//		System.out.println(2^10);
//		System.err.println(Integer.toHexString(0b11));
		 String binary = "11111110"; // 8-bit binary for -2 in two's complement
		int decimal = (byte) Integer.parseInt(binary, 2); // cast to byte to get negative
        System.out.println("Decimal value: " + decimal);
	}

	public static int ithBitNumber(int n, int nth) {
		return (n & (1 << nth - 1))!= 0 ? 1 : 0;
	}
	// Method to get the ith bit (returns 0 or 1)
    public static int getIthBit(int n, int i) {
        return (n & (1 << i)) != 0 ? 1 : 0;
    }
}
