package com.utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotUtils {

    public static void takeScreenshot(WebDriver driver,
                                      String testName) {

        try {

            if(driver == null) {
                System.out.println("Driver is null");
                return;
            }

            File src =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File dest =
                    new File("./Screenshots/"
                    + testName + ".png");

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot Saved");

        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}