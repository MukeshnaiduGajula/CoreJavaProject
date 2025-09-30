public class VedaIT {
	
	int numberOfEmployess = 15;
	static byte numberOfTrainers = 10;
	long numberOfCourses = 7;
	
	public void registration() {
		System.out.println("Student registration comnpleted"); 
	}
	
	public void trainingDetails() {
		System.out.println("Java Full stack training");
	}
	
	public static void main(String args[]) {
		VedaIT v = new VedaIT();
		System.out.println(v.numberOfEmployess);
		
		System.out.println(numberOfTrainers);
		
		System.out.println(v.numberOfCourses);
		
		v.registration();
		v.trainingDetails();
	}

}
