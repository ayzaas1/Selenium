package seleniumLocators;

/*
    1. go to https://magento.softwaretestingboard.com/
    2. search 'Pants', hit enter
    3. choose size 32, color gray of 'Caesar Warm-Up Pant'
    4. click on 'Add to Cart'
    5. go to cart

    REQUIREMENT: YOU MUST USE XPATH WITH METHODS: TEXT, CONTAINS, STARTS-WITH
 */


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPathMethods {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://magento.softwaretestingboard.com/");

        WebElement searchBar = driver.findElement(By.xpath("//input[contains(@id, 'sear')]"));
        searchBar.sendKeys("pants" + Keys.ENTER);

        WebElement pantsSize = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../..//div[text()='32']"));
        pantsSize.click();

        WebElement pantsColor = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../../..//div[@aria-label='Black']"));
        pantsColor.click();

        WebElement addtoCartButton = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../../..//button[@title='Add to Cart']"));
        addtoCartButton.click();

        Thread.sleep(2000);

        WebElement goToCart = driver.findElement(By.xpath("//a[contains(text(), 'shopping cart')]"));
        goToCart.click();
    }
}
