package in.co.rays.encapsulation;

public class FoodWaste {

	private String foodName;
	private double qyantityKg;
	private String pickupLocation;

	public void setFoodName(String foodName) {
		this.foodName = foodName;

	}

	public String getFoodName() {
		return foodName;

	}

	public void setQuantityKg(double quantityKg) {
		this.qyantityKg = quantityKg;
	}

	public double getQuantityKg() {
		return qyantityKg;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getPickupLocation() {
		return pickupLocation;
	}

}
