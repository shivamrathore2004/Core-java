package in.co.rays.encapsulation;

public class Automobile {

	private String color;
	private int speed;
	private String make;
	private final int gears = 6;

	public int gears() {
		return gears;
	}

	public void setColor(String color) {
		this.color = color;

	}

	public String getColor() {
		return color;
	}

	public void setSpeed(int speed) {
		this.speed = speed;

	}

	public int getSpeed() {
		return speed;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getMake() {
		return make;
	}

	public void breake() {

		if (speed == 0) {
			System.out.println("Your car is Already Stopped");
		} else if (speed <= 10) {
			speed = 0;

		} else {
			speed = speed - 10;
		}

		System.out.println("Current Speed is = " + speed);
	}

	public void acceleration() {

		speed = speed + 10;
		System.out.println("After Acceleration " + speed);

	}

}
