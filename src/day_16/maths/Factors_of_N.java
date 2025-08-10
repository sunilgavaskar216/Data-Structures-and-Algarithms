package day_16.maths;

import java.util.ArrayList;

public class Factors_of_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		factorsOfN(40);
	}

	public static void factorsOfN(int n) {

		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= Math.sqrt(n); i++) {

			if (n % i == 0) {
				if (i == n / i) {
					System.out.print(i + " ");
				} else {
					System.out.print(i + " ");
					list.add(n / i);
				}
				/*
				 * 20%2 == 10 *2 =20 n/i gives the 10  like 2,10,4,5 like small bigger(n/i) 
				 * 20%4 ==  5 *2 =10
				 */
			}
		}
		for (int i = list.size() - 1; i >= 0; i--) {
			System.out.print(list.get(i) + " ");
		}

	}
}
