package com.ContextClick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String URL = "https://www.w3schools.com/TAgs/tryit.asp?filename=tryhtml5_ev_ondblclick";
		ChromeDriver driver = new ChromeDriver();
		driver.get(URL);
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		WebElement CopyText = driver.findElement(By.xpath("//button[text()='Double-click me']"));
		Actions action = new Actions(driver);
		action.moveToElement(CopyText).doubleClick().build().perform();

	}

}
