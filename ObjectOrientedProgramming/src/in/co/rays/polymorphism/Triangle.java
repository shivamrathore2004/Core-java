package in.co.rays.polymorphism;

public class Triangle extends Shape {
	private int base;
	private int height;

	public int getBase() {
		return base;
	}

	public void setBase(int base) {
		this.base = base;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	@Override
	public String colour() {
		// TODO Auto-generated method stub
		return "Black";
	}

	@Override
	public int borderWidth() {
		// TODO Auto-generated method stub
		return 7;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return 0.5 * base * height;
	}

}
