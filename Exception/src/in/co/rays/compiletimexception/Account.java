package in.co.rays.compiletimexception;

public class Account {

	private String number;
	private String accountType;
	private double balance;

	public void setNumber(String number) {
		this.number = number;
	}

	public String getNumber() {
		return number;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println(balance);
	}

	public void withdraw(double amount) {

		try {
			if (balance < amount) {
				throw new InsufficientFund();
			} else {
				balance = balance - amount;
				System.out.println(amount);

			}
		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

}
