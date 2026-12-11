package in.co.rays.overriding;

public class TestBank {
	
	public static void main(String[] args) {
		
		Bank a = new AxisBank();
		Bank h = new HDFCBank();
		Bank i = new ICICIBank();
		
		
		System.out.println("Axis Bank:" + a.interestRate());
		System.out.println("HDFC Bank:" + h.interestRate());
		System.out.println("ICICI Bank:" + i.interestRate());
		
		
		
		
		
	}

}
