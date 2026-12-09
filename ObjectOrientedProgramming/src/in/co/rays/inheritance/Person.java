package in.co.rays.inheritance;

import java.util.Date;

public class Person {

	private String name;
	private String address;
	private Date dateOfBirth;

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAddress() {
		return address;
	}

	public void SetDateOfBirth(Date dateOfBirth) {

		this.dateOfBirth = dateOfBirth;

	}

	public Date getDateOfBirth() {
		return dateOfBirth;

	}

}
