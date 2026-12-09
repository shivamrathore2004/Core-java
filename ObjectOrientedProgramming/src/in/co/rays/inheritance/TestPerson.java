package in.co.rays.inheritance;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[] args) throws ParseException {

		Businessman bs = new Businessman();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		bs.setName("Rahul");
		bs.setAddress("Indore");
		bs.SetDateOfBirth(sdf.parse("2004-11-20"));
		bs.setIncome(120000);

		System.out.println("Businessman Name:" + bs.getName());
		System.out.println("Businessman Address:" + bs.getAddress());
		System.out.println("Businessman Dob:" + sdf.format(bs.getDateOfBirth()));
		System.out.println("Businessman Income:" + bs.getIncome());

		System.out.println("-------------------------");

		Doctor dr = new Doctor();

		dr.setName("Sandeep");
		dr.setAddress("Indore");
		dr.SetDateOfBirth(sdf.parse("1990-11-20"));
		dr.setRegistrationNo("454446");

		System.out.println("Doctor Name:" + dr.getName());
		System.out.println("Doctor Address:" + dr.getAddress());
		System.out.println("Doctor Dob:" + sdf.format(dr.getDateOfBirth()));
		System.out.println("Doctor RegistrationNo:" + dr.getRegistrationNo());

		System.out.println("-------------------------");
		
		Student s = new Student();
		
		s.setName("Shyam");
		s.setAddress("Indore");
		s.SetDateOfBirth(sdf.parse("2010-11-25"));
		s.setRollNo("SH54");
		s.setMarks(77);
		
		System.out.println("Student Name:" + s.getName());
		System.out.println("Student Address:" + s.getAddress());
		System.out.println("Student Dob:" + sdf.format(s.getDateOfBirth()));
		System.out.println("Student Rollno:" + s.getRollNo());
		System.out.println("Student Marks:" + s.getMarks());

	}

}
