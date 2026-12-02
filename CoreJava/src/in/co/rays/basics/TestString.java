package in.co.rays.basics;

public class TestString {
	public static void main(String[] args) {

		String name = "Shivam Rathore";

		System.out.println(" String length is " + name.length());
		System.out.println(" 7th character is" + name.charAt(7));
		System.out.println(" 'Rat'index is " + name.indexOf("Rat"));
		System.out.println(" First 'a' position is " + name.indexOf('a'));
		System.out.println(" Last 'a' position is " + name.lastIndexOf('a'));
		System.out.println("'a'is replaced by 'b'" + name.replace('a', 'b'));
		System.out.println(" lowercase " + name.toLowerCase());
		System.out.println(" Uppercase " + name.toUpperCase());
		System.out.println(" Name starts with 'Shivam' " + name.startsWith("Shivam"));
        System.out.println(" Name ends with 'ore' " + name.endsWith("ore"));
        System.out.println(" Substring from index 4 " + name.substring(4));
        
	}

}
