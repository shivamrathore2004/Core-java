package in.co.rays.constructor;

public class Shape {

	private String colour;
	private int borderWidth;

	public Shape() {
		System.out.println("Default Constructor");
	}

	public Shape(String colour) {
		this.colour = colour;
		System.out.println("Colour is:" + colour);
	}

	public Shape(String colour, int borderWidth) {
		this(colour);
		this.borderWidth = borderWidth;
		System.out.println("BorderWidth is:" + borderWidth);
	}

}
