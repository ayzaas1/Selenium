package seleniumLocators;

//expect contains for verification

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.WatchEvent;
import java.time.Duration;

public class XPATHpractice {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://formy-project.herokuapp.com/form");
        Faker faker = new Faker();

        WebElement firstName = driver.findElement(By.xpath("//input [@id='first-name']"));
        firstName.sendKeys(faker.name().firstName());

        WebElement lastName = driver.findElement(By.xpath("//input [@id='last-name']"));
        lastName.sendKeys(faker.name().lastName());

        WebElement jobTitle = driver.findElement(By.xpath("//input [@id='job-title']"));
        jobTitle.sendKeys(faker.job().title());

        WebElement collegeButton = driver.findElement(By.xpath("//input[@id='radio-button-2']"));
        collegeButton.click();

        WebElement sex = driver.findElement(By.xpath("//input[@id='checkbox-3']"));
        if (sex.isDisplayed() && sex.isEnabled() && !sex.isSelected()) {
            sex.click();
        }


        WebElement years = driver.findElement(By.xpath("//select[@id='select-menu']"));
        years.sendKeys("5-9");

        WebElement date = driver.findElement(By.xpath("//input[@id='datepicker']"));
        date.sendKeys("4/14/2025");

        Thread.sleep(7000);

        WebElement submit = driver.findElement(By.xpath("//a[.='Submit']"));
        submit.click();



        WebElement header = driver.findElement(By.xpath("//h1[contains(text(),'Thanks for')]"));
        System.out.println(header.getText());

        WebElement paragraph = driver.findElement(By.xpath("//div[contains(text(),'submitted')]"));
        System.out.println(paragraph.getText());


        //Validation:

        String actualHeader = header.getText();
        String expectedHeader = "Thanks for submitting your form";
        System.out.println(expectedHeader.equals(actualHeader) ? "Header passed" : " Header failed");


        String actualPar = paragraph.getText();
        String expectedPar = "The form was successfully submitted!";
        System.out.println(expectedPar.equals(actualPar) ? "Paragraph passed" : " Paragraph failed");

        Thread.sleep(3000);

        driver.quit();
    }
}
