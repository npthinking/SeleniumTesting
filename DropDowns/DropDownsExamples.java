package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownsExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		
		WebElement options = driver.findElement(By.id("course"));
		Select CourseName = new Select(options);
		List<WebElement> coursecount = CourseName.getOptions();
		System.out.println(coursecount.size());
		
		for(WebElement count:coursecount)
		{
			System.out.println(count.getText());
		
		}
		CourseName.selectByIndex(3);
		CourseName.selectByVisibleText("Javascript");
		
		
		

	}

}
