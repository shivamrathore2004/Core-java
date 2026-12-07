package in.co.rays.encapsulation;

public class TestPetAdoption {

	public static void main(String[] args) {

		PetAdoption pa = new PetAdoption();

		pa.setPetName("cherry");
		pa.setPetType("Male");
		pa.setAge(10);

		System.out.println("Pet Name is = " + pa.getPetName());
		System.out.println("Pet Type is = " + pa.getPetType());
		System.out.println("Pet Age is = " + pa.getAge());

	}

}
