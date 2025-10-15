package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class OHRMBaseTest {
	
	WebDriver driver;
	
	String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@BeforeMethod
	public void applicationLunch()
	{
		driver = new ChromeDriver();
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	
	@AfterMethod
	public void applicationClose()
	{
		//driver.close();
		//driver.quit();
	}

}
