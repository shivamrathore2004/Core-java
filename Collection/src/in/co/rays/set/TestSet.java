package in.co.rays.set;

import java.util.HashSet;
import java.util.Set;

// 1. set contain only unique elements
// 2. set contain only one null values
// 3. order of HashSet is not define 

public class TestSet {

	public static void main(String[] args) {

		Set s = new HashSet();

		s.add(null);
		s.add(null);
		s.add('a');
		s.add('f');
		s.add('c');
		s.add('d');
		s.add('e');
		s.add('t');
		s.add('a');
		s.add('a');
		s.add('a');

		System.out.println("Set: " + s);

	}

}
