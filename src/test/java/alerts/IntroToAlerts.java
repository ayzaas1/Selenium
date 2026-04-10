package alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class IntroToAlerts {


    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demoqa.com/alerts");
    }

    @AfterMethod
    public void cleanup() throws InterruptedException {
        Thread.sleep(40000);
        driver.quit();
    }


    @Test
    public void acceptAlertTest() throws InterruptedException {
            /*
    1. go to https://demoqa.com/alerts
    2. click on first "Click me" button
    3. accept alert: driver.switchTo().alert().accept();
     */

        WebElement accept = driver.findElement(By.cssSelector("#alertButton"));
        accept.click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();


    }


    @Test
    public void dismissAlertTest() {
        /*
    1. go to https://demoqa.com/alerts
    2. click on third "Click me" button
    3. dismiss alert: driver.switchTo().alert().dismiss();
     */


        WebElement dismiss = driver.findElement(By.cssSelector("#timerAlertButton"));
        dismiss.click();
        driver.switchTo().alert().dismiss();


    }


    @Test
    public void sendKeysAcceptAlertTest() {
         /*
    1. go to https://demoqa.com/alerts
    2. click on fourth "Click me" button
    3. enter your name in alert: driver.switchTo().alert().sendKeys("your name");
    4. accept alert: driver.switchTo().alert().accept();
     */


//        WebElement confirm = driver.findElement(By.cssSelector("#confirmButton"));
//        confirm.click();
//        driver.switchTo().alert().accept();


        WebElement prompt = driver.findElement(By.cssSelector("#promtButton"));
        prompt.click();
        driver.switchTo().alert().sendKeys("Aizada");
        driver.switchTo().alert().accept();

    }

}
