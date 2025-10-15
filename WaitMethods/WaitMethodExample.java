package com.WaitMethods;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitMethodExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		
		
		//Login validation-
		String ActualURL = driver.getTitle();
		System.out.println(ActualURL);
		
		String ExpectedURL = "OrangeHRM";
		
		if(ActualURL.equals(ExpectedURL))
		{
			System.out.println("Application Login succesfull.");
		}else
		{
			System.out.println("Login failed....try again");
		}
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
		
		driver.findElement(By.linkText("Logout")).click();

	}

}
