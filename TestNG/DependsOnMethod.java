package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethod {
	
	@Test
	public void test1() 
	{
		System.out.println("Test 1 is successfull..");
		//Assert.fail("Login passed");
	}
	@Test(dependsOnMethods="test1")
	public void test2()
	{
		System.out.println("Test 2 is successfull..");
	}
	@Test(dependsOnMethods="test2")
	public void test3()
	{
		System.out.println("Test 3 is successfull..");
	}

}
