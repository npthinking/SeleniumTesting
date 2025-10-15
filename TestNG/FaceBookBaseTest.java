package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class FaceBookBaseTest {
	public static WebDriver driver;
	String URL = "https://www.facebook.com/";

	@BeforeMethod
	public void applicationLunch()
	{
		driver = new ChromeDriver();
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}

	@AfterMethod
	public void appliactionClose()
	{
		//driver.close();
	}

}
