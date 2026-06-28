package com.saniya;
class Person{
	String name;
	Person(String name){
		this.name = name;
	}
}
class student extends Person{
	String course;
	student(String name,String course){
		super(name);
		this.course = course;
	}
	void display() {
		System.out.println("Name:" + name);
		System.out.println("course:" + course);
	}
}

public class PersonDemo {
	public static void main(String[] args) {
		student s = new student("sohail","java");
		s.display();
	}

}
