public class School {
	byte noOfCampuses = 2;
	short noOfBranches = 10;
	int noOfTeachers = 50;
	long noOfStudents = 1000;
	public void admission() {
		System.out.println("admission completed");
	}
	public void exams() {
		System.out.println("exams completed");
	}
	public static void main(String args[]) {
		School s = new School();
		System.out.println(s.noOfCampuses);
		System.out.println(s.noOfBranches);
		System.out.println(s.noOfTeachers);
		System.out.println(s.noOfStudents);
		s.admission();
		s.exams();
		
	}

}
