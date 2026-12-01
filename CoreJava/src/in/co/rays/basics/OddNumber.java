package in.co.rays.basics;

public class OddNumber {
	public static void main (String [] args ) {
		int i;
		int count=0;
		
		for (i=1;i<=50;i++) {
			
			if(i%2!=0) {
				count++;
				
			}
		}
		
		System.out.println(count);
	}

}
