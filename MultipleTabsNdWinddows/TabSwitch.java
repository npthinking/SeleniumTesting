package com.MultipleTabsNdWinddows;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class TabSwitch {

	public static void main(String[] args) throws InterruptedException {
		// Browser activity-->
		//ChromeDriver driver = new ChromeDriver();
		System.setProperty("webdriver.edge.driver","C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		driver.get("https://www.flipkart.com/");
		String firstURL = driver.getTitle();
		System.out.println(firstURL);
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		
		driver.get("https://www.facebook.com/");
		String secondURL = driver.getTitle();
		System.out.println(secondURL);
		
		driver.switchTo().newWindow(WindowType.TAB); 
		
		driver.get("https://www.amazon.in/");
		String thirdURL = driver.getTitle();
		System.out.println(thirdURL);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://www.myntra.com/login");
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.meesho.com/");
		String meesho = driver.getTitle();
		System.out.println(meesho);
		
		
		Thread.sleep(5000);
		driver.quit();
		
		

	}

}
