package in.co.rays.polymorphism;

    public class TestByMethodReturnType {

	public static void main(String[] args) {

		Bank[] b = new Bank[3];
		b[0] = Bank.bank(0);
		b[1] = Bank.bank(1);
		b[2] = Bank.bank(2);

		homeloanEnquiry(b);

	}

	private static void homeloanEnquiry(Bank[] b) {

		for (int i = 0; i < b.length; i++) {
			System.out.println(b[i].getBank());
			System.out.println(b[i].interesRate());
			System.out.println("-----------------");
		}

	}

}
