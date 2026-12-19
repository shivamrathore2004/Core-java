package in.co.rays.exception;

public class TestVoter {

	public static void main(String[] args) {

		Voter v = new Voter();
		v.chekAge(15);

		try {
			v.chekAge(15);
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());

		}
	}

}
