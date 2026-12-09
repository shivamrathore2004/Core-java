package in.co.rays.inheritance;

public class TestShape {

	public static void main(String[] args) {

		Circle c = new Circle();

		c.setBorderWidth(20);
		c.setColour("red");
		c.setRadius(20);

		System.out.println("Circle BorderWidth is:" + c.getBorderWidth());
		System.out.println("Circle Colour is:" + c.getColour());
		System.out.println("Circle Radius is:" + c.getRadius());
		System.out.println("Area of the Circle is:" + c.area());

		System.out.println("-------------------------");

		Rectangle r = new Rectangle();

		r.setBorderWidth(8);
		r.setColour("Blue");
		r.setLength(20);
		r.setWidth(8);

		System.out.println("Rectangle Borderwidth is:" + r.getBorderWidth());
		System.out.println("Rectangle Colour is:" + r.getColour());
		System.out.println("Rectangle Length is:" + r.getLength());
		System.out.println("Rectangle Width is:" + r.getWidth());
		System.out.println("Area of Rectangle is:" + r.area());
		
		System.out.println("-------------------------");
		
		Triangle t = new Triangle();
		
		t.setBorderWidth(8);
		t.setColour("Yellow");
		t.setBase(8);
		t.setHeight(4);
		
		System.out.println("Triangle Borderwidth is:" + t.getBorderWidth());
		System.out.println("Triangle Colour is:" + t.getColour());
		System.out.println("Triangle Base is:" + t.getBase());
		System.out.println("Triangle Height is:" + t.getHeight());
		System.out.println("Area of Triangle is:" + t.are());
	}

}
