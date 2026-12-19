package in.co.rays.compiletimexception;

public class TestAccount {
	public static void main(String[] args) {

		Account ac = new Account();
		ac.setAccountType("Saving Account");
		ac.setNumber("SBI2345");
		ac.setBalance(8000);

		System.out.println(ac.getAccountType());
		System.out.println(ac.getBalance());
		System.out.println(ac.getNumber());
		ac.withdraw(60000);

	}

}
