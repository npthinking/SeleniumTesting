package com.ScrollDown;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
//		//Scenario1--> Scroll down by pixels		
//		js.executeScript("window.scrollBy(0, 500)", "");
//		Thread.sleep(3000);
//		js.executeScript("window.scrollBy(0, -500)", "");
		
//		//Scenario2--> Scroll down by visibility of element
//		
//		WebElement obj = driver.findElement(By.linkText("Forgot Password"));
//		js.executeScript("arguments[0].scrollIntoView();", obj);
		
		
//		//Scenario3--> Scroll down to botton of webPage
//		
//		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		//Scenario4--> Scroll to Horizontal of webPage (same as scenario2)
		
		

	}

}
