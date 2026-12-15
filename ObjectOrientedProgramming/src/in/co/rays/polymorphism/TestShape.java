package in.co.rays.polymorphism;

public class TestShape {
	public static void main(String[] args) {

		Shape[] s = new Shape[3];
		s[0] = new Triangle();
		s[1] = new Circle();
		s[2] = new Rectangle();

		Triangle t = (Triangle) s[0];
		t.setBase(5);
		t.setHeight(8);

		Circle c = (Circle) s[1];
		c.setRadius(8);

		Rectangle r = (Rectangle) s[2];
		r.setBreath(8);
		r.setLength(8);

		for (int i = 0; i < s.length; i++) {

			System.out.println(s[i].colour());
			System.out.println(s[i].borderWidth());
			System.out.println(s[i].area());

			System.out.println("----------------");

		}

	}

}
