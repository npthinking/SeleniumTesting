package com.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommands {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		
		//1.Get method - to navigate the URL
		driver.get("https://www.facebook.com/");
		
		//2. Maximize the windows
		driver.manage().window().maximize();
		
		//3. get title - to get the active title
		String title = driver.getTitle();
		System.out.println(title);
		
		//4. get current URL - to get the current opened URL on broswer
		String actual_url = driver.getCurrentUrl();
		System.out.println(actual_url);
		
		driver.findElement(By.id("email")).sendKeys("Automation");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[2]/div/input")).sendKeys("Pass");
		driver.findElement(By.linkText("Forgotten password?")).click();
		
		/*
		 * //5. get page source code - to read the HTML source code String code =
		 * driver.getPageSource(); //System.out.println(code);
		 * 
		 * //6. navigate.to()
		 * 
		 * driver.navigate().to("https://www.flipkart.com/"); Thread.sleep(3000);
		 * driver.navigate().back(); Thread.sleep(3000); driver.navigate().forward();
		 * Thread.sleep(3000); driver.navigate().refresh(); driver.close();
		 */
		

	}

}
