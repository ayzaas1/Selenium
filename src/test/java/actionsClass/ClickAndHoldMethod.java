package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ClickAndHoldMethod {

    @Test
    public void practice() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demos.telerik.com/kendo-ui/dragdrop/area");
        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement cookies = driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
        wait.until(ExpectedConditions.visibilityOf(cookies));
        actions.click(cookies).perform();

        //Scrolls the element with pixel
        actions.scrollByAmount(300, 300).perform();


        WebElement blueCircle = driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement blueBox = driver.findElement(By.xpath("//div[@class='test1']"));


        String actualText = blueBox.getText();
        String expectedText = "Drag the small circle here ...";
        Assert.assertEquals(actualText, expectedText);

        //same as Drag and Drop, but in case drag and drop doesn't work
        actions.clickAndHold(blueCircle).moveToElement(blueBox).release().perform();


        //Reassigning blueBox bc of StaleElementException
        blueBox = driver.findElement(By.xpath("//div[@class='test1']"));
        actualText = blueBox.getText();
        expectedText = "You did great!";
        Assert.assertEquals(actualText, expectedText);

        Thread.sleep(7000);
        driver.quit();

    }


    @Test
    public void ValidateClickAndHoldFunctionality() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/droppable");
        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


                 /*
1-Navigate to the website
  -->Click Accept Button with actions.click(Accept).perform
2-Validate the text is Box text is "Drop here"
3-Click and Hold Not acceptable box and release into Box
4-Validate the box text is still "Drop here"
5-Click and Hold Acceptable box and release into Box
6-Validate box text is "Dropped!"

 */

        WebElement acceptButton = driver.findElement(By.cssSelector("#droppableExample-tab-accept"));
        actions.click(acceptButton).perform();
        Thread.sleep(1000);


        actions.scrollByAmount(300,300).perform();// чтобы не лагало!!

        WebElement acceptable = driver.findElement(By.cssSelector("#acceptable"));
        WebElement notAcceptable = driver.findElement(By.cssSelector("#notAcceptable"));
        WebElement dropHere = driver.findElement(By.xpath("//div[@id='acceptDropContainer']/div[@id='droppable']"));




        //1
        // wait.until(ExpectedConditions.textToBePresentInElement(dropHere,"Drop here"));
        String actualText = dropHere.getText();
        Assert.assertEquals(actualText, "Drop here");


        Thread.sleep(4000);

        //2
        //wait.until(ExpectedConditions.elementToBeClickable(notAcceptable));
        actions.clickAndHold(notAcceptable).moveToElement(dropHere).release().perform();
        dropHere = driver.findElement(By.xpath("//div[@id='acceptDropContainer']/div[@id='droppable']"));
        actualText = dropHere.getText();
        Assert.assertEquals(actualText, "Drop here");


        Thread.sleep(2000);

        //3
        actions.clickAndHold(acceptable).moveToElement(dropHere).release().perform();
        dropHere = driver.findElement(By.xpath("//div[@id='acceptDropContainer']/div[@id='droppable']"));
        actualText = dropHere.getText();
        Assert.assertEquals(actualText, "Dropped!");

    }
}
