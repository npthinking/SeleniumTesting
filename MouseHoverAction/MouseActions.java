package com.MouseHoverAction;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MouseActions {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.get("https://www.leanapplied.com/hrm/symfony/web/index.php/dashboard");
		
		driver.findElement(By.id("txtUsername")).sendKeys("JOSHI");
		driver.findElement(By.id("txtPassword")).sendKeys("Nandu@7899");
		driver.findElement(By.id("btnLogin")).click();
		
		String Error = "Invalid credentials";
		
		WebElement msg= driver.findElement(By.id("spanMessage"));
		String actual = msg.getText();
		System.out.println(actual);
		
		if (actual.equals(Error))
		{
			System.out.println("Login failed with invalid credentials.. please enter valid credentials");
		}
		else
		{
			System.out.println("Login successfull");
		}
		
		
		
		
		//Actions action = new Actions(driver);

	}

}
