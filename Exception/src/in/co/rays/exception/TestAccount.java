package in.co.rays.exception;

public class TestAccount {
	public static void main(String[] args) {

		Account ac = new Account();

		ac.setNumber("234567");
		ac.setAccountType("Saving Account");
		ac.setBalance(8000);

		System.out.println(ac.getAccountType());
		System.out.println(ac.getNumber());
		System.out.println(ac.getBalance());
		ac.withdrwal(10000);

	}

}
