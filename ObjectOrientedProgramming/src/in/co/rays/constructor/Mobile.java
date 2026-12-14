package in.co.rays.constructor;

public class Mobile {

	private String brand;
	private String model;
	private double price;

	public Mobile(String brand, String model, double price) {

		this.brand = brand;
		this.model = model;
		this.price = price;

		System.out.println("Mobile Brand is:" + brand);
		System.out.println("Mobile Model is:" + model);
		System.out.println("Mobile Price is:" + price);
	}

}
