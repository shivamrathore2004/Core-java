package date;

import java.util.Date;

public class TestDate5 {

	public static void main(String[] args) {

		Date d1 = new Date(2000);
		Date d2 = new Date(1000);

		if (d1.after(d2)) {
			System.out.println("First Date is Greater ");

		} else if (d2.after(d1)) {

			System.out.println("Secod Date is Greater ");
		}
		else {
			System.out.println("Both Date is Same ");
		}

	}
}
