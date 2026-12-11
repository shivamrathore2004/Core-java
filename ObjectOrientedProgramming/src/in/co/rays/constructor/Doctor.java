package in.co.rays.constructor;

public class Doctor extends Person {

	private String registrationNo;

	public Doctor() {

		System.out.println("Doctor class Constructor");
	}

	public Doctor(String name, int age, String registrationNo) {
		super(name, age);
		this.registrationNo = registrationNo;
		System.out.println("RegistrationNo:" + registrationNo);
	}

}
