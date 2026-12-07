package in.co.rays.encapsulation;

public class TestParkingSlot {
	
	public static void main (String [] args) {
		
		ParkingSlot ps = new ParkingSlot();
		
		ps.setvehicleType("TwoWheeler");
		ps.setSlotNumber("B-108");
		ps.setfloor(2);
		
		
		System.out.println("Vehicle Type = " + ps.getvehhicleType());
		System.out.println("Slot Number = " + ps.getSlotNumber());
		System.out.println("Floor = " + ps.getFloor());
		
		
	}

}
