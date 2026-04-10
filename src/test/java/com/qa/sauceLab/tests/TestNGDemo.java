package com.qa.sauceLab.tests;

import org.testng.annotations.*;

public class TestNGDemo {


    @Test(groups = {"checkoutTest", "bena"})
    public void loginTest() {
        System.out.println("This is login method");
    }

    @Test(groups = "checkoutTest")
    public void checkoutTest() {
        System.out.println("This is checkout method");
    }

    @Test(groups = {"smoke", "bena"})
    public void test1() {

    }

    @Test(groups = "smoke")
    public void test2() {

    }

    @Test(groups = "smoke")
    public void test3() {

    }

    @Test
    @Ignore
    public void searchTest() {
        System.out.println("This is search method");
    }

    @BeforeClass
    public static void beforeClass() {
        System.out.println("THIS IS BEFORE CLASS !!!!!!!!!!!!!!");
    }

    @BeforeMethod(groups = "bena")
    public void beforeMethod() {
        System.out.println("This is BEFORE METHOD");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("This is AFTER METHOD");
    }

    @AfterClass
    public static void afterClass() {
        System.out.println("THIS IS AFTER CLASS !!!!!!!!!!!!!!!");
    }
}



