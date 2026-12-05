package in.co.rays.basics;

public class TryEvery {
	public static void main ( String [] args ) {
		
		int arr[] = {1,2,3,4,5,6,7,8};
		int found=9;
		
	  for (int i=0; i < arr.length;i++) {
		  
		  if (found==arr[i]) {
			  System.out.println("Number Found = " + arr[i]);
			  
		  }
		  
		
	  }
	}

}
