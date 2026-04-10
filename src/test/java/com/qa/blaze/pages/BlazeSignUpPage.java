package com.qa.blaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.Driver;

import java.time.Duration;

import static utils.Driver.driver;

public class BlazeSignUpPage {


    public BlazeSignUpPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#sign-username")
    WebElement signUsername;

    @FindBy(css = "#sign-password")
    WebElement signPassword;


    @FindBy(xpath = "//button[.='Sign up']")
    WebElement confirmSignUp;


    public void signUpFunctionality(String username, String password, String expectedMessage){
        //Since the WebElement username is same with local element username(String)
        //I use this keyword. It refers the WebElement
        this.signUsername.sendKeys(username);
        this.signPassword.sendKeys(password);
        confirmSignUp.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        //Since there is a JS pop-up, I need to switch my driver
        Alert alert=driver.switchTo().alert();
        //To be able to getText from pop-up, we use getText method
        Assert.assertEquals(alert.getText(),expectedMessage);
        //We should click Ok button with alert.accept
        alert.accept();

    }

}
