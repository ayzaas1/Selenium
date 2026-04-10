package com.qa.bank.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.BrowserUtils;

import java.util.Arrays;
import java.util.List;

public class BankManagerPage {

    public BankManagerPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[@ng-class='btnClass1']")
    WebElement addCustomerButton;

    @FindBy(xpath = "//input[@ng-model='fName']")
    WebElement firstName;

    @FindBy(xpath = "//input[@ng-model='lName']")
    WebElement lastName;

    @FindBy(xpath = "//input[@ng-model='postCd']")
    WebElement zipCode;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement submitButton;


    @FindBy(css = "button[ng-class='btnClass3']")
    WebElement customerButton;

    @FindBy(tagName = "input")
    WebElement searchBar;

    @FindBy(xpath = "//td[@class='ng-binding']")
    List<WebElement> customerInformation;

    public void addCustomerFunctionality(WebDriver driver, String firstName, String lastName, String zipCode,
                                         String expectedMessage) throws InterruptedException {
        addCustomerButton.click();
        this.firstName.sendKeys(firstName);
        this.lastName.sendKeys(lastName);
        this.zipCode.sendKeys(zipCode);

        Thread.sleep(1000);

        submitButton.click();

        Alert alert = driver.switchTo().alert();
        Assert.assertTrue(alert.getText().contains(expectedMessage));
        alert.accept();

    }


    @FindBy(xpath = "//button[contains(@ng-click,'openAccount()')]")
    WebElement openAccount;

    @FindBy(css = "#userSelect")
    WebElement customerSelectButton;

    @FindBy(css = "#currency")
    WebElement currencySelectButton;


    @FindBy(xpath = "//button[.='Process']")
    WebElement processButton;


    public void checkOpenCustomerFunctionality(WebDriver driver, String customerName, String currency, String expectedMessage) throws InterruptedException {
        openAccount.click();
        BrowserUtils.selectBy(customerSelectButton, customerName, "text");
        BrowserUtils.selectBy(currencySelectButton, currency, "value");
        processButton.click();
        Alert alert = driver.switchTo().alert();
        Assert.assertTrue(alert.getText().contains(expectedMessage));
        alert.accept();
    }


    @FindBy(xpath = "//button[@ng-click='home()']")
    WebElement homeButton;

    public void clickHomeButton() {
        homeButton.click();
    }


    public void getCustomerInformationFunctionality(String customerName, String lastName, String zipCode) {
        customerButton.click();
        searchBar.sendKeys(customerName);

        List<String> expectedInformation = Arrays.asList(customerName, lastName, zipCode);
        for (int i = 0; i < customerInformation.size(); i++) {
            Assert.assertEquals(customerInformation.get(i).getText(),expectedInformation.get(i));
        }


    }

}
