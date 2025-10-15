package com.Collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		// List<Object> array_name = new ArrayList<>();
		List<Object> ar = new ArrayList<>();
		ar.add(40);
		ar.add("Nitin");
		ar.add(70.08);
		ar.add(56);
		
		
		for(int i=0;i<=3;i++) {
			System.out.println(ar.get(i));
		}
		System.out.println("**********************************");
		
		//for any size of array
		for (int i=0;i<ar.size();i++) {
			System.out.println(ar.get(i));
		}
		System.out.println("**********************************");
		
		//enhanced for looop
		for(Object nitin:ar) {
			System.out.println(nitin);
		}
		
		

	}

}
