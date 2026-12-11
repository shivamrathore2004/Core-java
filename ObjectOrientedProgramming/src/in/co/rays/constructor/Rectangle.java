package in.co.rays.constructor;

public class Rectangle extends Shape {

	private int length;
	private int breath;

	public Rectangle(String colour, int borderWidth, int length, int breath) {
		super(colour, borderWidth);
		this.length = length;
		this.breath = breath;
		System.out.println("Length is:" + length);
		System.out.println("breath is:" + breath);

	}

}
