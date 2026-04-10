package seleniumLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LocatorsIntro2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("file:///C:/Users/ayzaa/Desktop/codeWiseWebsite.html");

        //LOCATOR BY TagName:

        WebElement javaVersion = driver.findElement(By.tagName("u"));
        System.out.println(javaVersion.getText());

        //TASK:Print out Header from jAva
        //Go back to mainPage
        //Click Selenium and print out Header selenium automate....
        //Go back to mainPage


        //LOCATOR LINKTEXT: iT MUST HAVE an <a tag with text
        
        WebElement javaHeader = driver.findElement(By.tagName("h1"));
        System.out.println(javaHeader.getText());//Print out Header from jAva
        driver.navigate().back();//Go back to mainPage
        WebElement seleniumLink = driver.findElement(By.linkText("Selenium"));
        seleniumLink.click();//Click Selenium
        WebElement seleniumHeader = driver.findElement(By.tagName("h1"));
        System.out.println(seleniumHeader.getText());// and print out Header selenium automate....
        driver.navigate().back();//Go back to mainPage


        //LOCATOR PARTIAL-LINKTEXT;

        WebElement restApiLink = driver.findElement(By.partialLinkText("Rest"));
        restApiLink.click();


    }
}
