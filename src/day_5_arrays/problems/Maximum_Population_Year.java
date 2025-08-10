package day_5_arrays.problems;

public class Maximum_Population_Year {
//	1854. Maximum Population Year
//	people will born and die but we have to find year in which how peoples are  alive max;
//	after removing the dead peoples 

	/*
	 * Example 1:
	 * 
	 * Input: logs = [[1993,1999],[2000,2010]] Output: 1993 Explanation: The maximum
	 * population is 1, and 1993 is the earliest year with this population. 
	 * Example 2:
	 * 
	 * Input: logs = [[1950,1961],[1960,1971],[1970,1981]] Output: 1960 Explanation:
	 * The maximum population is 2, and it had happened in years 1960 and 1970. The
	 * earlier year between them is 1960.
	 */
	public static void main(String[] args) {
		int[][] logs = {{1993,1999},{2000,2010}};
		System.out.println(maximumPopulation(logs));
	}

	public static int maximumPopulation(int[][] logs) {
		int maxPopulation = 0;
		int currentPopulation = 0;
		int maxPopulationYear = 0;
		int[] years = new int[2051]; // years starts from 0

		for (int log[] : logs) {
			years[log[0]]++;
			years[log[1]]--;
//			years[log[0]] += 1;      // Person is born → population increases
//            years[log[1]] -= 1;      // Person dies → population decreases
		}

		for (int year = 1950; year < 2050; year++) {
			currentPopulation += years[year];
			if (currentPopulation > maxPopulation) {
				maxPopulation = currentPopulation;
				maxPopulationYear = year;
			}
		}
		return maxPopulationYear;
	}
}


/*
🧠 Problem Summary:
You are given a 2D array logs, where each entry looks like this:

java
Copy
Edit
logs[i] = [birth_i, death_i]
This means:

A person was born in birth_i

And they died in death_i

But here's the twist:

A person is alive in each year from birth_i to (death_i - 1). They are not counted 
in the year they die.

✅ Your task:
Find the year that had the maximum number of people alive. If multiple years have 
the same population, return the earliest one.

🧪 Example:

logs = [
  [1993, 1999],
  [2000, 2010],
  [1990, 2000]
]
Let's break it down:

Person 1: Alive from 1993 to 1998

Person 2: Alive from 2000 to 2009

Person 3: Alive from 1990 to 1999

Now count population for each year:


1990 → 1
1991 → 1
1992 → 1
1993 → 2
1994 → 2
1995 → 2
1996 → 2
1997 → 2
1998 → 2
1999 → 1   ← Person 1 dies here
2000 → 1   ← Person 2 born, Person 3 dies
2001 → 1
...
So, the max population is 2, and the first year that had 2 people alive is 1993.

✅ Final Output:
1993
💡 How to Solve:
You can use a smart technique called the difference array or prefix sum trick, 
because years are bounded (usually from 1950 to 2050).
*/