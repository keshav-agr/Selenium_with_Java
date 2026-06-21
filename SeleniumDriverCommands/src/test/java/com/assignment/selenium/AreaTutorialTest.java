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

public class AreaTutorialTest {
	@Test
	public void areaTutorialsTest() throws IOException, InterruptedException {
		//Launch Edge Browser + maximise + open url
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easycalculation.com/area/area-tutorial.php");
		Thread.sleep(3000);
		
		//click on area tutorial link
		driver.findElement(By.xpath("//a[normalize-space()='Tutorials']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='Area']")).click();
		Thread.sleep(3000);
		
		//Validation
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		Assert.assertTrue(title.contains("Area"),"Area Tutorials page is not opened");
		
		//Take Screenshot 
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("Area Tutorials.png");
		FileHandler.copy(src, dest);
		System.out.println("Screenshot Captured Successfully");
		
		//Close Browser
		driver.quit();
	}
}
