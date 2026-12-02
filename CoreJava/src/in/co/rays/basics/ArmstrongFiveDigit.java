package in.co.rays.basics;

public class ArmstrongFiveDigit {
	public static void main (String [] args) {
		
		int num=92727;
		int a=num%10;
		int b=(num/10)%10;
		int c=((num/10)%10)%10;
		int d=(num/100)%10;
		int e=num/10000;
		
		int sum = a*a*a*a*a + b*b*b*b*b + c*c*c*c*c + d*d*d*d*d + e*e*e*e*e;
		

		if ( sum==num) {
			System.out.println("Armstrong Number ");
		}
		
		else {
			System.out.println("Not Armstrong Number");
		}
	}

}
