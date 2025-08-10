package day_8_arrays;

import java.util.ArrayList;

class Student {

}

class Teacher {

}

public class ArrayListTest {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(20);// defalut size is 11
		list.add(12);
		list.add(50);
		System.out.println(list);
		list.set(0, 50);
		System.out.println(list);
		System.out.println(list.contains(20));
	}

}
