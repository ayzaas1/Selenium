package chechboxesAndRadioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Practice {
/*
1. go to https://the-internet.herokuapp.com/checkboxes
2. verify checkbox2 is selected using Assert
3. select checkbox1
4. verify checkbox1 is selected using Assert
 */

    @Test
    public void selectCheckbox() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/checkboxes");


        WebElement box2 = driver.findElement(By.xpath("//form/input/following::input"));
        Thread.sleep(1000);
        Assert.assertTrue(box2.isSelected());


        WebElement box1 = driver.findElement(By.xpath("//form/input/preceding::input"));
        box1.click();
        Thread.sleep(1000);
        Assert.assertTrue(box1.isSelected());

    }


    @Test
    /*
1. go to https://opensource-demo.orangehrmlive.com/
2. login
3. click on Recruitment
4. select the very first checkbox
5.
 */
    public void orangeHRM() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/");


        WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
        username.sendKeys("Admin");


        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys("admin123");


        WebElement loginButton = driver.findElement(By.cssSelector("div[class='oxd-form-actions orangehrm-login-action']"));
        loginButton.click();
        Thread.sleep(1000);


        WebElement recruitment = driver.findElement(By.xpath("//span[.='Recruitment']"));
        recruitment.click();
        Thread.sleep(3000);


//        WebElement check1 = driver.findElement(By.xpath("//div[@class='oxd-table-body']/div[1]//label"));
//        check1.click();


        List<WebElement> checkboxes = driver.findElements(By.xpath("//div[@class='oxd-table-body']/div//label"));
        for (WebElement checkbox : checkboxes) {
            checkbox.click();
            Thread.sleep(500);
        }
    }
}
