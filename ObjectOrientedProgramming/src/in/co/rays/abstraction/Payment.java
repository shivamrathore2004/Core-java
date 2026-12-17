package in.co.rays.abstraction;

public class Payment implements CashPayment, OnlinePayment {

	@Override
	public void OnlinePayment(double amount) {
		System.out.println("Recieved Online Payment:" + amount);

	}

	@Override
	public void CashPayment(double amount) {

		System.out.println("Recieved Cash Payment:" + amount);

	}

	public double totalPayment(double online, double cash) {
		double total = online + cash;
		return total;
	}

}
