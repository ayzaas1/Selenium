package com.qa.bank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.BrowserUtils;

import java.time.Duration;

import static utils.Driver.driver;

public class BankCustomerPage {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    public BankCustomerPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#userSelect")
    WebElement customerSelectButton;
    @FindBy(xpath = "//button[.='Login']")
    WebElement loginButton;

    public void selectCustomerName(String customerName) {
        BrowserUtils.selectBy(customerSelectButton, customerName, "text");
        loginButton.click();
    }


    @FindBy(xpath = "//strong[contains(text(),' Welcome')]")
    WebElement welcomeMessage;

    public void validateWelcomeMessage(String customerName) {
        String actualMessage = welcomeMessage.getText();
        String expectedMessage = "Welcome " + customerName + " !!";
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @FindBy(xpath = "//button[@ng-click='deposit()']")
    WebElement depositButton;
    @FindBy(xpath = "//label[.='Amount to be Deposited :']/following::input")
    WebElement amountToBeDepositedButton;
    @FindBy(xpath = "//button[.='Deposit']")
    WebElement submitDepositButton;
    @FindBy(xpath = "//span[.='Deposit Successful']")
    WebElement successfulDepositMessage;

    public void validateDeposit(int amount) {
        depositButton.click();
        amountToBeDepositedButton.sendKeys(String.valueOf(amount));
        submitDepositButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(successfulDepositMessage));
        Assert.assertEquals(successfulDepositMessage.getText(), "Deposit Successful");
        String actualColor = successfulDepositMessage.getCssValue("color");
        String expectedColor = "rgba(255, 0, 0, 1)";
        Assert.assertEquals(actualColor, expectedColor);
    }

    @FindBy(xpath = "//button[@ng-click='withdrawl()']")
    WebElement withdrawalButton;
    @FindBy(xpath = "//label[.='Amount to be Withdrawn :']/following::input")
    WebElement amountToBeWithdrawnButton;
    @FindBy(xpath = "//button[.='Withdraw']")
    WebElement submitWithdrawButton;
    @FindBy(xpath = "//span[.='Transaction successful']")
    WebElement successfulWithdrawalMessage;


    public void validateWithdrawal(int amount) {
        withdrawalButton.click();
        amountToBeWithdrawnButton.sendKeys(String.valueOf(amount));
        submitWithdrawButton.click();
        wait.until(ExpectedConditions.visibilityOf(successfulWithdrawalMessage));
        Assert.assertEquals(successfulWithdrawalMessage.getText(), "Transaction successful");
        String actualColor = successfulWithdrawalMessage.getCssValue("color");
        String expectedColor = "rgba(255, 0, 0, 1)";
        Assert.assertEquals(actualColor, expectedColor);

    }

    @FindBy(xpath = "//button[@ng-click='transactions()']")
    WebElement transactionsButton;
    @FindBy(xpath = "//div[contains(text(),'Account Number : ')]/strong[2]")
    WebElement balanceButton;
    @FindBy(xpath = "//td[.='Credit']/preceding-sibling::td[1]")
    WebElement creditAmount;
    @FindBy(xpath = " //td[.='Debit']/preceding-sibling::td[1]")
    WebElement debitAmount;


    public void validateBalance() {
        int actualBalance = Integer.parseInt(balanceButton.getText());
        transactionsButton.click();
        wait.until(ExpectedConditions.visibilityOf(creditAmount));
        wait.until(ExpectedConditions.visibilityOf(debitAmount));
        int credit = Integer.parseInt(creditAmount.getText());
        int debit = Integer.parseInt(debitAmount.getText());
        int expectedBalance = credit - debit;
        Assert.assertEquals(actualBalance, expectedBalance);
    }
}
