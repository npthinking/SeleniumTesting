package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestNG {
	
	@DataProvider(name="LoginData")
	public Object[][] getData()
	{
		return new Object[][]
				{
			{"Nitin", "Patil"},
			{"Patil", "Bike"},
			{"Work", "Atos"},
			{"Admin", "admin123"}
				};
				
	}
				@Test(dataProvider="LoginData")
				public void LoginTest(String Username, String Password)
				{
					System.out.println("Username"+Username+""+"Password"+Password);
					ChromeDriver driver = new ChromeDriver();
					driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
					driver.manage().window().maximize();
					driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
					
					WebElement user = driver.findElement(By.name("username"));
					user.sendKeys(Username);
					WebElement pass = driver.findElement(By.name("password"));
					pass.sendKeys(Password);
					WebElement login = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
					login.click();
				}
	}


