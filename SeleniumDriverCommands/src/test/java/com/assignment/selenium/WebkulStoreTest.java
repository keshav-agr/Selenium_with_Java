//THE PAGE CANNOT BE DISPLAYED
package com.assignment.selenium;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.io.FileHandler;

public class WebkulStoreTest {
	
	@Test

	public void countLinks() throws IOException, InterruptedException {
		//1. Opening Chrome browser
		WebDriver driver = new ChromeDriver();
		//2. Opening URL
		driver.manage().window().maximize();
		driver.get("https://store.webkul.com");
		Thread.sleep(2000);
		
		//Print Page Title
		System.out.println("Page Title: " + driver.getTitle());
				
		
		//Take Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("WebkulHomePage.png");
		FileHandler.copy(source, destination);
		System.out.println("Screenshot Taken Succesfully");
		
		//Find all the links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		//Count all links
		System.out.println("Total links: " + links.size());
						
		//Print all links texts
		for (WebElement link : links) {
			System.out.println("Link Text: " + link.getText());
		}
				
		//Close browser
		driver.quit();
	}

}








