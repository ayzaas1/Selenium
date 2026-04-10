package synchronization;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeWaits {
    public static void main(String[] args) throws InterruptedException {

        //Configure webBrowser adds
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--host-resolver-rules=MAP *.doubleclick.net 127.0.0.1, MAP *.googlesyndication.com 127.0.0.1");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demoqa.com/automation-practice-form");
        Faker faker = new Faker();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement name = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
        name.sendKeys(faker.name().firstName());


        WebElement lastName = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
        lastName.sendKeys(faker.name().lastName());


        WebElement email = driver.findElement(By.cssSelector("#userEmail"));
        email.sendKeys(faker.internet().emailAddress());

        WebElement gender = driver.findElement(By.cssSelector("label[for='gender-radio-2']"));
        gender.click();

        WebElement mobilePhone = driver.findElement(By.cssSelector("#userNumber"));
        mobilePhone.sendKeys(faker.number().digits(10));

        WebElement dateOfBirthInput = driver.findElement(By.cssSelector("#dateOfBirthInput"));
        dateOfBirthInput.click();


        WebElement birthMonth = driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
        Select selectMonth = new Select(birthMonth);
        selectMonth.selectByVisibleText("December");

        WebElement birthYear = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
        Select selectYear = new Select(birthYear);
        selectYear.selectByVisibleText("1920");

        WebElement birthDay = driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div/div[contains(text(),20)]"));
        birthDay.click();

        WebElement subjectsInput = driver.findElement(By.xpath("//input[@type='text' and @id='subjectsInput']"));
        subjectsInput.sendKeys("c");
        Thread.sleep(500);

        WebElement computerScience = driver.findElement(By.xpath("//div[.='Computer Science']"));
        computerScience.click();

        WebElement musicCheckBox = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-3']"));
        musicCheckBox.click();

        WebElement uploadFileButton = driver.findElement(By.cssSelector("#uploadPicture"));
        uploadFileButton.sendKeys("C:\\Users\\ayzaa\\Desktop\\a.jpg");

        Thread.sleep(2000);

        WebElement address = driver.findElement(By.cssSelector("#currentAddress"));
        address.sendKeys(faker.address().streetAddress());


        Thread.sleep(2000);

        WebElement selectState = driver.findElement(By.xpath("//div[@class=' css-1wa3eu0-placeholder' and .='Select State']"));
        selectState.click();
        Thread.sleep(500);
        WebElement NCRstate = driver.findElement(By.cssSelector("#react-select-3-option-3"));
        NCRstate.click();

        WebElement selectCity = driver.findElement(By.xpath("//div[@class=' css-1wa3eu0-placeholder' and .='Select City']"));
        selectCity.click();
        Thread.sleep(500);
        WebElement NoidaCity = driver.findElement(By.cssSelector("#react-select-4-option-1"));
        NoidaCity.click();
        

        WebElement submitButton = driver.findElement(By.cssSelector("#submit"));
        submitButton.click();

        Thread.sleep(5000);
        driver.quit();


    }
}
