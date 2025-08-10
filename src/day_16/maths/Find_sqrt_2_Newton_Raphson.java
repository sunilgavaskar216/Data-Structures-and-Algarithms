package day_16.maths;

//sqrt of n = (x+n/x)2; assume x is nearest sqrt value of n
public class Find_sqrt_2_Newton_Raphson {
	public static void main(String[] args) {

//		int num = 40;
//		double result = (double) (6 + num / 6) / 2;
//		System.out.println(result);
//		System.out.println(root(40));
		System.out.printf("%.3f",root(40));

	}

	public static double root(double n) {
		double x = n;
		double root = 0;
		while (true) {
			root = (x + (n / x)) / 2;
			System.err.println(root);
			if (Math.abs(root - x) < 0.5) {  // error =>difference value 
				break;
			}
			x = root;
		}
		return root;
	}
}
