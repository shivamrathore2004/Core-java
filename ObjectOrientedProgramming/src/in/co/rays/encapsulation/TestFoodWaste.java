package in.co.rays.encapsulation;

public class TestFoodWaste {
	
	public static void main (String [] args ) {
		
		FoodWaste fw = new FoodWaste();
		
		fw.setFoodName("Burger");
		fw.setQuantityKg(5);
		fw.setPickupLocation("Sudama Nagar");  
		
		
		System.out.println("Food Name = " + fw.getFoodName());
		System.out.println("Food Quantity = " + fw.getQuantityKg());
		System.out.println("Pickup Location = " + fw.getPickupLocation());
		
		
		
	}
 
}
