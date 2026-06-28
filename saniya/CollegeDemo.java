package com.saniya;
class College{
	String collegeName;
	College(String collegeName){
		this.collegeName = collegeName;
	}
}
class Department extends College{
	String departmentName;
	Department(String collegeName, String departmentName) {
		super(collegeName);
		this.departmentName = departmentName;
	}
	void display() {
		System.out.println("College Name:" + collegeName);
		System.out.println("Department Name:" + departmentName);

		
	}
}


public class CollegeDemo {
	public static void main(String[] args) {
		Department d = new Department("KDK College","Information Technology");
		d.display();
	}

}
