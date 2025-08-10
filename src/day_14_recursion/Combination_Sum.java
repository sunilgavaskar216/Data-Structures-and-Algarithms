package day_14_recursion;

import java.util.ArrayList;
import java.util.List;

public class Combination_Sum {
//	Combination Sum

	public static void main(String[] args) {
//		Input: candidates = [2,3,6,7], target = 7
		int[] arr = { 2, 3, 6, 7 };
		int target = 7;
		System.out.println(combinationSum(arr, target));
	}

	public static List<List<Integer>> combinationSum(int[] candidates, int target) {
		List<List<Integer>> list = new ArrayList<>();

		backTracking(candidates, target, 0, new ArrayList<>(), list);

		return list;
	}

	private static void backTracking(int[] candidates, int target, int index, List<Integer> current,
			List<List<Integer>> list) {

		if (target == 0) { // answer found
			/*
			 * list.add(current); current is not a new list every time.
			 * 
			 * It’s the same list object that keeps changing (we keep adding/removing
			 * numbers as we explore paths).
			 * 
			 * If we do result.add(current);, we’re adding a reference (a pointer) to that
			 * one changing list.
			 * 
			 * Later, when we change current, the value in result also changes — because
			 * it’s pointing to the same list in memory.
			 */
			list.add(new ArrayList<Integer>(current));
			return;
		}
		if (target < 0) { // invalid 2-3 = -1
			return;
		}

		for (int i = index; i < candidates.length; i++) {
			current.add(candidates[i]);
			backTracking(candidates, target - candidates[i], i, current, list);
			current.remove(current.size() - 1); // back tracking removes the numb while going back
		}
	}
}

/*
 * 
 * 🎯 The Problem: "Combination Sum"
You are given a box full of number cards — all numbers are different.

Suppose the cards in your box have the numbers:
📦 2, 3, 6, 7

Now, your goal is to pick cards such that when you add their numbers, the total equals a specific target number.
For example: target 🎯 = 7

🧠 Rules:
You can pick any card as many times as you want.

The order of picking doesn't matter. That means [2, 2, 3] is the same as [3, 2, 2].

But [2, 2, 3] is different from [7] — because they use different numbers.

🤔 Let’s think!
If we want to make 7 from the cards 2, 3, 6, 7, what can we do?

Try using 2:

2 + 2 + 3 = 7 ✅

Try using 7:

7 ✅

These are both valid combinations.

🔍 How do we find all such combinations?
Ah, now we enter the magical forest of recursion and backtracking.

Let’s imagine we are explorers, standing at the start with target = 7.

At each step, we try:

“What if I pick card 2?”

“What if I pick card 3?”

“What if I pick card 6?”

“What if I pick card 7?”

Each time we pick a card, the total target left gets smaller.
Once the target becomes zero, we’ve found a valid combination! 🎉
If it goes negative, that path is a dead-end 🚫 — we turn around (backtrack) and try something else.

🧮 Imagine a tree:
pgsql
Copy code
Start with target = 7
|
|- pick 2 → target = 5
   |
   |- pick 2 → target = 3
      |
      |- pick 2 → target = 1
         |
         |- pick 2 → target = -1 ❌ (stop)
      |- pick 3 → target = 0 ✅ Found [2,2,3]
... and we go on like this for all options!

🧰 Tools we use (in code):
List to keep track of what we’ve picked

Loop to try every number

Recursion to go deeper

Backtracking to undo our last choice and try another

🧾 Summary (for your notebook):
This problem is solved using recursion and backtracking.

We keep choosing numbers, reducing the target.

If target == 0 → 🟢 valid combination

If target < 0 → 🔴 backtrack

We reuse numbers, but avoid duplicates in results.

🧙 Professor's Tip:
"Solving such problems is like exploring a maze — try every corridor, backtrack when 
you hit a wall, and always remember where you came from."
 */
 /*

 */

