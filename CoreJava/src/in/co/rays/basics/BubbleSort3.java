package in.co.rays.basics;

public class BubbleSort3 {
	public static void main (String [] args) {
		
		int arr[] = {3,8,9,7,5,4,2,1};
		int temp=0;
		
		for (int i=0; i< arr.length; i++) {
			
			for ( int j=i+1;j<arr.length;j++) {
				
				if(arr[j] < arr[i]) {
					
					temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
					
					
				}
				
			}
			
			System.out.println(arr[i]);
		}
		
		
	}

}
