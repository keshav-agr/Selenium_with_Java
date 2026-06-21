package com.assignment.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginHioxTest {

	public static void main(String[] args) throws InterruptedException {
		
		//1. Opening Chrome browser and url
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.login.hiox.com/register?referrer=easycalculation.com");
		Thread.sleep(4000);
		
		//3. Printing page title
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		
		//4. Get Page Source and Source Length 
		String pageSource = driver.getPageSource();
		System.out.println("Page Source :" + pageSource);
		System.out.println("Page Source Length: " + pageSource.length());
		
		//5. Close the Browser
		driver.quit();
		
	}

}
