package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import static utils.Driver.driver;

public class Dropdowns {


    @Test
    public void dropdowns() {
        Driver.getDriver("chrome");
        driver.get("https://omayo.blogspot.com/");

        WebElement olderNewslette= driver.findElement(By.id("drop1"));
        BrowserUtils.selectBy(olderNewslette,"doc 3", "text");

        WebElement textArea = driver.findElement(By.cssSelector("#ta1"));
        textArea.sendKeys("hello");

        driver.close();
    }
}
