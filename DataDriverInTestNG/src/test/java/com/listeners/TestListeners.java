package com.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.test.HollandLoginTest;
import com.utils.ScreenShotUtils;

public class TestListeners implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        ScreenShotUtils.takeScreenshot(
                HollandLoginTest.driver,
                result.getName());

        System.out.println("Test Failed");
    }
}