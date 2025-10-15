package com.TestNG;

import org.testng.annotations.Test;

public class TestNGGrouping {
	
	@Test(groups="sanity")
	public void TestCase1() 
	{
		System.out.println("Sanity Testing is successfull");
	}
	
	@Test(groups="regression")
	public void TestCase2()
	{
		System.out.println("Regression Testing is successfull");
	}
	
	@Test(groups="sanity, regression")
	public void TestCase3()
	{
		System.out.println("Both Sanity and regression is successfull");
	}

}
