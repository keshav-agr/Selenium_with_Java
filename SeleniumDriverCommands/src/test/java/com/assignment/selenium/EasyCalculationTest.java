package com.assignment.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EasyCalculationTest {

	public static void main(String[] args) throws InterruptedException {
		//Launching Edge Browser
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		//Opening URL
		driver.get("https://www.easycalculation.com/");
		Thread.sleep(3000);
		
		//Enter "Bangalore" in search Box using ID locator
		//driver.findElement(By.id("googleSearchId")).sendKeys("Bangalore");
		
		//Enter "Bangalore" in search box using Name locator
		driver.findElement(By.name("q")).sendKeys("Bangalore");
		Thread.sleep(3000);
		
		//Click Search btn using Xpath
		driver.findElement(By.xpath("//button[@class='search_button']"));
		Thread.sleep(2000);
		
		//Print Page Title
		System.out.println("Page Title: " + driver.getTitle());
		
		//4. Get Page Source and Source Length 
		String pageSource = driver.getPageSource();
		System.out.println("Page Source: " + pageSource);
		System.out.println("Page Source Length: " + pageSource.length());
				
		//5. Close the Browser
		driver.quit();
	}

}
