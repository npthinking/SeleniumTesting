package com.TestNG;

import org.testng.annotations.Test;

public class TestNGPriority {
	@Test(priority=1)
	public void DeleteEmploye()
	{
		System.out.println("DELETE Employe");
	}
	@Test(priority=2)
	public void AddEmploye()
	{
		System.out.println("ADD Employe");
	}
	@Test(priority=3)
	public void UpdateEmploye()
	{
		System.out.println("UPDATE Employe");
	}
	@Test(priority=4)
	public void SelectEmploye()
	{
		System.out.println("SELECT Employe");
	}
	@Test(priority=5)
	public void RetriveEmploye()
	{
		System.out.println("RETRIVE Employe");
	}

}
