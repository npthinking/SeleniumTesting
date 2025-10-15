package com.ScreenShots;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShots {

	public static void main(String[] args) throws IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		//WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		//Syntax to take screenshot--
		// Full WebPage screenshot-->
//		File Screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(Screenshot, new File(".\\ScreenShots\\FaceBookHomePage.png"));
		
		//Method to take screenshot for any portion on WebPage-->
//		WebElement section = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]"));
//		File screenshot = section.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(screenshot, new File(".\\ScreenShots\\FaceBookTable.png"));
		
		//Method to take screenshot for any WebElement on WebPage-->
		
		WebElement obj = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[1]/div/img"));
		File screeshot = obj.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screeshot, new File(".\\ScreenShots\\FaceBookLogo.png"));
		
	}

}
