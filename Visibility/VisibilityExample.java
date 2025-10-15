package com.Visibility;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.get("https://login.salesforce.com/?locale=in");
		
		WebElement username = driver.findElement(By.id("username"));
		boolean Display1=username.isDisplayed();
		System.out.println(Display1);
		username.sendKeys("TiveTech");
		
		WebElement password = driver.findElement(By.id("password"));
		boolean Display2=password.isDisplayed();
		System.out.println(Display2);
		password.sendKeys("Pass@1234");
		
		WebElement remember=driver.findElement(By.id("rememberUn"));
		
		Thread.sleep(3000);
		remember.click();
		boolean rem=remember.isSelected();
		System.out.println(rem);
		

	}

}
