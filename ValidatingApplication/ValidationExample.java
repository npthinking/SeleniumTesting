package com.ValidatingApplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		String expected_result = "Orange";
		String actual_result = driver.getTitle();
		System.out.println(expected_result);
		System.out.println(actual_result);
		
		//Verify with .equals method.
		if(actual_result.equals(expected_result)) {
			System.out.println("Both are same");
		}
		else
		{
			System.out.println("Both are not same");
		}
		
		//Verify with .equalsIgnoreCase method.
		if(actual_result.equalsIgnoreCase(expected_result)) {
			System.out.println("Both are same");
		}
		else
		{
			System.out.println("Both are not same");
		}
		
		
		//Verify with .contains method.
		if(actual_result.contains(expected_result)) {
			System.out.println("Both are same");
		}
		else
		{
			System.out.println("Both are not same");
		}
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		
		
	}

}
