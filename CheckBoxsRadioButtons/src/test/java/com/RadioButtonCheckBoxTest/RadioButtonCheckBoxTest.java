package com.RadioButtonCheckBoxTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RadioButtonCheckBoxTest {

    WebDriver driver;

    @Test
    public void testCheckboxRadio() {

        WebDriver driver = new ChromeDriver();

        driver.get("D:\\Assignments\\CheckBoxsRadioButtons/RadioButtons.html");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());

        // Find Checkboxes

        List<WebElement> checkboxes =
                driver.findElements(By.xpath("//input[@type='checkbox']"));

        System.out.println("Total Checkboxes = "
                + checkboxes.size());

        // Select checkbox one by one

        for(WebElement cb : checkboxes) {

            cb.click();

            System.out.println("Checkbox Selected");

        }

        // Find Radio Buttons

        List<WebElement> radios =
                driver.findElements(By.xpath("//input[@type='radio']"));

        System.out.println("Total Radio Buttons = "
                + radios.size());

        // Select radio button one by one

        for(WebElement rb : radios) {

            rb.click();

            System.out.println("Radio Button Selected");

        }

        driver.quit();
    }
}