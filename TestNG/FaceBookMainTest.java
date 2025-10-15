package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class FaceBookMainTest extends FaceBookBaseTest{
	
	@Test
	public void FaceBookTesting()
	{		
		WebElement UserName = driver.findElement(By.id("email"));
		UserName.sendKeys("9049736323");
		WebElement Password = driver.findElement(By.id("pass"));
		Password.sendKeys("Pass@1234");
		WebElement Login = driver.findElement(By.name("login"));
		Login.click();
	}

}
