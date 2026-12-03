package in.co.rays.basics;

public class Palindrome3 {
	public static void main(String[] args) {

		int a = 454;
		int b = a;
		int c = 0;
		int d = 0;

		while (b != 0) {
			c = b % 10;
			d = (d * 10) + c;
			b = b / 10;
		}
		
		System.out.println (" Reverse Number " + d);
		
		if(d==a) {
			System.out.println(d + " Palindrome Number" );
		}
		else {
			System.out.println(d + " Not a Palindrome Number ");
		}

	}

}
