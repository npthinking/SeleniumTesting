package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertations {
	
	int a = 5;
	int b = 5;
	@Test
	public void AssertationTest()
	{
		//Assert.assertEquals(a, b, "Both are same values");
		//Assert.assertNotEquals(a, b, "Both are not equals");
		//Assert.assertTrue(a>10, "true");
		Assert.assertFalse(a>10, "false");
	}

}
