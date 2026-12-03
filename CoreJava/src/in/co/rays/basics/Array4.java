package in.co.rays.basics;

public class Array4 {
	public static void main (String [] args ) {
		
		 int arr[] = {12, 45, 23, 67, 34};
		 
		 int min= arr[0]; 
		 
		 for(int i=1;i<arr.length;i++) {
			 if (arr[i] < min ) {
				 min = arr[i];
			 }
		 }
		 
		 System.out.println(" Minimum Number is " + min);
		
	}

}
