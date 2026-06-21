package com.assignment.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	@Test(dataProvider = "LoginData")
	public void openCartTest(String username, String password) {
		//Launch Edge Browser + maximise + open url
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.opencart.com/");
		
		//Print username and password
		System.out.println("Username: " + username);
		System.out.println("Password: " + password);
		
		//close browser
		driver.quit();
	}
	//DataProvider Method
	@DataProvider(name = "LoginData")
	public Object[] getData() {
		Object data[][] = {
				{"admin" , "admin123"},
				{"user1" , "test123"},
				{"user2" , "pass123"}
		};
		
		return data;
	}

}
