package in.co.rays.basics;

public class Array14 {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int found = 5;
		int count = 0;

		for (int i = 0; i < arr.length; i++) {

			if (found == arr[i]) {

				System.out.println("Number Found = " + arr[i]);
				count++;
			}

		}
		if (count == 0) {
			System.out.println("Number Not Found = " + -1);
		}
	}

}
