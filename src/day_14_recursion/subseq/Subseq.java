package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.List;

public class Subseq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		subseq("", "abc");
//		List<String> results = subseq_1("", "abc");
//		System.out.println(results);
		List<List<Integer>> data = interative(new int[] {1,2,3});
		for(List<Integer> list:data) {
			System.out.println(list);
		}
	}

	static List<List<Integer>> interative(int[] arr){
		List<List<Integer>> list = new ArrayList<>();
		list.add(new ArrayList<>());
		
		for(int num:arr) {
			int n = list.size();
			for(int i=0;i<n;i++) { // take older array data and add it in newly created array
				List<Integer> inner = new ArrayList<>(list.get(i));
				inner.add(num);
				list.add(inner);
			}
		}
		return list;
		
	}
	
	static void subseq(String proccessed, String unproccessed) {

		if (unproccessed.isEmpty()) {
			System.out.println(proccessed);
			return;
		}
		char c = unproccessed.charAt(0);
//		include it
		subseq(proccessed + c, unproccessed.substring(1));
//		exclude it 
		subseq(proccessed, unproccessed.substring(1));

////		exclude it 
//		subseq(proccessed, unproccessed.substring(1));
////		include it
//		subseq(c + proccessed, unproccessed.substring(1));
	}

	static List<String> subseq_1(String proccessed, String unproccessed) {

		if (unproccessed.isEmpty()) {
//			if (!proccessed.isEmpty())
			List<String> list = new ArrayList<>();
			list.add(proccessed);
			return list;
		}
		char c = unproccessed.charAt(0);
//		include it proccessed+c (abc) c   +proccessed (cba)
		List<String> include = subseq_1(proccessed + c, unproccessed.substring(1));
//		exclude it 
		List<String> exclude = subseq_1(proccessed, unproccessed.substring(1));

		include.addAll(exclude);
		return include;
	}
}
