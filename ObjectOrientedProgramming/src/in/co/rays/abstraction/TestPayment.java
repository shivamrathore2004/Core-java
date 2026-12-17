package in.co.rays.abstraction;

public class TestPayment {

	public static void main(String[] args) {

		Payment p = new Payment();

		p.CashPayment(700);
		p.OnlinePayment(1300);

		System.out.println("Total Payment:" + p.totalPayment(700, 1300));
	}
}
