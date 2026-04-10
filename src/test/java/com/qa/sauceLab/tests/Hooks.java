package com.qa.sauceLab.tests;

import org.testng.annotations.*;

public class Hooks {

    @BeforeSuite
    public static void beforeSuit() {
        System.out.println("This is BEFORE SUIT!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @BeforeTest
    public static void beforeTest() {
        System.out.println("This is BEFORE TEST!!!!!!!!!!!!!!!!!!!!!!");
    }

    @AfterTest
    public static void afterTest() {
        System.out.println("This is AFTER TEST!!!!!!!!!!!!!!!!!!!!!!");
    }

    @AfterSuite
    public static void afterSuit() {
        System.out.println("This is BEFORE SUIT!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

}
