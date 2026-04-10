package hw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.BrowserUtils;
import utils.Driver;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static utils.Driver.driver;

public class TestNG1 {

    @BeforeMethod
    public void setup() {
        Driver.getDriver("chrome");
        driver.get("https://www.blazedemo.com/");
    }

    @AfterMethod
    public void tear() {
        Driver.closeDriver();
    }


    @Test
    public void test1() {
        WebElement departure = driver.findElement(By.xpath("//select[@name='fromPort']"));
        Select toPortselect = new Select(departure);
        String departurefirstOption = toPortselect.getFirstSelectedOption().getText();
        Assert.assertEquals(departurefirstOption, "Paris");

        WebElement destination = driver.findElement(By.xpath("//select[@name='toPort']"));
        Select fromPortselect = new Select(destination);
        String destinationfirstOption = fromPortselect.getFirstSelectedOption().getText();
        Assert.assertEquals(destinationfirstOption, "Buenos Aires");

    }


    @Test
    public void test2() {

        WebElement departure = driver.findElement(By.xpath("//select[@name='fromPort']"));
        BrowserUtils.selectBy(departure, "Boston", "text");
        WebElement destination = driver.findElement(By.xpath("//select[@name='toPort']"));
        BrowserUtils.selectBy(destination, "London", "text");

        WebElement submitButton = driver.findElement(By.cssSelector("input[type=submit]"));
        submitButton.click();

        int allResultscounter = 0;
        int counterVirginAmerica = 0;
        List<WebElement> results = driver.findElements(By.xpath("//table//tr//td[3]"));
        for (WebElement result : results) {
            allResultscounter++;
            if (result.getText().contains("Virgin America")) {
                counterVirginAmerica++;
            }

        }
        Assert.assertEquals(allResultscounter, 5);
        Assert.assertEquals(counterVirginAmerica, 2);
    }


    @Test
    public void test3() {

        List<WebElement> headers = driver.findElements(By.xpath("//div[@class='navbar-inner']//a[@class='brand']"));
        Set<String> expectedHeaders = Set.of("Travel The World", "home");
        Set<String> actualheaders = new HashSet<>();

        for (WebElement header : headers) {
            String headerText = header.getText();

            for (String expectedHeader : expectedHeaders) {
                if (headerText.contains(expectedHeader)) {
                    actualheaders.add(expectedHeader);
                }
            }
            if (actualheaders.containsAll(expectedHeaders)) {
            }
        }


        System.out.print(actualheaders);
    }


}
