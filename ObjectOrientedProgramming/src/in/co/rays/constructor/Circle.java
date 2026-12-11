package in.co.rays.constructor;

public class Circle extends Shape {

	private double radius;

	public Circle() {
		System.out.println("Default Constructor of the Circle");
	}

	public Circle(String colour, int borderWidth, double radius) {
		super(colour,borderWidth);
		this.radius = radius;
		System.out.println("Radius is:" + radius);
	}

}
