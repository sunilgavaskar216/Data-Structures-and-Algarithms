package day_6_conditions_loops;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter the two inputs");
			
			int a=sc.nextInt(),b=sc.nextInt();
			System.out.println("Enter operation to perform");
			char c=sc.next().charAt(0);
			
			if(c=='+' || c=='-' || c=='*' || c=='/' || c=='%') {
				
			
			
			switch (c) {
			case '+':
				System.err.println("+ " + (a + b));
				break;
			case '-':
				System.err.println("- " + (a - b));
				break;
			case '*':
				System.err.println("* " + (a * b));
				break;
			case '/':
				System.err.println("/ " + (a / b));
				break;
			case '%':
				System.err.println("% " + (a % b));
				break;
			default:
				System.err.println("Invalid input");
				break;
			}
			
			}else {
				System.out.println("Invalid input");
				break;
			}
			
			
		}

	}

}
