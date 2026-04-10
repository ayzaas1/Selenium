package com.qa.blaze.tests;

import com.qa.blaze.pages.BlazeMainPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class BlazeLoginTest extends BlazeTestBase{



    @Test
    @Parameters({"username","password"})
    public void loginFunctionality(String username, String password){

        BlazeMainPage blazeMainPage = new BlazeMainPage();
        blazeMainPage.clickLoginButton();





        BlazeLoginTest blazeLoginTest = new BlazeLoginTest();
        blazeLoginTest.loginFunctionality(username,password);


    }
}
