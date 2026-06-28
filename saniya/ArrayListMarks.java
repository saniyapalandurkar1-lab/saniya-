package com.saniya;
import java.util.ArrayList;

public class ArrayListMarks {
	public static void main(String[] args) {
		ArrayList<Integer> marks = new ArrayList<>();
		
		//Add 5 marks
		marks.add(75);
		marks.add(80);
		marks.add(65);
		marks.add(90);
		marks.add(85);
		
		marks.set(2, 70);
		
		System.out.println("final Marks list:" + marks);
		

	}

}
