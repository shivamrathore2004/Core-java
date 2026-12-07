package in.co.rays.encapsulation;

public class TestRepairRequest {
	
	public static void main(String[] args) {
		
		RepairRequest rr = new RepairRequest();
		
		
		
		rr.setDeviceName("Mobile Phone");
		rr.setDeviceBrand("Apple");
		rr.setProblemDescription("Camera Not working");
		rr.setRepairCost(12000);
		
		System.out.println("Device Name is = " + rr.getDeviceName());
		System.out.println("Device Brand is = " + rr.getDeviceBrand());
		System.out.println("Problem = " + rr.getProblemDescription());
		System.out.println("Repair Cost is = " + rr.getRepairCost());
		
	}

}
