package in.co.rays.basics;

public class BubbleSort {

	public static void main(String[] args) {

		int arr[] = { 10, 5, 6, 7, 8, 9, 1, 2, 3, 4 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] < arr[i]) {
					temp = arr[j];
					arr[j]=arr[i];
					arr[i]= temp;

				}

			}
      System.out.println(arr[i]);
		}

	}

}
