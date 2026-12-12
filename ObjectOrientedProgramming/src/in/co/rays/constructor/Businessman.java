package in.co.rays.constructor;

public class Businessman extends Person {

	private double income;

	public Businessman() {
		System.out.println("Buisnessman Constructor");
	}

	public Businessman(String name, int age, double income) {
		super(name, age);
		this.income = income;
		System.out.println("Businessman Income:" + income);
	}
}
