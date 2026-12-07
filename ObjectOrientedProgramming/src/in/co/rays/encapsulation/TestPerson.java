package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	
	public static void main (String [] args) throws ParseException {
		
		Person ps = new Person();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		ps.setName("Shivam");
		ps.setAddress("Indore");
		ps.setDob(sdf.parse("2004-11-20"));
		
		
		System.out.println("Name of user = " + ps.getName());
		System.out.println("Address of user = " + ps.getAddress());
		System.out.println("Dob of user = " + sdf.format(ps.getDob()));
		
		
		
		
		
		
		
		
		
		
		
	}

}
