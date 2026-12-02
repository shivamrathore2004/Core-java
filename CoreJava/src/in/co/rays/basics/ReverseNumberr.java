package in.co.rays.basics;

public class ReverseNumberr {
	public static void main(String[] args) {

		int num = 1234;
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