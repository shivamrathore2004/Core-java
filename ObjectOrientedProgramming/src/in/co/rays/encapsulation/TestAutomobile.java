package in.co.rays.encapsulation;

public class TestAutomobile {

	public static void main(String[] args) {

		Automobile am = new Automobile();

		am.setColor("Blue");
		am.setSpeed(80);
		am.setMake("Bmw");

		System.out.println("Colour is = " + am.getColor());
		System.out.println("Speed is = " + am.getSpeed());
		System.out.println("Make is = " + am.getMake());

		System.out.println("Gears = " + am.gears());

		am.breake();

	}

}
