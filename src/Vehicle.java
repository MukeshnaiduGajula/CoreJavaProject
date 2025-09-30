
public class Vehicle {
	static byte noOfTypes = 2;
	int totalVehiclesExisted = 100;
	static short totalTyresVehicles = 8;
	long noOfBrands = 1000;
	
	public void getVehicleTypes() {
		System.out.println("two types of vehicles exists");
	}
	public void getExistedVehicles() {
		System.out.println("hundred types of vehicles existed");
	}
	
	public static void main(String args[]) {
		System.out.println(noOfTypes);
		System.out.println(totalTyresVehicles);
		
		Vehicle v = new Vehicle();
		System.out.println(v.totalVehiclesExisted);
		System.out.println(v.noOfBrands);
		
		v.getVehicleTypes();
		v.getExistedVehicles();
		
	}

}
