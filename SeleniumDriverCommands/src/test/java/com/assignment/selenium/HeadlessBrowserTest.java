package com.assignment.selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class HeadlessBrowserTest {
	@Test
	public void headlessTest() throws IOException, InterruptedException {
		//create chromeOptions object
		ChromeOptions options = new ChromeOptions();
		
		//Enable Headless Mode
		options.addArguments("--headless=new");
		
		//Launch Headless Chrome Browser
		WebDriver driver = new ChromeDriver(options);
		
		//Open URL
		driver.get("https://store.webkul.com");
		Thread.sleep(7000);
		
		//Print Page Title
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		
		//Take Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("Headless_Webkul.png");
		FileHandler.copy(sourceFile, destinationFile);
		System.out.println("Screenshot Taken Succesfully");
		Thread.sleep(3000);
		
		//close browser
		driver.quit();
	}
}
