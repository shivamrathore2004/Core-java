package date;

import java.time.LocalDateTime;

public class TestLocalDateTime6 {

	public static void main(String[] args) {

		LocalDateTime dt1 = LocalDateTime.of(2026, 12, 15, 10, 30);

		LocalDateTime dt2 = LocalDateTime.of(2026, 12, 10, 15, 30);

		if (dt1.isAfter(dt2)) {
			System.out.println("First Date is Greater");

		}
		else if (dt2.isAfter(dt1)) {
			System.out.println("Second Date is Greater");
		}
		
		else {
			System.out.println("Both Date are equal");
		}
	}

}
