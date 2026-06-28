package com.saniya;
import java.util.Scanner;
public class Program {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name");
		String name = sc.nextLine();
		System.out.println("Hello" + name);
		sc.close();
	}

}
