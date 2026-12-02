package in.co.rays.basics;

public class ReverseNumber3 {
	public static void main(String[] args) {

		int num = 78954;
		int reverse = 0;
		int digit;

		while (num > 0) {

			digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
		}
		System.out.println(reverse);
	}

}
