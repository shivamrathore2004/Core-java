package in.co.rays.exception;

public class TestLoginException {

	public static void main(String[] args) {

		String login = "abc@gmail.com";
		try {
			if (login == "admin@gmail.com") {
				System.out.println("user found");

			} else {
				throw new LoginException();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
