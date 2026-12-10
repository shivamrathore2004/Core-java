package in.co.rays.overriding;

public class Triangle extends Shape {

	private int height;
	private int base;

	public void setHeight(int height) {
		this.height = height;
	}

	public int getHeight() {
		return height;
	}

	public void setBase(int base) {
		this.base = base;

	}

	public int getBase() {
		return base;
	}

	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area of triangle:" + 0.5 * height * base);
	}

}
