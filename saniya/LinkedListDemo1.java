package com.saniya;
import java.util.LinkedList;

public class LinkedListDemo1 {
	public static void main(String[] args) {
		LinkedList<String> stations = new LinkedList<>();
		stations.add("Mumbai central");
		stations.add("New Delhi");
		stations.add("Pune Junction");
		stations.add("Chennai Central");
		stations.add("Howrah");
		
		stations.removeFirst();
		System.out.println("Updated station List:" + stations);
	}

}
