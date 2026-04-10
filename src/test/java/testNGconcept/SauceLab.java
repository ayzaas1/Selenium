package testNGconcept;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SauceLab {


    @Test
    public void validateHappyPathLogin() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("visual_user");


        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("secret_sauce");


        WebElement login = driver.findElement(By.id("login-button"));
        login.click();

        Thread.sleep(3000);

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(expectedURL, actualURL);


        String actualTitle = driver.getTitle();
        String expectedtitle = "Swag Labs";
        Assert.assertEquals(expectedtitle, actualTitle);

        Thread.sleep(3000);
        driver.quit();
    }

    @Test
    public void validateLoginErrorMessage() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("visual_user");


        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("incorrectpassword");


        WebElement login = driver.findElement(By.id("login-button"));
        login.click();

        WebElement errorText = driver.findElement(By.xpath("//h3"));
        Assert.assertEquals(errorText.getText(), "Epic sadface: Username and password do not match any user in this service");

        Thread.sleep(3000);
        driver.quit();
    }

    /*
1-Navigate to website https://www.saucedemo.com/
2-Login Successfully with username and password
3-Store all the elements and validate there are 6 items on the website (list.size method might help)
4-Loop through all items and once this element name is "Sauce Labs Bolt T-Shirt" then click and break
5-Validate the header "Sauce Labs Bolt T-Shirt"
6-Validate the description contains(heather gray)
7-Validate the price "$15.99"
8-Validate the Add to card is displayed and enabled on the page.
9-Quit
    */
    @Test
    public void validateProductInformation() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("visual_user");
        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        Thread.sleep(3000);

        List<WebElement> items = driver.findElements(By.xpath("//a/following::img[@class='inventory_item_img']"));
        for (WebElement item : items) {
            //validation of size
            Assert.assertEquals(items.size(), 6);
            //Sauce Labs Bolt T-Shirt
            if (item.getDomAttribute("alt").equals("Sauce Labs Bolt T-Shirt")) {
                item.click();
                break;
            }
        }

        WebElement header = driver.findElement(By.xpath("//div[@class='inventory_details_name large_size']"));
        String actualHeader = header.getText();
        String expectedHeader = "Sauce Labs Bolt T-Shirt";
        Assert.assertEquals(actualHeader, expectedHeader);

        Thread.sleep(1000);

        WebElement description = driver.findElement(By.xpath("//div[contains(text(),'heather gray')]"));
        String actualDes = description.getText();
        Assert.assertTrue(actualDes.contains("heather gray"));

        Thread.sleep(1000);

        WebElement price = driver.findElement(By.xpath("//div[@class='inventory_details_price']"));
        String actualPrice = price.getText();
        String expectedPrice = "$15.99";
        Assert.assertEquals(actualPrice, expectedPrice);


        WebElement addToCart = driver.findElement(By.xpath("//button[@id='add-to-cart']"));
        Assert.assertTrue(addToCart.isDisplayed() && addToCart.isEnabled());
        addToCart.click();


    }

    @Test

    public void validateOrderFunctionality() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.cssSelector("#user-name"));
        username.sendKeys("standard_user");
        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));
        loginButton.click();
        List<WebElement> allProducts = driver.findElements(By.cssSelector(".inventory_item_name"));
        Assert.assertEquals(allProducts.size(), 6);
        for (WebElement product : allProducts) {
            if (product.getText().equals("Sauce Labs Bolt T-Shirt")) {
                product.click();
                break;
            }
        }


        WebElement addToCartButton = driver.findElement(By.cssSelector("#add-to-cart"));
        Assert.assertTrue(addToCartButton.isDisplayed() && addToCartButton.isEnabled());

        addToCartButton.click();
/*
1-Click Add to Cart Button
2-Validate the cart shows 1
3-Click Cart Symbol
4-Validate the name of product "Sauce Labs Bolt T-Shirt"
5-Click checkout and fill the boxes
6-Validate total price "$17.27" and click Finish Button
7-Validate the message "Thank you for your order!"
 */


        WebElement oneItem = driver.findElement(By.xpath("//span[@class='shopping_cart_badge']"));
        String actualItems = oneItem.getText();
        String expectedItems = "1";
        Assert.assertEquals(actualItems, expectedItems);

        WebElement shoppingCart = driver.findElement(By.cssSelector(".shopping_cart_link"));
        Thread.sleep(1000);
        shoppingCart.click();

        WebElement header = driver.findElement(By.cssSelector(".inventory_item_name"));
        String actualHeader = header.getText();
        String expectedHeader = "Sauce Labs Bolt T-Shirt";
        Assert.assertEquals(actualHeader, expectedHeader);

        WebElement checkOut = driver.findElement(By.cssSelector("#checkout"));
        checkOut.click();


        Faker faker = new Faker();
        WebElement firstName = driver.findElement(By.cssSelector("#first-name"));
        firstName.sendKeys(faker.name().firstName());
        WebElement lastName = driver.findElement(By.cssSelector("#last-name"));
        lastName.sendKeys(faker.name().lastName());
        WebElement zip = driver.findElement(By.cssSelector("#postal-code"));
        zip.sendKeys(faker.address().zipCode());

        WebElement continueClick = driver.findElement(By.cssSelector("#continue"));
        continueClick.click();


        WebElement totalPrice = driver.findElement(By.cssSelector(".summary_total_label"));
        String actualTotal = totalPrice.getText();
        System.out.println(actualTotal);
        String expectedTotal = "Total: $17.27";
        Assert.assertEquals(actualTotal, expectedTotal);

        WebElement clickFinish = driver.findElement(By.cssSelector("#finish"));
        clickFinish.click();

        WebElement validateHeader = driver.findElement(By.cssSelector(".complete-header"));
        String actualFinal = validateHeader.getText();
        String expectedFinal = "Thank you for your order!";
        Assert.assertEquals(actualFinal, expectedFinal);
        Thread.sleep(2000);
        driver.quit();

    }
}


