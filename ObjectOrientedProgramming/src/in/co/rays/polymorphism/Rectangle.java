package in.co.rays.polymorphism;

public class Rectangle extends Shape {
	private int length;

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getBreath() {
		return breath;
	}

	public void setBreath(int breath) {
		this.breath = breath;
	}

	private int breath;

	@Override
	public int borderWidth() {
		// TODO Auto-generated method stub
		return 5;
	}

	@Override
	public String colour() {
		// TODO Auto-generated method stub
		return "Yellow";
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return length * breath;
	}

}
