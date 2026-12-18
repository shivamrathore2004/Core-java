package in.co.rays.exception;

public class LoginException extends RuntimeException {

	public LoginException() {
		super("user invalid");
	}

}
