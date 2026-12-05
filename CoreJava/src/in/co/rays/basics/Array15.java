
package in.co.rays.basics;

public class Array15 {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int found = 8;
		int index = -1;

		for (int i = 0; i < arr.length; i++) {

			if (found == arr[i]) {

				index = i;

				System.out.println(index);
			}

		}
		if (index == -1) {
			System.out.println("Number Not Found = " + -1);
		}
	}

}
