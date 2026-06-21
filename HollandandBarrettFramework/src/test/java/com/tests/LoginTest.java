package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.pages.HomePage;

@Listeners(com.listeners.TestListeners.class)

public class LoginTest {

    WebDriver driver;

    @DataProvider(name = "browserData")
    public Object[][] getData() {

        return new Object[][] {

            {"chrome"},
            {"edge"}

        };
    }

    @Test(dataProvider = "browserData")
    public void rewardsTest(String browser)
            throws InterruptedException {

        if(browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else {

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        }

        driver.manage().window().maximize();

        driver.get(
          "https://www.hollandandbarrett.com/");

        Thread.sleep(5000);

        HomePage home =
                new HomePage(driver);

        home.clickRewards();

        // Intentionally Fail
        Assert.assertEquals(
                driver.getTitle(),
                "Wrong Title");

        driver.quit();
    }
}