package day_14_recursion.back_tracking_temp;

import java.util.ArrayList;
import java.util.List;

public class MazePath {

	public static void main(String[] args) {
		mazePath("", 3, 3);
//		System.out.println(mazePathList("", 3, 3));
	}

	static void mazePath(String p, int r, int c) {
		if (r == 1 && c == 1) {
			System.out.println(p);
			return;
		}
		if (r > 1) {
			mazePath(p + 'D', r - 1, c);
		}
		
		if (c > 1) {
			mazePath(p + 'R', r, c - 1);
		}
	}
	
	static List<String> mazePathList(String p, int r, int c) {
		List<String> list = new ArrayList<>();
		if (r == 1 && c == 1) {
			list.add(p);
			return list;
		}
		if (r > 1) {
			list.addAll(mazePathList(p + 'D', r - 1, c));
		}
		if (c > 1) {
			list.addAll(mazePathList(p + 'R', r, c - 1));
		}
		return list;
	}

}
