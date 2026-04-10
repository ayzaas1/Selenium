package com.qa.blaze.tests;

import com.qa.blaze.pages.BlazeMainPage;
import com.qa.blaze.pages.BlazeSignUpPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.Driver;

import java.time.Duration;

public class BlazeSignUpTest extends BlazeTestBase {


    @Test
    @Parameters({"username", "password", "signUpMessage"})
    public void validateSignUp(String username, String password, String signUpMessage) {
        BlazeMainPage blazeMainPage = new BlazeMainPage();
        blazeMainPage.clickSignUp();

        BlazeSignUpPage blazeSignUpPage = new BlazeSignUpPage();
        blazeSignUpPage.signUpFunctionality(username, password, signUpMessage);







    }
}
