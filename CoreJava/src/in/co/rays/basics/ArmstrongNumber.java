package in.co.rays.basics;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int num = 371;
		int a = num % 10;
		int b = (num / 10) % 10;
		int c = num / 100;

		int sum = a * a * a + b * b * b + c * c * c;

		if (sum == num) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not Armstrong number");
		}
	}

}
