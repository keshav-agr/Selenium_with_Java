//THE PAGE CANNOT BE DISPLAYED
package com.assignment.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class AutomationPractiseTest {
	
	@Test
	public void verifyPageDetails() throws InterruptedException {
		//Launch Edge Browser
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		//Open URL
		driver.get("https://testautomationpractice.blogspot.com/index.php");
		Thread.sleep(3000);
		
		//Get PAGE title
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		System.out.println("Title Length: " + title.length());
		
		//Get current URL
		String currentURL = driver.getCurrentUrl();
		System.out.println("Current URL: " + currentURL);
		
		//Verify URL 
		if(currentURL.equals("http://automationpractice.com/index.php")) {
			System.out.println("URL Verification Passed");
		} else {
			System.out.println("URL Verification Failed");
		}
		
		//Get Page Source and its length
		String pageSource = driver.getPageSource();
		System.out.println("Page Source Length : " + pageSource.length());
		
		//Count total links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links: " + links.size());
		
		//Print All Links
		for(WebElement link : links) {
			System.out.println(link.getText());
			System.out.println("-------------");
		}
		
		//Close browser
		driver.quit();
	}

}
