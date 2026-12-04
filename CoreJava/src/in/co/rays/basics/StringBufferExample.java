package in.co.rays.basics;

public class StringBufferExample {

	public static void main(String[] args) {

		StringBuffer sb = new StringBuffer("Shivam");
		sb.append("Rathore");

		System.out.println("Length = " + sb.length());
		System.out.println("Capacity = " + sb.capacity());
		System.out.println("Character at = " + sb.charAt(2));
		System.out.println("Index of = " + sb.indexOf("Rathore"));
		System.out.println("Replace = " + sb.replace(0, 6, "Haa"));
		System.out.println(" Reverse : " + sb.reverse());

	}

}
