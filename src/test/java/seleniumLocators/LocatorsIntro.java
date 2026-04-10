package seleniumLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class LocatorsIntro {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("file:///C:/Users/ayzaa/Desktop/codeWiseWebsite.html");


        //LOCATOR ID:
        WebElement header = driver.findElement(By.id("codewise1"));
        String actualHeader = header.getText();
        String expected = "CodeWise Academy";
        System.out.println(actualHeader.equals(expected) ? "Header is passed" : "Header is failed");


//        //find and print the text of details2
//        WebElement details = driver.findElement(By.id("details2"));
//        System.out.println(details.getText());
//
//
//        //LOCATOR NAME:
//        WebElement firstName = driver.findElement(By.name("firstName"));
//        firstName.sendKeys("Aizada");
//        WebElement lastName = driver.findElement(By.name("lastName"));
//        lastName.sendKeys("Asanbekova");
//
//        WebElement phone = driver.findElement(By.name("phone"));
//        phone.sendKeys("11-22-333-4444");
//
//        WebElement address = driver.findElement(By.name("address1"));
//        address.sendKeys(" 2250, North Avenue");
//
//        WebElement city = driver.findElement(By.name("city"));
//        city.sendKeys("Chicago");
//
//        WebElement state = driver.findElement(By.name("state"));
//        state.sendKeys("Illinois");
//
//        WebElement postalCode = driver.findElement(By.name("postalCode"));
//        postalCode.sendKeys("60640");
//
//        WebElement userName = driver.findElement(By.name("userName"));
//        userName.sendKeys("aizada@gmail.com");
//
//
//        //LOCATOR ClassName
//        WebElement tools = driver.findElement(By.className("group_checkbox"));
//        System.out.println(tools.getText());


        WebElement javaBox = driver.findElement(By.id("cond1"));
        if (javaBox.isDisplayed() && javaBox.isEnabled() && !javaBox.isSelected()) {
           // Assert.assertTrue(javaBox.isDisplayed() && javaBox.isEnabled() && !javaBox.isSelected());
            javaBox.click();
        }

        WebElement javaBox2 = driver.findElement(By.id("cond3"));
        if (javaBox2.isDisplayed() && javaBox2.isEnabled() && !javaBox2.isSelected()) {
            javaBox2.click();
        }

        WebElement javaBox3 = driver.findElement(By.id("cond4"));
        if (javaBox3.isDisplayed() && javaBox3.isEnabled() && !javaBox3.isSelected()) {
            javaBox3.click();
        }
        Thread.sleep(3000);
        driver.quit();

    }
}
