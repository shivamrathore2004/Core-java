package in.co.rays.polymorphism;

public class Bank {

	public double interesRate() {
		return 11.00;
	}

	public String getBank() {
		return "RBI";
	}

	public static Bank bank(int num) {
		if (num == 0) {
			return new AxisBank();
		}
		if (num == 1) {
			return new ICICIBank();
		}
		if (num == 2) {
			return new SBIBank();
		}
		return new Bank();
	}

}
