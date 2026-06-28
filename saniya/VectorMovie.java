package com.saniya;
import java.util.Vector;

public class VectorMovie {
	public static void main(String[] args) {
		Vector<String> movies = new Vector<>();
		movies.add("Dangal");
		movies.add("PK");
		movies.add("3 Idiots");
		movies.add("Bahubali");
		movies.add("Pushpa");
		movies.set(1, "RRR");
		System.out.println("final movie List:" + movies);
	}

}
