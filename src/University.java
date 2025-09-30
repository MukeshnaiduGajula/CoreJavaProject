
public class University {
	
	public void getDetails() {
		System.out.println("It is JNTU university");
	}

class College1 extends University {
	
	int numberOfStudents = 1000;
	long numberOfDepartments = 50;
	
	public void getCollegeData() {
		System.out.println("ABC College Information");
		System.out.println("numberOfStudents");
		System.out.println("numberOfDepartments");
	}
}
	
class College2 extends University {
		
	int numberOfStudents = 500;
	long numberOfDepartments = 20;
	
		
		public void getCollegeData() {
			System.out.println("BBC HYD Main College Information");
			System.out.println("numberOfStudents");
			System.out.println("numberOfDepartments");
	}
}
		
class College2Vizag extends College2 {
			
	int numberOfStudents = 100;
	long numberOfDepartments = 5;
				
		public void getCollegeData() {
			System.out.println("BBC Vizag Branch College Information");
			System.out.println("numberOfStudents");
			System.out.println("numberOfDepartments");
		}
	}
}