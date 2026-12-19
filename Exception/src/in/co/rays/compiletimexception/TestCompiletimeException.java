package in.co.rays.compiletimexception;

public class TestCompiletimeException {

	public static void main(String[] args) {

		try {
			dad();
		} catch (Exception e) {

			System.out.println(e.getMessage());
			// e.printStackTrace();

		}

	}

	private static void dad() throws Exception {
		mom();

	}

	private static void mom() throws Exception {
		son();

	}

	private static void son() throws Exception {
		throw new Exception("Son Make a Mistake");
	}

}
