package in.co.rays.overriding;

public class TestShape {
	public static void main(String[] args) {
		
		Shape s = new Shape(); 
		
		s.area();
		
		Circle c = new Circle();
		
		c.setRadius(5);
	    c.area();
	    
	    Rectangle r = new Rectangle();
	    
	    r.setLength(5);
	    r.setWidht(5);
	    r.area();
	    
	    Triangle t = new Triangle();
	    
	    t.setBase(5);
	    t.setHeight(5);
	    t.area();
		
		
	}

}
