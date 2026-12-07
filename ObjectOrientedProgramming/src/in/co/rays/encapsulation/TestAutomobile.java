package in.co.rays.encapsulation;

public class TestAutomobile {
	
	public static void main (String [] args) {
		
		Automobile am = new Automobile();
		
		am.setColor("Blue");
		am.setSpeed(260);
		am.setMake("Bmw");
		
		
		System.out.println("Colour is = " + am.getColor());
		System.out.println("Top Speed is = " + am.getSpeed());
		System.out.println("Make is = " + am.getMake());
	}

}
