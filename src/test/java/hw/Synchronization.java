package hw;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import java.time.Duration;

import static utils.Driver.driver;


/*
Create MagentoTest2 class, make sure to use Explicit and Fluent waits throughout the test. Try not to use Thread.sleep():
1. go to https://magento.softwaretestingboard.com/
2. click on "What's New"
3. click on "Jackets" in "New in men's"
4. click on "Sort by" and select by price
5. click on "Style" and choose "Insulated"
6. click on "Color" and choose "Black"
7. click on "Sale" and choose "Yes"
8. choose any color and size of the product
9. add to cart
10. go to cart
11. proceed with checkout (provide all details: shipping, billing)
12. choose "Fixed" shipping method
13. click on "Place order"
14. verify "Thank you for your purchase!" text is there
 */


public class Synchronization {

    @Test
    public void synchronization() throws InterruptedException {
        Driver.getDriver("chrome");
        driver.get(" https://magento.softwaretestingboard.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //2
        WebElement whatsNew = driver.findElement(By.xpath("//a[@id='ui-id-3']/span"));
        whatsNew.click();
        //3
        WebElement menJackets = driver.findElement(By.xpath("//div[@class='categories-menu']//ul[2]//a[.='Jackets']"));
//        wait.until(ExpectedConditions.elementToBeClickable(menJackets));
        menJackets.click();
        //4
        WebElement sortBy = driver.findElement(By.cssSelector("#sorter"));
        BrowserUtils.selectBy(sortBy, "price", "value");
        //5
        WebElement style = driver.findElement(By.xpath("//div[contains(text(),'Style')]"));
        style.click();
        WebElement insulated = driver.findElement(By.xpath("//a[contains(text(),'Insulated')]"));
        insulated.click();
        //6
        WebElement color = driver.findElement(By.xpath("//div[contains(text(),'Color')]"));
        color.click();
        WebElement blackColor = driver.findElement(By.xpath("//div[@data-role='content']//div[@option-label='Black']"));
        blackColor.click();
        //7
        WebElement sale = driver.findElement(By.xpath("//div[.='Sale']"));
        sale.click();
        WebElement yesSale = driver.findElement(By.xpath("//div[.='Sale']//following::a[contains(text(),'Yes')]"));
        yesSale.click();
        //8
        WebElement sizeM = driver.findElement(By.xpath("//div[@id='option-label-size-143-item-168']"));
        sizeM.click();
        WebElement greenColor = driver.findElement(By.xpath("//div[@id='option-label-color-93-item-53']"));
        greenColor.click();

        //9


        Actions actions = new Actions(driver);
        WebElement item = driver.findElement(By.xpath("//div[@class='swatch-attribute size']"));
        BrowserUtils.scrollWithJS(driver, item);
        actions.moveToElement(item);
        WebElement addToCartButton = driver.findElement(By.xpath("//button[@title='Add to Cart']"));
        wait.until(ExpectedConditions.visibilityOf(addToCartButton));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        BrowserUtils.clickJS(driver, addToCartButton);


        //10
        Thread.sleep(2000);
        WebElement myCartButton = driver.findElement(By.xpath("//a[@class='action showcart']/span[.='My Cart']"));
        wait.until(ExpectedConditions.elementToBeClickable(myCartButton));
        BrowserUtils.clickJS(driver, myCartButton);

        //11
        WebElement checkOutButton = driver.findElement(By.cssSelector("#top-cart-btn-checkout"));
        checkOutButton.click();

        Thread.sleep(1000);
        Faker faker = new Faker();

//        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#customer-email")));
        WebElement email = driver.findElement(By.cssSelector("#customer-email"));
        email.sendKeys(faker.internet().emailAddress());

        WebElement firstName = driver.findElement(By.cssSelector("input[name='firstname']"));
        firstName.sendKeys(faker.name().firstName());

        WebElement lastName = driver.findElement(By.cssSelector("input[name='lastname']"));
        lastName.sendKeys(faker.name().lastName());

        WebElement streetAddress = driver.findElement(By.cssSelector("input[name='street[0]']"));
        streetAddress.sendKeys(faker.address().streetAddress());

        WebElement city = driver.findElement(By.cssSelector("input[name='city']"));
        city.sendKeys(faker.address().city());


        WebElement state = driver.findElement(By.cssSelector("select[name='region_id']"));
        BrowserUtils.selectBy(state, "Alaska", "text");

        WebElement zipCode = driver.findElement(By.cssSelector("input[name='postcode']"));
        zipCode.sendKeys(faker.address().zipCode());


        WebElement cellphone = driver.findElement(By.cssSelector("input[name='telephone']"));
        cellphone.sendKeys(faker.phoneNumber().cellPhone());

        WebElement fixedShipping = driver.findElement(By.cssSelector("input[name='ko_unique_2']"));
        fixedShipping.click();

        WebElement nextButton = driver.findElement(By.xpath("//span[.='Next']/.."));
        nextButton.click();

        WebElement placeOrderButton = driver.findElement(By.xpath("//span[.='Place Order']"));
        BrowserUtils.clickJS(driver, placeOrderButton);

        Assert.assertEquals("Thank you for your purchase!", driver.findElement(By.xpath("//span[contains(text(),'purchase')]")).getText());
    }
}
