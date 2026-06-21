package com.assignment.selenium;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class OpenCartParameter {
	@Test
	@Parameters("url")
	public void openCartTest(String url) throws Exception {
		//Launch chrome browser
		WebDriver driver = new ChromeDriver();
		//Maximise driver 
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//Open Url from testing.xml
		driver.get(url);
		//Get Page Title 
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		
		//Validation
		Assert.assertTrue(title.length() > 0, " Title is not displayed");
		
		//take screenshot 
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("OpenCartHomePage.png");
		FileHandler.copy(src, dest);
		System.out.println("Screenshot Captured Successfully");
		
		//Close browser
		driver.quit();
	}
}