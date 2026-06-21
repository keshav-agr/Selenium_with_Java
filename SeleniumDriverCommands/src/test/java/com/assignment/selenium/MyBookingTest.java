package com.assignment.selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MyBookingTest {
	@Test
	public void myBookingTest() throws IOException, InterruptedException {
		//Launch Edge browser + maximise + open url
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(3000);
		
		//click login signup
		driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']")).click();
		Thread.sleep(3000);
		
		//click on myBooking
		driver.findElement(By.xpath("//div[@class='_dropdownromenu drhvr']//span[@class='menuropos mybooking-roico']")).click();
		Thread.sleep(3000);
		
		//Enter Email ID
		driver.findElement(By.xpath("//input[@id='txtEmailNew']")).sendKeys("test@gmail.com");
		Thread.sleep(3000);
		
		//click continue
		driver.findElement(By.xpath("//input[@id='shwotp']")).click();
		Thread.sleep(3000);
		
		//Validation
		String title = driver.getTitle();
		System.out.println("Print title: " + title);
		Assert.assertTrue(title.length() > 0);
		System.out.println("Validation Passed");
		
		//Take Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("MyBookingPage.png");
		FileHandler.copy(src, dest);
		System.out.println("Screenshot Taken Succesfully");
		
		//close browser
		driver.quit();
	}

}
