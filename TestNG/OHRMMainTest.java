package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMainTest extends OHRMBaseTest{
	
	@Test
	public void ORHRMTesting () throws InterruptedException
	{
		WebElement username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("Admin");		
		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("admin123");		
		WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
		login.click();
		//Thread.sleep(5);
		//driver.findElement(By.linkText("Logout")).click();
	}
	

}
