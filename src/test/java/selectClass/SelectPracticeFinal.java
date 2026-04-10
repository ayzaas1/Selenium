package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import java.time.Duration;
import java.util.List;

import static utils.Driver.driver;

public class SelectPracticeFinal {

    /*
NOTE: Please use browser utils for the select classes if it is needed or getText.
1-Navigate to the website https://www.cars.com/shopping/
2-Choose the "New & certified" from the New/used option
3-Choose "Lexus" for Make part
4-Choose "RX 350"
5-Validate the Price is selected "No max price"-->getFirstSelectedOption -->regular select
6-Choose the distance 40 miles
7-Put your Zip code-->Before that Clear it.60056 element.clear()
8- zipCode.sendKeys(60018, Keys.ENTER);
9-Validate the header contains  "New and certified used Lexus RX 350 for sale"
11-Validate the all titles has Lexus RX 350

NOTE:If the cookies blocking you, please click Accept All Cookies button
NOTE:If there is an advertisement, just refresh the page with automation
*/


    WebDriver driver;

    @Test
    public void validateFilterSearchFunctionality() throws InterruptedException {
        driver = Driver.getDriver("chrome");
        driver.get("https://www.cars.com/shopping/");


        WebElement cookiesAcceptButton = driver.findElement(By.cssSelector("#onetrust-accept-btn-handler"));
        cookiesAcceptButton.click();

        WebElement newUsed = driver.findElement(By.cssSelector("#make-model-search-stocktype"));
        BrowserUtils.selectBy(newUsed, "New & certified", "text");

        Thread.sleep(1000);

        WebElement make = driver.findElement(By.cssSelector("#makes"));
        BrowserUtils.selectBy(make, "lexus", "value");

        Thread.sleep(1000);

        WebElement model = driver.findElement(By.cssSelector("#models"));
        BrowserUtils.selectBy(model, "lexus-rx_350", "value");

        Thread.sleep(1000);

        WebElement price = driver.findElement(By.cssSelector("#make-model-max-price"));
        Select select = new Select(price);
        select.getFirstSelectedOption();
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "No max price");

        Thread.sleep(1000);

        WebElement distance = driver.findElement(By.cssSelector("#make-model-maximum-distance"));
        BrowserUtils.selectBy(distance, "40", "value");

        Thread.sleep(1000);

        WebElement zipCode = driver.findElement(By.cssSelector("#make-model-zip"));
        zipCode.clear();
        zipCode.sendKeys("60018", Keys.ENTER);


        WebElement header = driver.findElement(By.xpath("//h1[@data-qa='page_h1']"));
        String actualHeader = header.getText();
        Assert.assertTrue(actualHeader.contains("New and certified used Lexus RX 350 for sale"));

        List<WebElement> titles = driver.findElements(By.xpath("//h2[@class='title']"));
        for (WebElement title : titles) {
            Assert.assertTrue(title.getText().contains("Lexus RX 350"));
        }


        Thread.sleep(3000);
        driver.quit();
    }


    public void otherMethod() {
        driver.manage();//here we reuse the driver above bc it is in utils and !null
    }
}


