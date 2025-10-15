package com.OopsConcepts;

public class OverLoadingMethod {
	
	public void add(int a, int b) {
		System.out.println(a+b);
	}
	
	public void add(int a, int b, int c) {
		System.out.println(a+b+c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ClassName objectName = new ClassName();
		OverLoadingMethod obj = new OverLoadingMethod();
		obj.add(10, 20);
		obj.add(2, 3, 5);

	}

}
