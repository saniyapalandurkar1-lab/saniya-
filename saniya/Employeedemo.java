package com.saniya;
class Employee{
	private int employeeId;
	private String employeeName;
	private double salary;
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
}

public class Employeedemo {
	public static void main(String[] args) {
		Employee e = new Employee();
		e.setEmployeeId(101);
		e.setEmployeeName("saniya");
		e.setSalary(50000);
		
		System.out.println("Employee ID :" + e.getEmployeeId());
		System.out.println("Employee Name :" + e.getEmployeeName());
		System.out.println("Salary :" + e.getSalary());
	}

}
