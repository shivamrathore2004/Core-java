package in.co.rays.encapsulation;

public class PetAdoption {

	private String petname;
	private String pettype;
	private int age;

	public void setPetName(String petname) {
		this.petname = petname;

	}

	public String getPetName() {
		return petname;

	}
	
	public void setPetType(String pettype) {
		this.pettype = pettype;
	}
	
	public String getPetType() {
		return pettype;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public int getAge() {
		return age;
	}
}
