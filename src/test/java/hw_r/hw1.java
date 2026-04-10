package homeworks_2d_time;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class hw1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com/");


        WebElement destinationOfTheWeek = driver.findElement(By.partialLinkText("destination of the week"));
        destinationOfTheWeek.click();


        WebElement textOfThePicture = driver.findElement(By.xpath("//div[contains(text(),'Hawaii')]"));
        String fullText = "Full text: " + "\"" + textOfThePicture.getText().trim() + "\"";
        System.out.println(fullText);

        try{
            Assert.assertTrue(fullText.contains("Hawai"));
            System.out.println("");
        }catch (AssertionError e){
            System.out.println();
            System.out.println();
        }


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(textOfThePicture));
        driver.quit();

    }
}
