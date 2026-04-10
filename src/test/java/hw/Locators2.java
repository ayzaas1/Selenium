package hw;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import java.time.Duration;
import java.util.List;

import static utils.Driver.driver;

public class Locators2 {


    @Test
    public void locators2() throws InterruptedException {


        Driver.getDriver("chrome");
        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.cssSelector("#user-name"));
        WebElement password = driver.findElement(By.cssSelector("#password"));
        WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));


        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//button[.='Add to cart']"));
        for (WebElement addToCartButton : addToCartButtons) {
            wait.until(ExpectedConditions.visibilityOf(addToCartButton));
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
            BrowserUtils.clickJS(driver, addToCartButton);
        }

        WebElement goToCartButton = driver.findElement(By.cssSelector("a[class='shopping_cart_link']"));
        BrowserUtils.clickJS(driver, goToCartButton);


        WebElement title = driver.findElement(By.cssSelector(".title"));
        Assert.assertEquals(title.getText(), "Your Cart");

        WebElement quantity = driver.findElement(By.cssSelector(".cart_quantity_label"));
        Assert.assertEquals(quantity.getText(), "QTY");

        WebElement description = driver.findElement(By.cssSelector(".cart_desc_label"));
        Assert.assertEquals(description.getText(), "Description");


        WebElement removeFleeceJacket = driver.findElement(By.cssSelector("#remove-sauce-labs-fleece-jacket"));
        BrowserUtils.clickJS(driver, removeFleeceJacket);


        WebElement checkOutButton = driver.findElement(By.cssSelector("#checkout"));
        BrowserUtils.clickJS(driver, checkOutButton);

        Thread.sleep(2000);

        WebElement firstName = driver.findElement(By.cssSelector("#first-name"));
        firstName.sendKeys("John");
        WebElement lastName = driver.findElement(By.cssSelector("#last-name"));
        lastName.sendKeys("Doe");
        WebElement zipCode = driver.findElement(By.cssSelector("#postal-code"));
        zipCode.sendKeys("12345");

        wait.until(ExpectedConditions.textToBePresentInElementValue(firstName, "John"));
        wait.until(ExpectedConditions.textToBePresentInElementValue(lastName, "Doe"));
        wait.until(ExpectedConditions.textToBePresentInElementValue(zipCode, "12345"));

        WebElement continueButton = driver.findElement(By.cssSelector("#continue"));
        BrowserUtils.clickJS(driver, continueButton);


        WebElement paymentInfo = driver.findElement(By.cssSelector("div[data-test='payment-info-label']"));
        Assert.assertEquals(paymentInfo.getText(), "Payment Information:");

        WebElement shippingInfo = driver.findElement(By.cssSelector("div[data-test='shipping-info-label']"));
        Assert.assertEquals(shippingInfo.getText(), "Shipping Information:");

        WebElement priceTotal = driver.findElement(By.cssSelector("div[data-test='total-info-label']"));
        Assert.assertEquals(priceTotal.getText(), "Price Total");

        WebElement total = driver.findElement(By.cssSelector(".summary_total_label"));
        Assert.assertTrue(total.getText().contains("86.35"));


        WebElement finish = driver.findElement(By.cssSelector("#finish"));
        finish.click();

        WebElement checkOutTitle = driver.findElement(By.cssSelector("span[class='title']"));
        Assert.assertEquals(checkOutTitle.getText(),"Checkout: Complete!");

        Thread.sleep(3000);
        driver.quit();

    }
}



