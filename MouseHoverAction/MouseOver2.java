package com.MouseHoverAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver2 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://practice.expandtesting.com/hovers");
		
		WebElement user1=driver.findElement(By.xpath("//*[@id=\"core\"]/div/div/div[1]/img"));
		Actions action = new Actions(driver);
		
		action.moveToElement(user1).build().perform();
		
		WebElement profile = driver.findElement(By.linkText("View profile"));
		System.out.println(profile.getText());
		

	}

}
