package com.CSSselector;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		String URL = "https://www.facebook.com/";
		driver.get(URL);
		driver.manage().window().maximize();
		
		//1.tagname#id_value
		//driver.findElement(By.cssSelector("input#email")).sendKeys("TiveTech");
		
		//2. tagname.classname
		driver.findElement(By.cssSelector("input.inputtext")).sendKeys("LiveTech@1234");
		
		//3. tagname[attributr='value']
		driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("PASSWORD");
		
		//4. tagname.class[attribute='value']
		driver.findElement(By.cssSelector("button._42ft[name='login']")).click();
		

	}

}
