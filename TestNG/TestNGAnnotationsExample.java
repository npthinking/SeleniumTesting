package com.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotationsExample {
	
	@Test
	public void test() {
		System.out.println("This is my first method");
	}
	
	@BeforeMethod
	public void BeforeMethod() {
		System.out.println("I will execute before every method");
	}
	
	@AfterMethod
	public void AfterMethod() {
		System.out.println("I will execute After every method");
	}
	
	
	@BeforeClass
	public void BeforeClass() {
		System.out.println("I will execute Before every class");
		
	}
	
	@AfterClass
	public void AfterClass() {
		System.out.println("I will execute After every class");
		
	}
	
	@BeforeTest
	public void BeforeTest() {
		System.out.println("I will execute before every test");
	}
	
	@AfterTest
	public void AfterTest() {
		System.out.println("I will execute After every test");
	}
	
	
	@BeforeSuite
	public void BeforeSuite() {
		System.out.println("I will execute before every Suite");
	}
	
	@AfterSuite
	public void AfterSuite() {
		System.out.println("I will execute after every Suite");
	}
		
		
	

}
