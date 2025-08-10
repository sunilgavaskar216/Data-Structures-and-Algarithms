package day_5_arrays.problems;

import java.util.Arrays;
import java.util.LinkedList;

public class Plus_One {
//	66. Plus One
	
	public static void main(String[] args) {
		
		System.err.println(Arrays.toString(plusOne(new int[] {9})));
	}
	
	
	 public static int[] plusOne(int[] digits) {

	        int i = digits.length-1;
	        int sum = 1;
	        int digitsCount = 0;
	        LinkedList<Integer> list = new LinkedList<>();
	        while (i >= 0 || sum > 0) {
	            digitsCount++;
	            if (i >= 0) {
	            	sum = sum + digits[i];
	                i--;
	                
	            }
	            list.addFirst(sum % 10);
	            sum = sum / 10;
	        }
	        int[] arr = new int[digitsCount];
	        for (int j = 0; j < digitsCount; j++) {
	            arr[j] = list.get(j);
	        }

	        return arr;
	    }
}

