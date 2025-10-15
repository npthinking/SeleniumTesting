package com.KeyboardHandle;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoard {

	public static void main(String[] args) throws InterruptedException {
		//ChromeDriver driver = new ChromeDriver();
		System.setProperty("webdriver.edge.driver","C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://demoqa.com/text-box");
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.id("userName")).sendKeys("TiveTech");
		driver.findElement(By.id("userEmail")).sendKeys("TiveTech@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Jalgaon, Maharashtra-411057");
		
		Actions action = new Actions(driver);
//		action.keyDown(Keys.CONTROL);
//		action.sendKeys("a");
//		action.keyUp(Keys.CONTROL);
//		action.perform();
		
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		
		WebElement PermanentAddress = driver.findElement(By.id("permanentAddress"));
		action.sendKeys(Keys.TAB).perform();
		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		
		driver.findElement(By.id("submit")).click();
		
		

	}

}
