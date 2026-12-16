package in.co.rays.polymorphism;

public class TestMethodargument {
	public static void main(String[] args) {

		Bank[] bank = new Bank[3];
		bank[0] = new AxisBank();
		bank[1] = new ICICIBank();
		bank[2] = new SBIBank();

		homeloanEnquiry(bank);

	}

	private static void homeloanEnquiry(Bank[] bank) {

		for (int i = 0; i < bank.length; i++) {
			System.out.println(bank[i].getBank());
			System.out.println(bank[i].interesRate());
			System.out.println("-------------------");
		}

	}

}
