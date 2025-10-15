package com.ClassObjectMethodExample;

public class Students {
	
	int ID;
	String name;
	String course;
	int Fees;
	
	public void AboveMainMethod()
	{
		System.out.println(ID);
		System.out.println(name);
		System.out.println(course);
		System.out.println(Fees);
		
	}

	public static void main(String[] args) {
		Students s = new Students();
		s.ID=101;
		s.name="Nitin";
		s.course="SDET";
		s.Fees=35000;
		s.AboveMainMethod();
		
		Students s1 = new Students();
		s1.ID=201;
		s1.name="Patil";
		s1.course="FULL STACK";
		s1.Fees=45000;
		s1.BelowMainMethod();
		
		
		

	}
	
	public void BelowMainMethod()
	{
		System.out.println(ID);
		System.out.println(name);
		System.out.println(course);
		System.out.println(Fees);
		
	}

}
