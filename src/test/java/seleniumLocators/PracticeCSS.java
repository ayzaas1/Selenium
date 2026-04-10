package seleniumLocators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeCSS {
    public static void main(String[] args) throws InterruptedException {

        Faker faker = new Faker();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.cssSelector("input#userName"));
        fullName.sendKeys(faker.name().fullName());

        WebElement email = driver.findElement(By.cssSelector("input#userEmail"));
        email.sendKeys(faker.internet().emailAddress());


        WebElement currentAddress = driver.findElement(By.cssSelector("textarea#currentAddress"));
        currentAddress.sendKeys(faker.address().fullAddress());


        WebElement permanentAddress = driver.findElement(By.cssSelector("textarea#permanentAddress"));
        permanentAddress.sendKeys(faker.address().fullAddress());


        WebElement submit = driver.findElement(By.cssSelector("button#submit"));
        Thread.sleep(500);
        submit.click();

        WebElement result = driver.findElement(By.cssSelector("div[class='border col-md-12 col-sm-12']"));
        String resultDisplayed = result.isDisplayed() ? "Text is displayed" : "Text is NOT displayed";
        System.out.println(resultDisplayed);
    }
}
