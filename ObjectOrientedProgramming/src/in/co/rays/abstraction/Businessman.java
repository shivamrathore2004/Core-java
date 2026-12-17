package in.co.rays.abstraction;

public class Businessman implements RichMan, SocialWorker {

	@Override
	public void helptoOther() {
		System.out.println("Helping Other");

	}

	@Override
	public void donation() {
		System.out.println("Donation");

	}

	@Override
	public void earnMoney() {
		System.out.println("Earning Money");

	}

	@Override
	public void party() {
		System.out.println("Party");

	}

}
