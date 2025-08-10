package day_7_methods;

import java.util.Arrays;

public class VarArgTYpe {

	public static void print(int ...i) {
//		public static void print(int ...i,String ..s) { not possible
		System.out.println(Arrays.toString(i));
	}
	public static void main(String[] args) {
		print(1,2,3,76);
//		print(1,2,3,76,"Sunil");

	}

}
