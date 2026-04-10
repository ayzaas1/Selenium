package seleniumLocators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
1. go to https://demoqa.com/automation-practice-form
2. fill out the form


REQUIREMENT: use xpath axes, logical operators
 */


public class XpathAxesPractice {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/automation-practice-form/");
        Thread.sleep(1000);
        Faker faker = new Faker();

        WebElement firstName = driver.findElement(By.xpath("//div[@id='userName-wrapper']/descendant::input[@placeholder='First Name']"));
        firstName.sendKeys(faker.name().firstName());


        WebElement lastName = driver.findElement(By.xpath("//div[@id='userName-wrapper']/descendant::input[@placeholder='Last Name']"));
        lastName.sendKeys(faker.name().lastName());

        WebElement email = driver.findElement(By.xpath("//div[@class='col-md-9 col-sm-12']/child::input[@id='userEmail']"));
        email.sendKeys(faker.internet().emailAddress());


        WebElement gender = driver.findElement(By.xpath("//input[@value='Male']/following-sibling::label"));
        if (gender.isDisplayed() && gender.isEnabled() && !gender.isSelected()) {
            gender.click();
        }


        WebElement phoneNumber = driver.findElement(By.xpath("//input[@type='text' and @id='userNumber']"));
        phoneNumber.sendKeys(faker.number().digits(10));

        WebElement dateOfBirth = driver.findElement(By.xpath("//div[@class='react-datepicker__input-container']/input[@id='dateOfBirthInput']"));
        dateOfBirth.click();
        Thread.sleep(2000);

        WebElement month = driver.findElement(By.xpath("//option[.='January']/following-sibling::option[.='April']"));
        month.click();
        WebElement year = driver.findElement(By.xpath("//option[.='1991']/following-sibling::option[.='1996']"));
        year.click();
        WebElement day = driver.findElement(By.xpath("//div[.='17' and @aria-label='Choose Wednesday, April 17th, 1996']/preceding-sibling::div[.='16']"));
        day.click();


        WebElement subject = driver.findElement(By.xpath("//input[@type='text' and @id='subjectsInput']"));
        subject.sendKeys("Maths");
        subject.sendKeys(Keys.ARROW_DOWN);
        subject.sendKeys(Keys.ENTER);

        Thread.sleep(2000);

        WebElement hobby = driver.findElement(By.xpath("//input[@id='hobbies-checkbox-1']/following-sibling::label"));
        Thread.sleep(1000);
        if (hobby.isDisplayed() && hobby.isEnabled() && !hobby.isSelected()) {
            hobby.click();
        }

        WebElement address = driver.findElement(By.xpath("//label[@id='currentAddress-label']/following::textarea"));
        address.sendKeys(faker.address().streetAddress());


        WebElement state = driver.findElement(By.xpath("//div[@id='stateCity-wrapper']/descendant::div[contains(text(), 'Select S')]"));
        state.click();
        WebElement stateOption = driver.findElement(By.xpath("//div[contains(@class,'css-1hwfws3')]/div[.='NCR']"));

        WebElement city = driver.findElement(By.xpath("//div[contains(@id, 'stateCity')]/descendant::div[.='Select City' and @class=' css-1wa3eu0-placeholder']"));
        city.click();

        WebElement cityOption = driver.findElement(By.xpath("//div[contains(@class, 'css-1hwfws3')]/div[.='Delhi']"));
        cityOption.click();
        Thread.sleep(2000);

        WebElement submitButton = driver.findElement(By.xpath(""));

        Thread.sleep(7000);

        submitButton.click();

        Thread.sleep(3000);

        driver.quit();

    }
}
