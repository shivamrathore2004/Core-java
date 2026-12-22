package in.co.rays.list;

import java.util.LinkedList;

public class TestLinkdlist {

	public static void main(String[] args) {

		LinkedList list = new LinkedList();

		list.add(5);
		list.add("Ram");
		list.add("Shyam");
		list.add(0, "Aam");
		list.addAll(list);

		System.out.println(list);

	}

}
