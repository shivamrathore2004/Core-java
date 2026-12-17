package in.co.rays.abstraction;

public class TestShape {
	public static void main(String[] args) {

		Shape s = new Circle();
		Circle c = (Circle) s;
		c.setRadius(5);

		c.area();        
		
	}

}
