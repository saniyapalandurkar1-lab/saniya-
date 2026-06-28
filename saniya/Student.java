package com.saniya;

public class Student {
	
	Student() {
		System.out.println("Hello I'm Student");
	}
    Student(String name) {
    	System.out.println("Hello :" + name);
    }
    Student(int age){
    	System.out.println("Age :" + age);
    }
    public static void main(String[] args) {
    	Student obj1 = new Student();
    	Student obj2 = new Student("Saniya");
    	Student obj3 = new Student();
    }
}
