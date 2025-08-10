package day_16.bitwise;
public class UniqueElementBitwise {
    public static void main(String[] args) {
        int[] arr = {6,3, 3, 3, 2,6, 6,1,1,1}; // Unique = 1

        int result = 0;

        // Check each bit position
        for (int i = 0; i < 32; i++) {
            int sum = 0;
            for (int num : arr) {
                if ((num & (1 << i)) != 0) {
                	System.err.println(num & (1 << i));
                    sum++;
                }
            }
            // If sum % 3 is not 0, that bit belongs to the unique number
            if (sum % 3 != 0) {
//                result |= (1 << i);
                result = result | (1 << i);
            }
        }

        System.out.println("Unique element: " + result);
    }
}
