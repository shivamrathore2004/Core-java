package date;

import java.time.LocalDateTime;

public class TestLocalDateTime7 {

	public static void main(String[] args) {

		LocalDateTime dt1 = LocalDateTime.of(2026, 12, 5, 10, 30);

		LocalDateTime dt2 = LocalDateTime.of(2026, 12, 5, 10, 30);
		
		
		if ( dt1.equals(dt2)) {
			System.out.println("Both Date Are equal") ;
		}
		
		else {
			System.out.println("Both Date Are not equal");
		}

	}

}
