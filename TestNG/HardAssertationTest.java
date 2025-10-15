package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertationTest {
	@Test
	public void hardAssertation()
	{
		System.out.println("Hard assertation is passed ");
		Assert.assertEquals("A", "B");
		System.out.println("Hard assertation is passed ");
	}

}
