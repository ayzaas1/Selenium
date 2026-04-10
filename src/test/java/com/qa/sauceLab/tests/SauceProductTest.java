package com.qa.sauceLab.tests;

import com.qa.sauceLab.pages.SauceLabLoginPage;
import com.qa.sauceLab.pages.SauceLabProductPage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.ConfigReader;

import static utils.Driver.driver;

public class SauceProductTest extends SauceLabTestBase {

//    @Test(dataProvider = "productInfo", dataProviderClass = TestData.class)
//    public void validateProductInformation(String productTitle, String expectedPrice, String expectedKeyword) {
//        SauceLabLoginPage sauceLabLoginPage = new SauceLabLoginPage(driver);
//        sauceLabLoginPage.loginFunctionality(ConfigReader.readProperty("sauceLab_username"), ConfigReader.readProperty("sauceLab_password"));
//
//        SauceLabProductPage sauceLabProductPage = new SauceLabProductPage(driver);
//        String[] productDetails = sauceLabProductPage.validateProducts(productTitle);
//        String price = productDetails[0];
//        String keyword = productDetails[1];
//        Assert.assertEquals(price, expectedPrice);
//        Assert.assertTrue(keyword.contains(expectedKeyword));
//    }


    @Test(dataProvider = "productInfo", dataProviderClass = SauceLabTestData.class)
    public void validateProductInformation(String title, String price, String description) {
        SauceLabLoginPage sauceLabLoginPage = new SauceLabLoginPage(driver);
        sauceLabLoginPage.loginFunctionality(ConfigReader.readProperty("sauceLab_username"), ConfigReader.readProperty("sauceLab_password"));
        SauceLabProductPage sauceLabProductPage = new SauceLabProductPage(driver);
        sauceLabProductPage.productInfo(title, price, description);


    }

}
