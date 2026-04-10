package alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/*
1. go to https://demo.guru99.com/test/delete_customer.php
2. enter any text, click Submit
3. get text of alert and print it
4. accept alert by clicking ok
5. get text of the new alert and print it
6. accept the alert
 */


public class AlertPractice {


    @Test
    public void deleteCustomer() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.navigate().to("https://demo.guru99.com/test/delete_customer.php");
        WebElement inputText = driver.findElement(By.xpath("//input[@name='cusid']"));
        inputText.sendKeys("Hello");
        WebElement submit = driver.findElement(By.xpath("//input[@name='submit']"));
        submit.click();
        Thread.sleep(400);
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
        Thread.sleep(400);
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
        Thread.sleep(3000);
        driver.quit();
    }


    @Test
    public void practiceAlerts() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");


        WebElement jsAlert = driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
        jsAlert.click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();

        Thread.sleep(1000);

        WebElement jsAlertConfirm = driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
        jsAlertConfirm.click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().dismiss();
        Thread.sleep(1000);

        WebElement jsPrompt = driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
        jsPrompt.click();
        System.out.println(driver.switchTo().alert().getText());
        Thread.sleep(1000);
        driver.switchTo().alert().sendKeys("hey");
        driver.switchTo().alert().accept();


        Thread.sleep(3000);
        driver.quit();
    }
}
