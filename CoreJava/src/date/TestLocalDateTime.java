package date;

import java.time.LocalDate;
import java.time.Period;

public class TestLocalDateTime {

	public static void main(String[] args) {

		LocalDate now = LocalDate.now();

		LocalDate dob = LocalDate.of(2004, 11, 20);
		System.out.println("dob is ;" + dob);
		System.out.println(dob.getDayOfWeek());
		System.out.println(dob.getMonth());
		System.out.println(dob.getDayOfMonth());
		System.out.println(dob.getDayOfYear());
		System.out.println(dob.getMonthValue());
		
		Period period = Period.between(dob, now);
		System.out.println("year :" + period.getYears() + "Month : +" + period.getMonths() + "Days" + period.getDays());

	}

}
