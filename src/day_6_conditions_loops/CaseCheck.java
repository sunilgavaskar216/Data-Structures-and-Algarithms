package day_6_conditions_loops;

import java.util.Scanner;

public class CaseCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		
		while(true) {
			char c =(char) sc.nextInt();
			if(c>=65 && c<=90) {
				System.err.println("Capital number");
			}else if(c>=97 && c<=122) {
				System.err.println("Small number");
			}else {
				System.err.println("Invalid number");
			}
		}
	}

}
