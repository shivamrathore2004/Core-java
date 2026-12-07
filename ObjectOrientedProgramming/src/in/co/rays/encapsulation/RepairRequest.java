package in.co.rays.encapsulation;

public class RepairRequest {

	private String deviceName;
	private String deviceBrand;
	private String problemDescription;
	private double repairCost;

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceBrand(String deviceBrand) {
		this.deviceBrand = deviceBrand;
	}

	public String getDeviceBrand() {
		return deviceBrand;

	}

	public void setProblemDescription(String problemDescription) {
		this.problemDescription = problemDescription;
	}

	public String getProblemDescription() {
		return problemDescription;
	}

	public void setRepairCost(double repairCost) {
		this.repairCost = repairCost;

	}
	
	public double getRepairCost() {
		return repairCost;
	}
}
