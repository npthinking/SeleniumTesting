package com.OopsConcepts;

public class Person {
	String name = "Nitin";
	int age = 26;
	
	public void talk() {
		System.out.println("My name is: "+name);
		System.out.println("My age is: "+age);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person();
		p.talk();

	}

}
