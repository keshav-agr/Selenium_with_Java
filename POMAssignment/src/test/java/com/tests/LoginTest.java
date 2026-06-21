package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.LoginPage;
import com.pages.DashboardPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() throws InterruptedException {

        Thread.sleep(3000);

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        Thread.sleep(3000);

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Login Failed"
        );

        System.out.println("Login Successful");
    }
}