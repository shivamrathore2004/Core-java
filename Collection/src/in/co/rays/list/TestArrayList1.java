package in.co.rays.list;

import java.util.ArrayList;
import java.util.List;

public class TestArrayList1 {

	public static void main(String[] args) {

		List s = new ArrayList();

		s.add(0, "Abcd");
		s.add(1, "efg");
		s.add(2, "hij");
		s.add(3, 456);

		for (Object object : s) {

			if (object instanceof String) {
				System.out.println(object);
			}

		}

	}

}
