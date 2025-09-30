
public class StaticMembersEx {
	
	static int id;
	static double fee;
	
	static {
		System.out.println("Static block execution staeted...");
		
		id = 100;
		fee = 100.088;

	}
	public static  void get() {
		System.out.println("Static method execution started.");

	}
	
	public static void main(String args[]) {
		System.out.println(id);
		System.out.println(fee);
		
		get();

	}

}
