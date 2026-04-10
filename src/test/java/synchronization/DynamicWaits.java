package synchronization;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class DynamicWaits {


    @Test
    public void implicitWaitSyntax() {
        WebDriver driver = new ChromeDriver();

        //waits for element to appear on page before throwing NoSuchElementException
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        //waits for the page load to complete
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

    }


    @Test
    public void explicitWaitSyntax() {
        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement element1 = driver.findElement(By.id("element ID"));
        wait.until(ExpectedConditions.elementToBeClickable(element1));


        wait.until(ExpectedConditions.elementToBeClickable(By.id("element2 ID")));
        WebElement element2 = driver.findElement(By.id("element2 ID"));


    }


    @Test
    public void fluentWaitSyntax() throws InterruptedException {

/*
EXPLICIT WAIT:
- applied to each web element
- you can provide timeout
- it can wait for specific condition


  wait 30, polling interval: 0.5 seconds (checks the condition every other 0.5 seconds)



FLUENT WAIT:
- applied to each web element
- you can provide timeout
- it can wait for specific condition
- it can ignore given exceptions
- you can set polling interval
 */

        WebDriver driver = new ChromeDriver();
        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(30))//total timeouts
                .ignoring(NoSuchElementException.class)//ignoring exception
                .ignoring(StaleElementReferenceException.class)//ignoring exception
                .pollingEvery(Duration.ofSeconds(1));  // the object//hoe often do we want to check the condition

        fluentWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//someXPAth")));


        //dynamic waits
        WebElement login = driver.findElement(By.cssSelector("some css locator"));

        // dynamic wait
        for (int i = 1; i <= 5; i++) {

            try {
                System.out.println("trying to click attempt # " + i);
                login.click();
                break;
            } catch (StaleElementReferenceException e) {
                Thread.sleep(1000);
            } catch (NoSuchElementException j) {
                System.out.println();
            }

        }
    }
}


