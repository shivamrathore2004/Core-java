package in.co.rays.encapsulation;

public class TestAccount {
	
	public static void main (String [] args) {
		
		Account ac = new Account();
		
		ac.setAccountType("Saving");
		ac.setNumber("123456789");
		ac.setBalance(8000.98);
		
		
		System.out.println("Account Type = " + ac.getAccountType());
		System.out.println("Account Number = " + ac.getNumber() );
		System.out.println("Account Balance = " + ac.getBalance());
		
		ac.deposit(200.00);
		
		
		System.out.println("After Deposit = " + ac.getBalance());
		ac.withdrwal(500.00);
		
		
		
		
		
	}

}
