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

public class DragAndDropMethod {

    @Test
    public void practice() {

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
        WebElement orangeBox = driver.findElement(By.xpath("//div[@class='test2']"));

        //we need to validate the text first

        String actualText = orangeBox.getText();//before drag and drop
        String expectedText = "... Or here.";
        Assert.assertEquals(actualText, expectedText);


        //drag and drop (source and target)

        actions.dragAndDrop(blueCircle, orangeBox).perform();

        //reassign NOT to get the exception
        orangeBox = driver.findElement(By.xpath("//div[@class='test2']"));
        actualText = orangeBox.getText();
        expectedText = "You did great!";
        Assert.assertEquals(actualText, expectedText);


        String actualColor = orangeBox.getCssValue("background-color");
        String expectedColor = "rgba(238, 111, 11, 1)"; //rgb color add a and 1 in the end
        Assert.assertEquals(actualColor, expectedColor);


        //SHORTCUT: we just run it without rgba color, see it the console and then copy, but usually it is given in stories
    }


    @Test
    public void ValidateDragAndDropFunctionality() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/droppable");
        Actions actions = new Actions(driver);


        WebElement draggable = driver.findElement(By.cssSelector("#draggable"));
        WebElement droppable = driver.findElement(By.xpath("//div[@id='draggable']/following-sibling::div"));

        String actualText = droppable.getText();
        Assert.assertEquals(actualText, "Drop here");


        actions.dragAndDrop(draggable, droppable).perform();

        Thread.sleep(2000);


        actualText = droppable.getText();
        droppable = driver.findElement(By.xpath("//div[@id='draggable']/following-sibling::div"));
        Assert.assertEquals(actualText, "Dropped!");



        String actualColor = droppable.getCssValue("background-color");
        String expectedColor = "rgba(70, 130, 180, 1)";
        Assert.assertEquals(actualColor, expectedColor);

    }



}
