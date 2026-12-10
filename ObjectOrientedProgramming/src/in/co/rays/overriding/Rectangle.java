package in.co.rays.overriding;

public class Rectangle extends Shape {

	private int length;
	private int width;

	public void setLength(int length) {
		this.length = length;
	}

	public int getLength() {
		return length;
	}

	public void setWidht(int width) {
		this.width = width;
	}

	public int getWidth() {
		return width;
	}

	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area of rectangle:" + length * width);
	}

}
