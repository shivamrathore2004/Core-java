package in.co.rays.encapsulation;

public class TestAccount {

	public static void main(String[] args) {

		Account ac = new Account();

		ac.setAccountType("Saving");
		ac.setNumber("123456789");
		ac.setBalance(8000.98);

		System.out.println("Account Type = " + ac.getAccountType());
		System.out.println("Account Number = " + ac.getNumber());
		System.out.println("Account Balance = " + ac.getBalance());
		System.out.println("After Deposit = " + ac.getBalance());

		Account ac1 = new Account();
		Account ac2 = new Account();

		ac1.setBalance(10000);
		ac2.setBalance(5000);

		ac1.transferfund(ac2, 2000);

		System.out.println("Sender Balnce=" + ac1.getBalance());
		System.out.println("Receiver Balance=" + ac2.getBalance());

	}

}
