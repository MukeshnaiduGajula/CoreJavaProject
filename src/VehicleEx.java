
public class VehicleEx {
	
	int number;
	double price;
	
	public VehicleEx() {
		System.out.println("non-parameterized constructor");
	}
	public VehicleEx(int id, double amount) {
		System.out.println("parameterized constructor");
		
		number = id;
		price = 2000.00;
	}
	
	public static void main(String args[]) {
		VehicleEx v = new VehicleEx();
		System.out.println(v.number);
		
		VehicleEx v1 = new VehicleEx(10, 2000.00);
		
		System.out.println(v1.number);
		System.out.println(v1.price);
		
	}
	public VehicleEx(float f, double l, char ch) {
		
	}

}
