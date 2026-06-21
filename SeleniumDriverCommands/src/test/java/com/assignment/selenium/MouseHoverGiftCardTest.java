package com.assignment.selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MouseHoverGiftCardTest {
	@Test
	public void giftCardTest() throws IOException, InterruptedException {
		//Launch Edge browser + maximise + open url
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(5000);
		
		//create actions class object
		Actions act = new Actions(driver);
		
		//Locate more menu
		WebElement moreMenu = driver.findElement(By.xpath("//span[normalize-space()='More']"));
		
		//Mouse hover on more
		act.moveToElement(moreMenu).perform();
		Thread.sleep(3000);
		
		//Click Gift Card
		driver.findElement(By.xpath("//span[normalize-space()='Gift Card']")).click();
		Thread.sleep(3000);
		
		//Get Page Title
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		
		//Validation
		Assert.assertTrue(title.length() > 0);
		System.out.println("Validation Passed");
		
		//Take Screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("GiftCardPage.png");
		FileHandler.copy(src, dest);
		System.out.println("Screenshot Taken Succesfully");
		
		//Close browser
		driver.quit();
	}
}
