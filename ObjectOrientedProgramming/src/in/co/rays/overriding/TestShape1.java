package in.co.rays.overriding;

public class TestShape1 {

	public static void main(String[] args) {

		Shape s = new Circle();
		Circle c = (Circle) s;
		
		c.setRadius(5);
		c.area();
		
		Shape s1 = new Rectangle();
		Rectangle r = (Rectangle) s1;
		
		r.setLength(5);
		r.setWidht(5);
		r.area();
		
		Shape s2 = new Triangle();
		Triangle t = (Triangle) s2;
		
		t.setBase(5);
		t.setHeight(5);
		t.area();
		
	}

}
