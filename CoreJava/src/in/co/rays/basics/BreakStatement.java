package in.co.rays.basics;

public class BreakStatement {
	public static void main (String[] args) {
		
		for(int i=0;i<10;i++) {
			
			if(i==6) {
				break;
			}
			System.out.println("number" + i);
		}
	}

}
