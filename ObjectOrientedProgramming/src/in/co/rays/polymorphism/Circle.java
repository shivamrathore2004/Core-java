package in.co.rays.polymorphism;

public class Circle extends Shape {

	private int radius;

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	@Override
	public String colour() {
		// TODO Auto-generated method stub
		return "White";
	}

	@Override
	public int borderWidth() {
		// TODO Auto-generated method stub
		return 8;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return Math.PI * radius * radius;
	}

}
