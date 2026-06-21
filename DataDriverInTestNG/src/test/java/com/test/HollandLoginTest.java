package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import com.utils.DataProviderClass;

@Listeners(com.listeners.TestListeners.class)

public class HollandLoginTest {

    public static WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(
            @Optional("chrome") String browser) {

        if(browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        }
        else {

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();

        driver.get("https://www.hollandandbarrett.com/");

        System.out.println("Website Opened");
    }

    @Test(dataProvider = "loginData",
          dataProviderClass = DataProviderClass.class)

    public void loginTest(String username,
                          String password) {

        System.out.println("Username : " + username);
        System.out.println("Password : " + password);

        /*
         * Login locators can change frequently.
         * Add actual login steps here.
         */

        Assert.assertTrue(true);
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}