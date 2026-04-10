package com.qa.sauceLab.tests;

import com.qa.sauceLab.pages.SauceLabLoginPage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static utils.Driver.driver;

public class SauceLabLoginTest extends SauceLabTestBase {


    @Test(dataProvider = "positiveLogin", dataProviderClass = SauceLabTestData.class)
    public void validateHappyPathLogin(String username, String password, String title, String url) {
        SauceLabLoginPage sauceLabLoginPage = new SauceLabLoginPage(driver);
        sauceLabLoginPage.loginFunctionality(username, password);
        Assert.assertEquals(driver.getTitle(), title);
        Assert.assertEquals(driver.getCurrentUrl(),url);
    }


    @Test(dataProvider = "negativeLogin", dataProviderClass = SauceLabTestData.class)
    public void validateNegativeLogin(String username, String password, String expectedErrorMessage) {
        SauceLabLoginPage sauceLabLoginPage = new SauceLabLoginPage(driver);
        sauceLabLoginPage.loginFunctionality(username, password);
        Assert.assertEquals(sauceLabLoginPage.getErrorMessage(), expectedErrorMessage);

    }
}


