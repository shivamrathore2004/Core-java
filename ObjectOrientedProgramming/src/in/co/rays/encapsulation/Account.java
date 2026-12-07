package in.co.rays.encapsulation;

public class Account {

	private String number;
	private String accountType;
	private double balance;
	// private double deposit;

	public void setNumber(String number) {
		this.number = number;

	}

	public String getNumber() {
		return number;

	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;

	}

	public String getAccountType() {
		return accountType;

	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("your current balance is :" + balance);
	}
	
	public void withdrwal (double amount) {
		balance = balance - amount;
		System.out.println("After withdrwal balance is :" + balance);
	}

}
