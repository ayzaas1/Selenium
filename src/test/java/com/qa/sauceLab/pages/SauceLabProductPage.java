package com.qa.sauceLab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.BrowserUtils;

import java.security.PublicKey;
import java.util.List;

import static utils.Driver.driver;

public class SauceLabProductPage {

    //--> DATA PROVIDER FOR VALIDATION OF THE PRODUCT INFORMATION
    /*
    1-Login Successfully username and password
    2-Have a logic to find all the titles and contains logic with if statement (break loop)
    3-Validate description contains specific keys(you can choose anything you want) and price
    4-Your test should run 6 times (for each product)
    NOTE:You should have 3 parameters
    NOTE:2 validations

     */
    public SauceLabProductPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='inventory_item_name ']/parent::a")
    List<WebElement> products;

    @FindBy(css = "div[data-test=inventory-item-name]")
    WebElement title;

    @FindBy(css = "div[data-test=inventory-item-price]")
    WebElement price;

    @FindBy(css = "div[data-test=inventory-item-desc]")
    WebElement description;

//    public String[] validateProducts(String expectedTitle) {
//        String price = "";
//        String description = "";
//        for (WebElement product : products) {
//            String title = product.findElement(By.cssSelector(".inventory_item_name")).getText();
//            if (title.equals(expectedTitle)) {
//                price = product.findElement(By.cssSelector(".inventory_item_price")).getText();
//                description = product.findElement(By.cssSelector(".inventory_item_desc")).getText();
//                break;
//            }
//        }
//        return new String[]{price, description};

//    }


    public void productInfo(String title, String price, String description) {
        for (WebElement product : products) {
            if (product.getText().contains(title)) {
                BrowserUtils.clickJS(driver, product);
                break;
            }
        }
        Assert.assertEquals(this.title.getText(),title);
        Assert.assertEquals(this.price.getText(),price);
        Assert.assertTrue(this.description.getText().contains(description));


    }


}


