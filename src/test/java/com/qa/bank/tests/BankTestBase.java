package com.qa.bank.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.Driver;

//import java.sql.DriverManager;
//import java.time.Duration;
//
//public class BankTestBase {
//
//
//    /*
//
//
//    1-TestBase is a class that we store our "SETUP AUTOMATION" and "TEAR DOWN(Closing page)"
//     */
//    public WebDriver driver;
//    private DriverManager Driver;
//
//    @BeforeMethod//it runs before each @Test annotation
//    public void setup() {
//        driver = Driver.getDriver("chrome");
//        driver.get(ConfigReader.readProperty("bank_url")); //config to hide data
//    }
//
//
//    @AfterMethod//it runs after each @Test Annotation
//    public void tearDown() {
////       Driver.closeDriver();// during the development(writing automation) just comment out to see the issues and tests
//    }
//}
