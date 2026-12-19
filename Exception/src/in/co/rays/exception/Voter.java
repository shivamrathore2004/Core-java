package in.co.rays.exception;

public class Voter {

	public void chekAge(int age) {

		if (age >= 18) {
			System.out.println("You are eligible for vote");
		} else {
			throw new InvalidAgeException();
		}

	}

}
