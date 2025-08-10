package day_14_recursion.array.problems;

import java.util.ArrayList;

public class ReturnListWithoutPassingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] arr= {1,2,3,4,5,6,4,9,7,8,1};int target=4;
		int[] arr= {1,2,3,2};int target=2;
		System.err.println(returnArrayList(arr, 0, target));
	}

	static ArrayList<Integer> returnArrayList(int[] arr, int index, int target) {
		ArrayList<Integer> list = new ArrayList<>();
		if (index == arr.length) {
			return list;
		}
		if (arr[index] == target) {
			list.add(index);
		}
		ArrayList<Integer> ansFromBelowCalls = returnArrayList(arr, ++index, target);
		list.addAll(ansFromBelowCalls);
		return list;
	}
}
