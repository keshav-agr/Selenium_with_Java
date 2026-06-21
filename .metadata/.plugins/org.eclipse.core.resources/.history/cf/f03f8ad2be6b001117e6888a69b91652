package com.Test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

public class TestListener 
{

	public void onTestFailure(ITestResult result) 
	{

		Object testClass = result.getInstance();
		WebDriver driver = ((HollandTest) testClass).getdriver();

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);

		try 
		{
			FileUtils.copyFile(src, new File("screenshots/" + result.getName() + ".png"));
		} catch (IOException e) 
		{
			e.printStackTrace();
		}

		System.out.println("Screenshot captured for failed test");
	}
}