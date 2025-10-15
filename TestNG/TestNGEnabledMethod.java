package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnabledMethod {
	@Test(enabled=false)
	public void DeleteEmploye()
	{
		System.out.println("DELETE Employe");
	}
	@Test
	public void AddEmploye()
	{
		System.out.println("ADD Employe");
	}
	@Test
	public void UpdateEmploye()
	{
		System.out.println("UPDATE Employe");
	}
	@Test(enabled=false)
	public void SelectEmploye()
	{
		System.out.println("SELECT Employe");
	}
	@Test(enabled=false)
	public void RetriveEmploye()
	{
		System.out.println("RETRIVE Employe");
	}

}
