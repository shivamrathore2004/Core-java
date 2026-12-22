package in.co.rays.list;

import java.util.Stack;

// lifo last in first out 

public class TestStack {

	public static void main(String[] args) {

		Stack s = new Stack();

		for (char c = 'a'; c <= 'z'; c++) {

			s.push(c);
		}

		// System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.capacity());
		
	}

}
