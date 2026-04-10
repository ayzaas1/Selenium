package exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.NoSuchElementException;

public class HandlingPopUp {


    @Test
    /*
    1. go to https://demoqa.com/modal-dialogs
    2. click on "Small Modal" button
    3. print "Modal Dialogs" text (throws exception)
    4. handle exception by closing modal pop up
    5. print "Modal Dialogs" text
     */

    public void testSmallModalPopUp() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demoqa.com/modal-dialogs");


        WebElement smallModalButton = driver.findElement(By.id("showSmallModal"));
        smallModalButton.click();

        Thread.sleep(1000);


        try {
            WebElement largeModalButton = driver.findElement(By.id("showLargeModal"));
            largeModalButton.click();
            System.out.println(largeModalButton.getText());
        } catch (ElementClickInterceptedException e) {
            e.printStackTrace();//shows the exception in console to be aware that the exception was thrown
//            System.out.println(e.getMessage());//or this one, it will not be red color, it will not be seen
            driver.findElement(By.id("closeSmallModal")).click();
            WebElement largeModalButton = driver.findElement(By.id("showLargeModal"));
            largeModalButton.click();
        }
    }

}

