package in.co.rays.abstraction;

public class TestBank {

	public static void main(String[] args) {

		Bank[] b = new Bank[2];
		b[0] = new BankOfIndia();
		b[1] = new KotakMahindra();

		homeloanEnquiry(b);

	}

	private static void homeloanEnquiry(Bank[] b) {

		for (int i = 0; i < b.length; i++) {
			System.out.println(b[i].getBank());
			System.out.println(b[i].interestRate());
			System.out.println("-----------------");
		}
	}

}
