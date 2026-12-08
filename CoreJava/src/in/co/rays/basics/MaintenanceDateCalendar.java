package in.co.rays.basics;
import java.util.Calendar;
import java.util.Date;

public class MaintenanceDateCalendar {
	
	public static void main(String[] args) {
	
		Calendar c = Calendar.getInstance();
		
		c.setTime(new Date());
		
		for (int i = 1;i <=12; i++) {
			c.add(Calendar.DATE, 30);
			System.out.println(c.getTime());
			
		}
	}

}
