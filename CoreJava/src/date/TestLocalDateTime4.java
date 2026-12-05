package date;

import java.time.LocalDateTime;

public class TestLocalDateTime4 {

	public static void main(String[] args) {

		LocalDateTime dt = LocalDateTime.now();

		System.out.println(dt.getMonthValue());
		System.out.println(dt.getDayOfMonth());
		System.out.println(dt.getHour());
		System.out.println(dt.getMinute());
		System.out.println(dt.getSecond());

		System.out.println(dt.plusDays(5));
		System.out.println(dt.minusDays(3));
		System.out.println(dt.plusMonths(3));
		System.out.println(dt.minusMonths(6));
		System.out.println(dt.plusYears(5));

	}

}
