package com.utils;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {

            {"raghubn@gmail.com", "raghubn"},
            {"9880614548", "raghubn@123"},
            {"Wiprotechnologies", "1234567890"}

        };
    }
}