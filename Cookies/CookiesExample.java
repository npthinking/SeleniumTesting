package com.Cookies;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();

		Set<Cookie> cookie = driver.manage().getCookies();
		System.out.println(cookie.size());

		for(Cookie cookies:cookie)
		{
			System.out.println(cookies.getName()+" "+ cookies.getValue());
		}
		System.out.println("***************************************************");
		System.out.println(driver.manage().getCookieNamed("vh"));
		
		Cookie obj = new Cookie("My Cookyyy", "12344444");
		driver.manage().addCookie(obj);
		cookie = driver.manage().getCookies();
		System.out.println(cookie.size());
		
		
		System.out.println("***************************************************");
		
		for(Cookie cookies:cookie)
		{
			System.out.println(cookies.getName()+" "+ cookies.getValue());
		}
		
		driver.manage().deleteAllCookies();
		cookie = driver.manage().getCookies();
		System.out.println(cookie.size());

	}

}
