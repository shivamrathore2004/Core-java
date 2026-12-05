package date;

import java.time.LocalDateTime;

public class TestLocalDateTime1 {
	public static void main (String [] args) {
		
		LocalDateTime dt = LocalDateTime.now();
		
		System.out.println(dt.getYear());
		
	}

}
