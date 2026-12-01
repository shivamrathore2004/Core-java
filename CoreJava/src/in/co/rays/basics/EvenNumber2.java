package in.co.rays.basics;

public class EvenNumber2 {
	
	public static void main (String [] args) {
		int num = 10;
		int steps =0;
		
		while(num > 0) {
			if ( num % 2==0 ) {
			 num=num/2;
			 steps ++;
		} else {
			num=num-1;
			steps++;
		}
		}
		System.out.println(steps);
		
		
		
		
	}

}
