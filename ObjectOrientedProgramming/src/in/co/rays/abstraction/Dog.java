package in.co.rays.abstraction;

public class Dog implements Animal {

	@Override
	public void eat() {
		System.out.println("Dog is Eating");

	}

	@Override
	public void sound() {
		System.out.println("Dog is Barking");

	}

}
