package date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TestSimpleDateFormat {
	public static void main(String[] args) {

		Date d = new Date();

		SimpleDateFormat sdf = new SimpleDateFormat("EEEE,dd-MMMM-yyyy");

		String result = sdf.format(d);
		System.out.println(result);
        
	}

}
