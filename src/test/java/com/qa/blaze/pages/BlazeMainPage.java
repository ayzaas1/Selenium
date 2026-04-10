package com.qa.blaze.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Driver;

import java.time.Duration;
import java.util.List;

import static utils.Driver.driver;

public class BlazeMainPage {

/*
1-Navigate to the "https://www.demoblaze.com/" from configuration.properties
2-Click SignUp button (main page)
3-Create SignUp Page and fill the information (username and password) (FROM Regression.xml) --> PArameter annotation
4-Create SignUp Test to validate the message "Sign up successful."
NOTE:Complete your TestBase class and comment out driver.quit for now
 */

    public BlazeMainPage() {
        PageFactory.initElements(Driver.driver, this);
    }

    @FindBy(css = "#signin2")
    WebElement signUpButton;


    @FindBy(css = "#login2")
    WebElement loginButton;


    @FindBy(xpath = "//a[@id='itemc']")
    List<WebElement> categories;


    public void clickSignUp() {
        signUpButton.click();
    }


    public void clickLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }


    public void chooseCategory(String chooseCategory) {
        for (WebElement category : categories) {
            if (category.getText().contains(chooseCategory)){
                category.click();
                break;
            }
        }
    }


}
