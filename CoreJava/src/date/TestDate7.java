package date;

import java.util.Date;

public class TestDate7 {
	public static void main ( String [] args ) {
		
		Date d1 = new Date(10000);
		Date d2 = new Date(20000);
		
		  long difference;
		
		difference = d2.getTime() - d1.getTime(); 
		System.out.println(" difference is = " + difference + " Millisecond" );
		
		
		
		
	}

}
