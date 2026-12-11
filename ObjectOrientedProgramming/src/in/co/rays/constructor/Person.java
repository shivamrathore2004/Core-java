package in.co.rays.constructor;

public class Person {

	private String name;
	private int age;

	public Person() {
		System.out.println("Person Class Constructor");

	}

	public Person(String name) {
		this.name = name;
		System.out.println(name);
	}

	public Person(String name, int age) {
		this(name);
		this.age = age;
		System.out.println(age);

	}

}
