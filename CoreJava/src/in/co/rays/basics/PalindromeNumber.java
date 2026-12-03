package in.co.rays.basics;

public class PalindromeNumber {

	public static void main(String[] args) {

		int a = 131;
		int b = a;
		int c = 0;
		int d = 0;

		while (b != 0) {
			c = b % 10;
			d = (d * 10) + c;
			b = (b / 10);

		}
		System.out.println("Reverse Number" + d);
		if (d==a) {
			System.out.println(d + "Palindrome Number");
		}else {
			System.out.println(d + "Not Palindrome Number");
			
		}

	}

}
