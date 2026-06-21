package com.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pages.RegisterPage;
import com.utils.ExcelUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RegisterTest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		System.out.println("Setup started");
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		System.out.println("chrome opened");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.login.hiox.com/register?referrer=easycalculation.com");
		System.out.println("url opened");
	}

    @DataProvider(name = "registerData")
    public Object[][] getData() throws Exception {
    	
    	return ExcelUtils.getData();
    }
    
    @Test(dataProvider = "registerData")
    public void registerUser(String name,String email,String password,String confirmPassword) {
    	

        RegisterPage rp = new RegisterPage(driver);

        rp.enterDisplayName(name);
        rp.enterEmail(email);
        rp.enterPassword(password);
        rp.enterConfirmPassword(confirmPassword);

        System.out.println("Data entered successfully");
    }
    
    @AfterMethod
    public void tearDown() {
    	driver.quit();
    }
}