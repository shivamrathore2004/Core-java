package in.co.rays.basics;

public class ArraySecondLargest {
	public static void main(String[] args) {

		int arr[] = { 10, 50, 30, 80, 60 };
		int largest;
		int secondlargest;

		if (arr[0] > arr[1]) {
			largest = arr[0];
			secondlargest = arr[1];
		} else {
			largest = arr[1];
			secondlargest = arr[0];
		}

		for (int i = 2; i < arr.length; i++) {

			if (arr[i] > largest) {
				secondlargest = largest;
				largest = arr[i];

			}
			else if (arr[i]>secondlargest) {
				secondlargest=arr[i];
			}

		}
		System.out.println("Largest number = " + largest);
		System.out.println("Second largest number = " + secondlargest);

	}

}
