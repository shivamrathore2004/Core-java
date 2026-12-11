package in.co.rays.constructor;

public class Student extends Person {

	private String rollNo;

	public Student(String name , int age ,String rollNo) {
		super(name,age);
		this.rollNo = rollNo;
		System.out.println("Roll No:" + rollNo);
	}

}
