package com.saniya;

public class ConstructorDemo {
	ConstructorDemo() {
		System.out.println("hello in constructor");
	}
	ConstructorDemo(String name) {
		System.out.println("hello in Constructor2" + name);
	}
	ConstructorDemo(int a) {
		System.out.println(a);
	}
    public static void main(String[] args) {
    	ConstructorDemo obj1 = new ConstructorDemo();
    	ConstructorDemo obj2 = new ConstructorDemo("saniya");
    	ConstructorDemo obj3 = new ConstructorDemo(33);
    }
}
