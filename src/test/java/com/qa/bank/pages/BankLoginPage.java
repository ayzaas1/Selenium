package com.qa.bank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BankLoginPage {

//constructor is a way to initialize your instance variables(belongs to class)
//Every page we create a CONSTRUCTOR

    public BankLoginPage(WebDriver driver) {
        //It means it will initialize the WebElements in this class (key example from car)
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[.='Home']")
    WebElement homeButton;

    @FindBy(tagName = "strong")
    WebElement header;

    @FindBy(xpath = "//button[.='Customer Login']")
    WebElement customerLogin;

    @FindBy(xpath = "//button[contains(@ng-click,'manager')]")
    WebElement managerLoginButton;

    public void checkLoginPageInformation(String expectedBankName) {
        Assert.assertTrue(homeButton.isDisplayed() && homeButton.isEnabled());
        Assert.assertEquals(header.getText(), expectedBankName);
        Assert.assertTrue(customerLogin.isDisplayed() && customerLogin.isEnabled());
//CTRL+D OR COMMAND+D=> to copy the line
//CTRL+SHIFT+uo/down=>to move up and down
//DO NOT PROVIDE values inside methods (provide in parameters)
        Assert.assertTrue(managerLoginButton.isDisplayed() && managerLoginButton.isEnabled());
    }

    public void clickBankManagerLoginButton() {
        managerLoginButton.click();

    }
    public void clickCustomerLoginButton(){
        customerLogin.click();
    }
    public void clickHomeButton(){
        homeButton.click();
    }

}
