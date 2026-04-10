package selectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class SelectPractice2 {

    @Test
    public void validateOrderTravelTicket() throws InterruptedException {

                 /*
1-Navigate to the website (https://demo.guru99.com/test/newtours/reservation.php)
2-Select one way trip button
3-Choose 4 passangers
4-Validate the depart from is default "Acapulco"
5-Choose the depart from is Paris
6-Choose the date August 15th
7-Choose the arrive in is San Francisco
8-Choose the date December 15th
10-Click first class option.
11-Validate All the options from Airline
12-Choose the Unified option from airline list
13-Click Continue
14-Validate the message from header which should be "After flight finder - No Seats Available" (you can use font_size=4 for element location)

 NOTE:Your test should fail
 NOTE2:You can use any select method value,visibleText,index
 */


        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demo.guru99.com/test/newtours/reservation.php");


        WebElement passengers = driver.findElement(By.xpath("//select[@name='passCount']"));
        Select selectPassenger = new Select(passengers);
        selectPassenger.selectByValue("4");
        Thread.sleep(1000);

        WebElement departingFrom = driver.findElement(By.xpath("//select[@name='fromPort']"));
        Select selectdepartingFrom = new Select(departingFrom);
        selectdepartingFrom.selectByVisibleText("Acapulco");
        Thread.sleep(1000);

        WebElement fromMonth = driver.findElement(By.xpath("//select[@name='fromMonth']"));
        Select selectMonth = new Select(fromMonth);
        selectMonth.selectByValue("8");
        Thread.sleep(1000);

        WebElement fromDay = driver.findElement(By.xpath("//select[@name='fromDay']"));
        Select selectDate = new Select(fromDay);
        selectDate.selectByValue("15");
        Thread.sleep(1000);

        WebElement arrivingIn = driver.findElement(By.xpath("//select[@name='toPort']"));
        Select selectArrivingIn = new Select(arrivingIn);
        selectArrivingIn.selectByVisibleText("Paris");
        Thread.sleep(1000);

        WebElement toMonth = driver.findElement(By.xpath("//select[@name='toMonth']"));
        Select selectMonth2 = new Select(toMonth);
        selectMonth2.selectByValue("12");
        Thread.sleep(1000);

        WebElement toDay = driver.findElement(By.xpath("//select[@name='toDay']"));
        Select selectDate2 = new Select(toDay);
        selectDate2.selectByValue("15");
        Thread.sleep(1000);

        WebElement firstClass = driver.findElement(By.xpath("//input[@value='First']"));
        firstClass.click();

        WebElement airline = driver.findElement(By.xpath("//select[@name='airline']"));
        Select selectAirlines = new Select(airline);
        List<WebElement> allLines = selectAirlines.getOptions();
        List<String> expectedAirlines = Arrays.asList("No Preference", "Blue Skies Airlines", "Unified Airlines", "Pangea Airlines");

        for (int i = 0; i < allLines.size(); i++) {
            Assert.assertEquals(allLines.get(i).getText(), expectedAirlines.get(i));
        }

        WebElement unified = driver.findElement(By.xpath("//select[@name='airline']"));
        Select selectUnified = new Select(unified);
        selectUnified.selectByVisibleText("Unified Airlines");

        Thread.sleep(2000);

        WebElement continueButton = driver.findElement(By.xpath("//input[@type='image']"));
        continueButton.click();


        WebElement header = driver.findElement(By.xpath("//font[@size='4']"));
        String actualHeader = header.getText();
        String expectedHeader = "After flight finder - No Seats Available";
        Assert.assertEquals(actualHeader, expectedHeader);

    }


    @Test
    public void validateOrderTravelTicketWithUtils() throws InterruptedException {


        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demo.guru99.com/test/newtours/reservation.php");

        //1
        WebElement oneWayButton = driver.findElement(By.xpath("//input[@value='oneway']"));
        oneWayButton.click();


        //2
        WebElement passengerBox = driver.findElement(By.xpath("//select[@name='passCount']"));
        BrowserUtils.selectBy(passengerBox, "4", "value");

        //3
        WebElement departingFromBox = driver.findElement(By.xpath("//select[@name='fromPort']"));
        BrowserUtils.selectBy(departingFromBox, "Paris", "text");


        //4
        WebElement fromMonthBox = driver.findElement(By.xpath("//select[@name='fromMonth']"));
        BrowserUtils.selectBy(fromMonthBox, "7", "index");

        //5
        WebElement fromDayBox = driver.findElement(By.xpath("//select[@name='fromDay']"));
        BrowserUtils.selectBy(fromDayBox, "15", "value");


        //6
        WebElement toPortBox = driver.findElement(By.xpath("//select[@name='toPort']"));
        BrowserUtils.selectBy(toPortBox, "San Francisco", "value");


        //7
        WebElement toMonthBox = driver.findElement(By.xpath("//select[@name='toMonth']"));
        BrowserUtils.selectBy(toMonthBox, "December", "text");


        //8
        WebElement toDayBox = driver.findElement(By.xpath("//select[@name='toDay']"));
        BrowserUtils.selectBy(toDayBox, "15", "text");


        WebElement servicesClasses = driver.findElement(By.xpath("//input[@value='First']"));
        servicesClasses.click();

        WebElement airlinesBox = driver.findElement(By.xpath("//select[@name='airline']"));


        Select airlines = new Select(airlinesBox);

        List<WebElement> allAirlinesOptions = airlines.getOptions();
        List<String> expectedOptions = Arrays.asList("No Preference", "Blue Skies Airlines", "Unified Airlines",
                "Pangea Airlines");

        for (int i = 0; i < allAirlinesOptions.size(); i++) {
            Assert.assertEquals(allAirlinesOptions.get(i).getText(), expectedOptions.get(i));
        }

        airlines.selectByVisibleText("Unified Airlines");

        Thread.sleep(5000);
        WebElement continueButton = driver.findElement(By.xpath("//input[@name='findFlights']"));
        continueButton.click();

        WebElement header = driver.findElement(By.xpath("//font[@size='4']"));
        String actualHeader = header.getText();
        String expectedHeader = "After flight finder - No Seats Available";
        Assert.assertEquals(actualHeader, expectedHeader);
    }


}
