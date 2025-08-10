package day_1;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();

		if ((num % 4 == 0 && num % 100 != 0) || num % 400 == 0) {
			System.err.println(num + " is leap year");
		} else {
			System.err.println(num + " is not a leap year");
		}

	}

	/*
	 * 📝 Leap Year Calculation Rule A year is a leap year if: ✅ Divisible by 4 ➔ If
	 * the year is evenly divisible by 4, it is a leap year except: ❌ Divisible by
	 * 100 ➔ If the year is also divisible by 100, it is not a leap year unless: ✅
	 * Divisible by 400 ➔ If the year is also divisible by 400, then it is a leap
	 * year.
	 * 
	 * 🌎 Why this special rule? It all comes down to the fact that Earth does NOT
	 * orbit the Sun in exactly 365.25 days.
	 * 
	 * Actual length of a year: ≈ 365.2422 days
	 * 
	 * If we used 365 days every year, we’d be short by 0.2422 days ≈ 5 hours 49
	 * minutes every year.
	 * 
	 * 🎯 The simple rule (every 4 years) To correct this, we add a leap day every 4
	 * years:
	 * 
	 * Copy Edit 365 + 1/4 = 365.25 This means we approximate the year as 365.25
	 * days.
	 * 
	 * 🚨 But there’s a problem That 0.25 is slightly too big, because:
	 * 
	 * cpp Copy Edit 365.25 - 365.2422 ≈ 0.0078 days ≈ 11 minutes too long So adding
	 * a day every 4 years slightly overcorrects.
	 * 
	 * 🏗 The fix: Skip leap years every 100 years To fix this, we skip a leap year
	 * every 100 years.
	 * 
	 * So years like 1700, 1800, 1900 are not leap years, even though they are
	 * divisible by 4.
	 * 
	 * This adjusts the average year length to:
	 * 
	 * swift Copy Edit (365 + 1/4 - 1/100) = 365.24 This is closer to 365.2422.
	 * 
	 * ⚖ Still not perfect? Use 400 year rule But now, it’s a bit too short, so we
	 * add back a leap day every 400 years. So years like 1600, 2000, 2400 are leap
	 * years.
	 * 
	 * This makes the average year length:
	 * 
	 * swift Copy Edit 365 + 1/4 - 1/100 + 1/400 = 365.2425 which is very close to
	 * the actual 365.2422 days.
	 * 
	 * 🚀 Simple explanation in short ✅ Divisible by 4 ➔ Leap year ❌ Divisible by
	 * 100 ➔ Not leap year ✅ Divisible by 400 ➔ Leap year again
	 */

}
