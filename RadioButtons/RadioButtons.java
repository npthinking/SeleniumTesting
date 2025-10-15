package com.RadioButtons;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shree\\eclipse-workspace\\CoreJava\\Browser\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.get("https://echoecho.com/htmlforms10.htm");
		Thread.sleep(3000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1400)");
		
		WebElement table=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
		List<WebElement>groupElements = table.findElements(By.name("group1"));
		System.out.println(groupElements.size());
		
		for(int i=0;i<groupElements.size();i++)
		{
			groupElements.get(i).click();
			for(int j=0;j<groupElements.size();j++)
			{
				String Elements =groupElements.get(j).getAttribute("value")+ "-->" + groupElements.get(j).getAttribute("checked");
				System.out.println(Elements);
			}
		}
		
		Thread.sleep(3000);
		driver.quit();
		

	}

}
