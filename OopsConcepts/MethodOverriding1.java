package com.OopsConcepts;

public class MethodOverriding1 {
	public void add(int a, int b) {
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverriding1 obj = new MethodOverriding1();
		obj.add(2, 3);
		MethodOverriding obj1 = new MethodOverriding();
		obj1.add(4, 5);

	}

}
