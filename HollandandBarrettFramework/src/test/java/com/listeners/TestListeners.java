package com.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListeners implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "Test Failed : "
                + result.getName());

    }
}