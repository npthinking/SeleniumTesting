package com.KeyboardHandle;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyPreses {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://the-internet.herokuapp.com/key_presses");
		Thread.sleep(5000);
		
		Actions action = new Actions(driver);
		action.sendKeys(Keys.ENTER).perform();
		Thread.sleep(2000);
		action.sendKeys(Keys.SPACE).perform();
		Thread.sleep(2000);
		action.sendKeys(Keys.UP).perform();
		action.sendKeys(Keys.DELETE).perform();

	}

}
