package com.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGAssertions {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.easemytrip.com/");
    }

    @Test
    public void verifyAssertions() {

        String str1 = "MyAccount";
        String str2 = "My Booking";

        // assertEquals
        Assert.assertEquals(str1, "MyAccount");

        // assertNotEquals
        Assert.assertNotEquals(str1, str2);

        // assertTrue
        Assert.assertTrue(str1.equals("MyAccount"));

        // assertFalse
        Assert.assertFalse(str1.equals(str2));

        // assertNull
        String value1 = null;
        Assert.assertNull(value1);

        // assertNotNull
        String value2 = "TestNG";
        Assert.assertNotNull(value2);

        System.out.println("All Assertions Passed");
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }
}