package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Driver;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static utils.Driver.driver;

public class  Locators3 {


    @Test
    public void demoQALinkText() throws InterruptedException {

        Driver.getDriver("chrome");
        driver.get("https://demoqa.com/links");

        WebElement home = driver.findElement(By.linkText("Home"));
        home.click();
        WebElement homes = driver.findElement(By.partialLinkText("Home"));
        homes.click();
        WebElement created = driver.findElement(By.linkText("Created"));
        created.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        List<WebElement> apiCallLinks = driver.findElements(By.xpath("//a[@href='javascript:void(0)']"));
        WebElement actualResponse = driver.findElement(By.cssSelector("#linkResponse"));
        List<String> expectedResponses = Arrays.asList(
                "Link has responded with staus 201 and status text Created",
                "Link has responded with staus 204 and status text No Content",
                "Link has responded with staus 301 and status text Moved Permanently",
                "Link has responded with staus 400 and status text Bad Request",
                "Link has responded with staus 401 and status text Unauthorized",
                "Link has responded with staus 403 and status text Forbidden",
                "Link has responded with staus 404 and status text Not Found");

        for (int i = 0; i < apiCallLinks.size(); i++) {
            apiCallLinks.get(i).click();
            wait.until(ExpectedConditions.textToBePresentInElement(actualResponse, expectedResponses.get(i)));
            String actualResponseText = actualResponse.getText();
            Assert.assertEquals(actualResponseText, expectedResponses.get(i));
            Thread.sleep(500);

        }

    }

}
