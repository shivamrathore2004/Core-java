package in.co.rays.basics;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class TestEndOrStartDate {

	public static void main(String[] args) throws ParseException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Start Date:");
		String startDate = sc.next();

		System.out.println("Enter End Date:");
		String endDate = sc.next();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		Date stDate = sdf.parse(startDate);
		Date enDate = sdf.parse(endDate);
		
		if (enDate.getTime() < stDate.getTime()) {
			System.err.println("Error");
		}
		else {
			System.out.println("Success");
		}
	}

}
