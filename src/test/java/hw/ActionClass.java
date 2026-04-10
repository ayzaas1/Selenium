package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Driver;

import java.time.Duration;
import java.util.List;

import static utils.Driver.driver;

public class ActionClass {
    /*
1. go to https://magento.softwaretestingboard.com/
2. hover over "Men"
3. hover over "Tops"
4. click on "Tees"
5. locate search field and search for "Jacket"
6. verify all 12 product names on page contain "Jacket"
     */


    @Test
    public void actions() {
        Driver.getDriver("chrome");
        driver.get("https://magento.softwaretestingboard.com/");

        Actions actions = new Actions(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement menButton = driver.findElement(By.xpath("//span[.='Men']"));
        actions.moveToElement(menButton).perform();
        wait.until(ExpectedConditions.elementToBeClickable(menButton));
        actions.clickAndHold(menButton);


        WebElement menTops = driver.findElement(By.xpath("//a[@id='ui-id-17']//span[.='Tops']/preceding-sibling::span"));
        actions.moveToElement(menTops).perform();


        WebElement mensTees = driver.findElement(By.xpath("//a[@id='ui-id-21']/span"));
        actions.moveToElement(mensTees).click(mensTees).perform();

        WebElement search = driver.findElement(By.cssSelector("#search"));
        search.sendKeys("Jacket" + Keys.ENTER);

        List<WebElement> names = driver.findElements(By.xpath("//strong//a[contains(text(),'Jacket')]"));
        for (WebElement name : names) {
            Assert.assertTrue(name.getText().contains("Jacket"));
            System.out.println(name.getText());
        }

        driver.quit();

    }
}
