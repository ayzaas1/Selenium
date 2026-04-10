package com.qa.blaze.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.Driver;

public class BlazeTestBase {
    public WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriver driver = Driver.getDriver("chrome");
        driver.get(ConfigReader.readProperty("blaze_url"));
    }


    @AfterMethod
    public void tearDown() {
        Driver.closeDriver();
    }
}

