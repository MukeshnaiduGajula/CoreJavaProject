package com.vedait.corejavaproject.oopsprograms;

public class TestEncapsulation {
	
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.setEmployeeId(123);
		emp.setEmployeeSalary(20000.00);
		emp.setMobileNumber(123456345);
		
		System.out.println(emp.getEmployeeId());
		System.out.println(emp.getEmployeeSalary());
		System.out.println(emp.getMobileNumber());
		
	}

}
