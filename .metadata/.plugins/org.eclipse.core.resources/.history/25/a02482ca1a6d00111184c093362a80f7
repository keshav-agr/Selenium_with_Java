package com.alerts_Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertsTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    @Test(priority = 1)
    public void simpleAlertTest() {

        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = driver.switchTo().alert();

        System.out.println(alert.getText());

        alert.accept();

        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, "You successfully clicked an alert");
    }

    @Test(priority = 2)
    public void confirmationAlertTest() {

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert alert = driver.switchTo().alert();
        
        System.out.println(alert.getText());

        alert.accept();

        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, "You clicked: Ok");
    }

    @Test(priority = 3)
    public void confirmationAlertDismiss() {

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert alert = driver.switchTo().alert();
        
        System.out.println(alert.getText());

        alert.dismiss();

        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, "You clicked: Cancel");
    }
    
    @Test(priority = 4)
    public void promptAlertTest() {

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = driver.switchTo().alert();
        
        System.out.println(alert.getText());

        alert.sendKeys("Hello Selenium");

        alert.accept();

        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(result, "You entered: Hello Selenium");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}