package in.co.rays.set;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestSortedSet {

	public static void main(String[] args) {

		SortedSet s = new TreeSet();

		s.add('c');
		s.add('u');
		s.add('a');
		s.add('a');
		s.add('h');

		System.out.println(s);

	}

}
