
public class ControlStatementsEx {
	public static void main(String args[]) {
		int age = 20;
		
		if(age > 18) {
		
			System.out.println("Major");
		}
		else {
			System.out.println("Major");
		}
		char alphabet = ('b');
		if(alphabet == 'A' || alphabet =='a') {
			System.out.println("Vowel");
		}
		else {
			System.out.println("Consonent");
		}
		
		int marks = 73;
		
		if(marks >= 80 && marks <= 100) {
			System.out.println("A Grade");
		}else if(marks >= 70 && marks <= 75) {
			if (marks >= 75 && marks <= 80){
				System.out.println("B+ Grade");
			}	System.out.println("B Grade");
		}
			else if(marks >= 60 && marks <= 70) {
				System.out.println("C Grade");
			}
			else if(marks >= 50 && marks <= 60) {
				System.out.println("D Grade");
			}
			else if(marks >= 40 && marks <= 50) {
				System.out.println("E Grade");
			}
			else if(marks < 35) {
				System.out.println("Fail");
			}else {
				System.out.println("Wrong Marks");
			}
		System.out.println("Welcome to JFS");
	}
}