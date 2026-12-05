package date;

import java.time.LocalDateTime;

public class TestLocalDateTime5 {
	
	public static void main (String [] args) {
	
	LocalDateTime dt1 = LocalDateTime.of(2026, 12, 5, 10, 30);

	LocalDateTime dt2 = LocalDateTime.of(2026, 12, 10, 10, 30);
	
	if ( dt1.isBefore(dt2)) {
		
		System.out.println("First Date is Earlier ");
	}
	else {
		System.out.println("Second Date is Earlier ");
	}

}}

