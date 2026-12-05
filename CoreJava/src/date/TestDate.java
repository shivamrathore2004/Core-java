package date;

import java.util.Date;

public class TestDate {
	public static void main ( String [] args) {
		
		Date d1 = new Date(1000);
        Date d2 = new Date(2000);
		
		
		System.out.println(d1.before(d2));
		System.out.println(d2.after(d1));
		System.out.println(d1.equals(d2));
		System.out.println(d1.compareTo(d2));
		
		
		
		
		
	}

}
