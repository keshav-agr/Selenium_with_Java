package com.utils;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtils {

    public static void captureScreenshot(WebDriver driver,
            String testName) {

        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File dest = new File(
                "./screenshots/" + testName + ".png");

        try {
            Files.copy(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}