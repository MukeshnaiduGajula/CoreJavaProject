public class College {
	
	int numberOfDepartments = 10;
	long numberOfStudents = 1000;
	byte numberOfStaff = 30;
	double startingFee = 35000.00;
	
	public void admission() {
		System.out.println("Admission successfully completed");
	}
	
	public void exams() {
		System.out.println("exams are completed");
	}
	
	public static void main(String args[]) {
		
		College c = new College();
		System.out.println(c.numberOfDepartments);
		System.out.println(c.numberOfStudents);
		System.out.println(c.numberOfStaff);
		System.out.println(c.startingFee);
		
		c.admission();
		c.exams();
	}
	
}
