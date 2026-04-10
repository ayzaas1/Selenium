package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import javax.sound.midi.Soundbank;
import java.time.Duration;
import java.util.List;

public class SelectPractice1 {
    @Test
        /*
1-Validate the default value is "UNITED STATES"
2-Choose Your own country with "VisibleText" Method Thread.sleep to see how it is changing
3-Choose your favorite country with "value" method Thread.sleep
4-Choose the country you do not want to visit "index" Thread.sleep
5-Validate the number of countries is 264
6-Print out all the countries
7-driver.quit()
 */
    public void selectMethodspractice() throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("file:///C:/Users/ayzaa/Desktop/codeWiseWebsite.html");

        WebElement optionBox = driver.findElement(By.xpath("//select[@name='country']"));
        Select select = new Select(optionBox);


        String actualDefault = select.getFirstSelectedOption().getText();
        String expectedDefault = "UNITED STATES ";

        select.selectByVisibleText("KYRGYZSTAN ");
        Thread.sleep(2000);

        select.selectByValue("96");
        Thread.sleep(2000);


        select.selectByIndex(92);
        Thread.sleep(2000);

        List<WebElement> countries = select.getOptions();
        for (int i = 0; i < countries.size(); i++) {
            Assert.assertEquals(countries.size(), 264);
        }
        for (WebElement country : countries) {
            System.out.println(country.getText());

        }
        Thread.sleep(5000);
        driver.quit();
    }
}

