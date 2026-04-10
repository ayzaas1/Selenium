package com.qa.sauceLab.tests;

import org.testng.annotations.DataProvider;

public class SauceLabTestData {

    @DataProvider(name = "positiveLogin")
    public Object[][] getPositiveLoginData() {

        return new Object[][]{
                {"standard_user", "secret_sauce", "Swag Labs", "https://www.saucedemo.com/inventory.html"},
                {"problem_user", "secret_sauce", "Swag Labs", "https://www.saucedemo.com/inventory.html"},
                {"performance_glitch_user", "secret_sauce", "Swag Labs", "https://www.saucedemo.com/inventory.html"},
                {"error_user", "secret_sauce", "Swag Labs", "https://www.saucedemo.com/inventory.html"},
                {"visual_user", "secret_sauce", "Swag Labs", "https://www.saucedemo.com/inventory.html"},
        };
    }

//-->DATA PROVIDER FOR NEGATIVE LOGIN
/*
1-Correct username and wrong password -->Epic sadface: Username and password do not match any user in this service
2-Correct username and empty password -->Epic sadface: Password is required
3-Empty username and correct password -->validate Message
4-Choose locked out user and correct password -->validate message
 */


    @DataProvider(name = "negativeLogin")
    public Object[][] getNegativeLoginData() {
        return new Object[][]{
                {"standard_user", "wrongPassword", "Epic sadface: Username and password do not match any user in this service"},
                {"standard_user", "", "Epic sadface: Password is required"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."}

        };
    }


    @DataProvider(name = "productInfo")
    public Object[][] getProductInfo() {
        return new Object[][]{
                {"Sauce Labs Backpack", "$29.99", "carry.allTheThings()"},
                {"Sauce Labs Bike Light", "$9.99", "Water-resistant"},
                {"Sauce Labs Bolt T-Shirt", "$15.99", "T-shirt"},
                {"Sauce Labs Fleece Jacket", "$49.99", "fleece "},
                {"Sauce Labs Onesie", "$7.99", "junior"},
                {"Test.allTheThings() T-Shirt (Red)", "$15.99", "Super-soft"}
        };
    }
}
