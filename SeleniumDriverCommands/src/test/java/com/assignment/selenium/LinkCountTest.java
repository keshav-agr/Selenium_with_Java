package com.assignment.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;

public class LinkCountTest {
	
	@Test
	public void printAllLinks() {
		//Open Firefox browser
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		//open url 
		driver.get("https://www.easycalculation.com/index.php");
		
		//Find all links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		//Count all links
		System.out.println("Total links: " + links.size());
		
		//Print all links texts
		for (WebElement link : links) {
			System.out.println(link.getText());
		}
		
		//Close browser
		driver.quit();
	}

}
