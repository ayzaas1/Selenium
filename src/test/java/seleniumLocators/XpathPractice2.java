package seleniumLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XpathPractice2 {
    public static void main(String[] args) throws InterruptedException {
        /*
//THESE PARTS SHOULD BE DONE BY XPATH:
1-Navigate to the https://katalon-demo-cura.herokuapp.com/
2-Click Make an Appointment
3-Login the username and password provided and Login successfully  username=John Doe, password=ThisIsNotAPassword
4-Choose the facility either HongKong or Seoul -->send keys
5-Click apply for hospital admission box if it is displayed and validate it is selected
6-Healthcare program 'Medicaid'
7-Visit date should be provided -->send keys
8-Put your comment for this box -->send keys
9-Book your appointment
THESE PARTS SHOULD BE DONE BY CONTAINS or .equals XPATH METHOD
10-Validate the header is "Appointment Confirmation" (if statement)
11-Print out the values(only values) on your console.
12)Click go to homepage and validate url
13)Driver.quit or close.
     */


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://katalon-demo-cura.herokuapp.com/");


        WebElement makeAppButton = driver.findElement(By.xpath("//a[.='Make Appointment']"));
        makeAppButton.click();

        WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
        userName.sendKeys("John Doe");

        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys("ThisIsNotAPassword");

        WebElement loginButton = driver.findElement(By.xpath("//button[@id='btn-login']"));
        loginButton.click();

        Thread.sleep(4000);

        WebElement facility = driver.findElement(By.xpath("//select[@id='combo_facility']"));
        facility.sendKeys("Hongkong CURA Healthcare Center");

        WebElement admission = driver.findElement(By.xpath("//input[@name='hospital_readmission']"));
        if (admission.isDisplayed() && admission.isEnabled() && !admission.isSelected()) {
            admission.click();
        }

        WebElement medicaidButton = driver.findElement(By.xpath("//input[@value='Medicaid']"));
        medicaidButton.click();

        WebElement date = driver.findElement(By.xpath("//input[@placeholder='dd/mm/yyyy']"));
        date.sendKeys("16/04/2025");

        WebElement comment = driver.findElement(By.xpath("//textarea[@id='txt_comment']"));
        comment.sendKeys("Here is my comment");

        Thread.sleep(1000);

        WebElement book = driver.findElement(By.xpath("//button[@id='btn-book-appointment']"));
        book.click();


        WebElement header = driver.findElement(By.xpath("//h2[.='Appointment Confirmation']"));
        String actualHeader = header.getText();
        String expectedHeader = "Appointment Confirmation";
        System.out.println(actualHeader.equals(expectedHeader) ? "Header passed" : "Header failed");


        WebElement check1 = driver.findElement(By.xpath("//p[contains(text(),'Healthcare Center')]"));
        System.out.println(check1.getText());

        WebElement check2 = driver.findElement(By.xpath("//p[contains(text(),'Yes')]"));
        System.out.println(check2.getText());

        WebElement check3 = driver.findElement(By.xpath("//p[contains(text(),'Medicaid')]"));
        System.out.println(check3.getText());

        WebElement check4 = driver.findElement(By.xpath("//p[contains(text(),'16/04/2025')]"));
        System.out.println(check4.getText());

        WebElement check5 = driver.findElement(By.xpath("//p[contains(text(),'Here is my comment')]"));
        System.out.println(check5.getText());


        WebElement homepage = driver.findElement(By.xpath("//a[.='Go to Homepage']"));
        homepage.click();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://katalon-demo-cura.herokuapp.com/";
        System.out.println(actualURL.equals(expectedURL) ? "Test passed" : "Test failed");

        Thread.sleep(3000);
        driver.quit();
    }


}
