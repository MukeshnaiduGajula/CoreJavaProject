
public class Salary {
	public static void main(String[] args) {
		double employeeSalary = 10000;
		int noOfYearsEmployeWorked = 7;
		double bonus = employeeSalary*5/100;
		double totalSalary = employeeSalary+bonus;
		if(noOfYearsEmployeWorked >= 5) {
			System.out.println("employee is applicable for add on bonus to salary and total amount is :"+totalSalary);
		}
		else{
			
			System.out.println("not applicable for bonus");
		}
		
		
	}

}
