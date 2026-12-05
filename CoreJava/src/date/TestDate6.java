package date;

import java.util.Date;

public class TestDate6 {
	public static void main(String [] args) {
		
		Date d1 = new Date(8000);
		Date d2 = new Date(5000);
		
		if (d1.equals(d2)) {
			System.out.println("Date Are Equal ");
		}
		else {
			System.out.println("Dates Are Not Equal ");
		}
		
	}

}
