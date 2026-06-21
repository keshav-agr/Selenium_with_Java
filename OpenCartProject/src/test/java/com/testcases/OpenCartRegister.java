package com.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.utilities.ExcelReader;

public class OpenCartRegister {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open URL
        driver.get(" http://demo.opencart.com/");

        // Verify Title
        String title = driver.getTitle();

        if(title.contains("Your Store"))
        {
            System.out.println("Title Verified");
        }
        else
        {
            System.out.println("Title Not Verified");
        }

        // Click My Account
        driver.findElement(By.linkText("My Account")).click();

        // Click Register
        driver.findElement(By.linkText("Register")).click();

        // Verify Register Account Page
        String pageText =
                driver.findElement(By.tagName("h1")).getText();

        if(pageText.equals("Register Account"))
        {
            System.out.println("Register Page Verified");
        }

        // Read Data From Excel

        String fname = ExcelReader.getData(1,0);
        String lname = ExcelReader.getData(1,1);
        String email = ExcelReader.getData(1,2);
        String phone = ExcelReader.getData(1,3);
        String pass = ExcelReader.getData(1,4);
        String cpass = ExcelReader.getData(1,5);

        // Fill Form

        driver.findElement(By.id("input-firstname"))
                .sendKeys(fname);

        driver.findElement(By.id("input-lastname"))
                .sendKeys(lname);

        driver.findElement(By.id("input-email"))
                .sendKeys(email);

        driver.findElement(By.id("input-telephone"))
                .sendKeys(phone);

        driver.findElement(By.id("input-password"))
                .sendKeys(pass);

        driver.findElement(By.id("input-confirm"))
                .sendKeys(cpass);

        // Privacy Policy Checkbox
        driver.findElement(By.name("agree")).click();

        // Continue Button
        driver.findElement(By.xpath("//input[@value='Continue']"))
                .click();

        System.out.println("Registration Completed");

        driver.quit();
    }
}