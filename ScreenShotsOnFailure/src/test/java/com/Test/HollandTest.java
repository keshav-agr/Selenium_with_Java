package com.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Listeners
public class HollandTest {

	WebDriver driver;

	@Parameters("browser")
	@BeforeMethod
	public void setup(String browser) 
	{
		//Launch chrome Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Open URL
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hollandandbarrett.com/");
	}
	
	@Test
	public void loginTest(String username, String password) throws InterruptedException 
	{
		//Accept cookies (if visible)
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Accept')]")).click();
        } catch (Exception e) {}
    

       //Click Login / Account
       driver.findElement(By.xpath("//span[contains(text(),'Account')]")).click();

       //Enter Username
       driver.findElement(By.name("email")).sendKeys(username);

       //Enter Password
       driver.findElement(By.name("password")).sendKeys(password);

       //Click Sign In
       driver.findElement(By.xpath("//button[contains(text(),'Sign In')]")).click();
       
       Thread.sleep(3000);

       //Hard Assert (Force failure)
       Assert.assertTrue(false, "Forcing failure to test screenshot");

       //Click Rewards (won’t execute due to failure)
       driver.findElement(By.xpath("//span[contains(text(),'Rewards')]")).click();
	}

	// DataProvider
	@DataProvider(name = "loginData")
	public Object[][] getData() 
	{
		return new Object[][] { { "testuser@gmail.com", "wrongpassword" } };
	}

	@AfterMethod
	public void tearDown() 
	{
		driver.quit();
	}

	public WebDriver getdriver() {
		return null;
	}
}