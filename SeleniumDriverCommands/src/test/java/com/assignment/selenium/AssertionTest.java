package com.assignment.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest {
	@Test
	public void assertionTest() throws InterruptedException {
		//Launch Edge browser + maximise + open url
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(3000);
		
		//Given Strings
		String string1 = "MyAccount";
		String string2 = "MyBooking";
		String string3 = null;
		
		//assertEquals
		Assert.assertEquals(string1, "MyAccount");
		System.out.println("assertEquals Passed");
		
		//ASSERT NOTEQUAL
		Assert.assertNotEquals(string1, string2);
		System.out.println("assertNotEqual Passed");
		
		//assertTrue
		Assert.assertTrue(string1.equals("MyAccount"));
		System.out.println("assertTrue Passed");
		
		//assertFalse
		Assert.assertFalse(string1.equals(string2));
		System.out.println("assertFalse Passed");
		
		//assertNull
		Assert.assertNull(string3);
		System.out.println("assertNull Passed");
		
		//assertNotNull
		Assert.assertNotNull(string1);
		System.out.println("assertNotNull Passed");
		
		//close browser
		driver.quit();
	}

}
