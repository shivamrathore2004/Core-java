package in.co.rays.basics;

public class Array {

	public static void main(String[] args) {

		int arr[] = new int[10];
		arr[0] = 8;
		arr[1] = 5;
		arr[2] = 4;
		arr[3] = 2;

		System.out.println(arr.length);
		
		
		for (
				int a : arr) {
			System.out.println(a);
		}

	}

}
