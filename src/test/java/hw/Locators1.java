package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Locators1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com/");

        WebElement destinationOfTheWeek = driver.findElement(By.partialLinkText("destination of the week!"));
        destinationOfTheWeek.click();


        WebElement text = driver.findElement(By.xpath("//div[contains(text(),'Hawaii')]"));
        String fullText = text.getText();
        System.out.println("Full text: " + "\""+fullText+"\"");





        try {
            Assert.assertTrue(fullText.contains("Hawaii"));
            System.out.println("Assertion 1 passed!");
        } catch (AssertionError e) {
            System.out.println();
            System.out.println("Assertion 1 FAILED!");
        }

        String[] partText = fullText.split(" ");
        String destinationText = partText[4];

        try {
            Assert.assertEquals(destinationText, "Hawaii");
            System.out.println("Assertion 2 passed!");
        } catch (AssertionError e) {
            System.out.println();
            System.out.println("Assertion 2 FAILED!");
        }


        Thread.sleep(3000);
        driver.quit();

    }
}
