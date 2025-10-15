package com.MultipleTabsNdWinddows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.setProperty("webdriver.edge.driver","C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\msedgedriver.exe");
//		EdgeDriver driver = new EdgeDriver();
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.google.com/mail/u/0/#inbox");
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		
		WebElement help = driver.findElement(By.linkText("Help"));
		help.click();
		
		Set<String> child = driver.getWindowHandles();
		System.out.println(child);
		
		if(parent.equals(child)) {
			System.out.println("true");
		}else
		{
			System.out.println("false");
		}

	}

}
