package in.co.rays.basics;

public class Array2 {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 5, 4, 6, 8 };
		int sum=0;

		for (int a: arr) {
			
			
			sum = sum + a;
		}
		System.out.println("Sum of Given Array is =" + sum);
		
		

	}

}
