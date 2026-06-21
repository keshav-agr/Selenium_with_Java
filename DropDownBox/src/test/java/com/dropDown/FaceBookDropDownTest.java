/*
 *Facebook has updated its registration page and no longer uses standard HTML select dropdowns. 
 *The old locators (id=day, id=month, id=year) are no longer available, 
 *so Selenium's Select class cannot be used directly on the current Facebook page.
 */
package com.dropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FaceBookDropDownTest {

    @Test
    public void dropdownTest() {

        // Launch Browser
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Facebook Registration Page
        driver.get("https://www.facebook.com/r.php");

        System.out.println("URL : " + driver.getCurrentUrl());
        System.out.println("Title : " + driver.getTitle());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {

            // Day Dropdown
            WebElement dayDropdown = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("Select Day")));

            Select day = new Select(dayDropdown);

            day.selectByIndex(5);
            System.out.println("Selected Day By Index : "
                    + day.getFirstSelectedOption().getText());

            day.selectByValue("10");
            System.out.println("Selected Day By Value : "
                    + day.getFirstSelectedOption().getText());

            day.selectByVisibleText("15");
            System.out.println("Selected Day By Visible Text : "
                    + day.getFirstSelectedOption().getText());

            List<WebElement> dayOptions = day.getOptions();

            System.out.println("Total Day Items : " + dayOptions.size());

            System.out.println("Day Dropdown Values:");
            for (WebElement option : dayOptions) {
                System.out.println(option.getText());
            }

            // Year Dropdown
            WebElement yearDropdown = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("year")));

            Select year = new Select(yearDropdown);

            year.selectByIndex(10);
            System.out.println("Selected Year By Index : "
                    + year.getFirstSelectedOption().getText());

            year.selectByValue("2000");
            System.out.println("Selected Year By Value : "
                    + year.getFirstSelectedOption().getText());

            year.selectByVisibleText("1995");
            System.out.println("Selected Year By Visible Text : "
                    + year.getFirstSelectedOption().getText());

            List<WebElement> yearOptions = year.getOptions();

            System.out.println("Total Year Items : " + yearOptions.size());

            System.out.println("Year Dropdown Values:");
            for (WebElement option : yearOptions) {
                System.out.println(option.getText());
            }

        } catch (Exception e) {

            System.out.println("Dropdown not found.");
            System.out.println("Current URL : " + driver.getCurrentUrl());
            System.out.println("Page Title : " + driver.getTitle());

            e.printStackTrace();
        }

        // Close Browser
        driver.quit();
    }
}