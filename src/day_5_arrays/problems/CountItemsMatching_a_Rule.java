package day_5_arrays.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CountItemsMatching_a_Rule {
//	1773. Count Items Matching a Rule
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<String>> items = new ArrayList<>();
		items.add(Arrays.asList("phone", "blue", "pixel"));
		items.add(Arrays.asList("computer", "silver", "lenovo"));
		items.add(Arrays.asList("phone", "gold", "iphone"));
		String ruleKey = "color", ruleValue = "silver";
		
		System.out.println(countMatches(items,ruleKey,ruleValue));
	}

	public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
//		Map<String,String> map = new HashMap();
//	     map.put("type","");   
//	     map.put("color","");   
//	     map.put("name",""); 
		AtomicInteger count = new AtomicInteger();
		items.forEach(ele -> {
			if (ruleKey.equals("type")) {
				if(ele.get(0).equals(ruleValue)) {
					count.addAndGet(1);
				}
			} else if (ruleKey.equals("color")) {
				if(ele.get(1).equals(ruleValue)) {
					count.addAndGet(1);
				}
			} else {
				if(ele.get(2).equals(ruleValue)) {
					count.addAndGet(1);
				}
			}
		});

		return count.get();
	}
}
