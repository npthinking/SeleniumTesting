package com.ValidatingApplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement username=driver.findElement(By.id("email"));
		WebElement password=driver.findElement(By.id("pass"));
		username.sendKeys("TiveTech");
		password.sendKeys("Pass@1234");
		
		String user=username.getAttribute("value");
		System.out.println("user_name is: "+user);
		
		String pass=password.getAttribute("value");
		System.out.println("user currently using the password: "+pass);
		

	}

}
