package date;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestDate3 {

	public static void main(String[] args) {

		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		String formattedDate = now.format(format);
		System.out.println("Current Date And Time : " + formattedDate);

	}

}
