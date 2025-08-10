package day_6_conditions_loops;

import java.util.Scanner;

public class Counting_Accurences {

	public static int countAccurence(int n) {
		 int result = 0,temp = 0;
		 
		 while(n!=0) {
			 temp=n%10;
			 n=n/10;
			 if(temp==7)  result++;
		 }
		
		return result;
	}
	public static void main(String[] args) {
		System.err.println(countAccurence((new Scanner(System.in).nextInt())));

	}

}
