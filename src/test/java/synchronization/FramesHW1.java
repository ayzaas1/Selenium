package synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class FramesHW1 {


    /*
IFRAME PRACTICE HOMEWORK
1. go to https://www.way2automation.com/way2auto_jquery/frames-and-windows.php#load_box
2. retrieve and print "New Browser Tab" text
3. click on "Open Seprate New Window"
4. retrieve and print "Open New Seprate Window" text
5. click on "Open Frameset Window"
6. retrieve and print "Open Frameset Window" text
7. click on "Multiple Windows"
8. retrieve and print "Open Frameset Window" text
9. Open multiple pages
 */

    @Test
    public void iframeHomeWork() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://www.way2automation.com/way2auto_jquery/frames-and-windows.php#load_box");


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        //Frame-1:
        driver.switchTo().frame(0);
        WebElement text1 = driver.findElement(By.cssSelector(".farme_window"));
        System.out.println("Window 1: " + text1.getText());

        driver.switchTo().parentFrame();
        WebElement window2 = driver.findElement(By.xpath("//a[.='Open Seprate New Window']"));
        wait.until(ExpectedConditions.elementToBeClickable(window2));
        window2.click();

        //Frame-2:
        driver.switchTo().frame(1);
        WebElement text2 = driver.findElement(By.xpath("//a"));
        System.out.println("Window 2: " + text2.getText());


        driver.switchTo().parentFrame();
        WebElement window3 = driver.findElement(By.xpath("//a[.='Frameset']"));
        wait.until(ExpectedConditions.elementToBeClickable(window3));
        window3.click();

        //Frame-3:
        driver.switchTo().frame(2);
        WebElement text3 = driver.findElement(By.xpath("//a"));
        System.out.println("Window 3: " + text3.getText());


        driver.switchTo().parentFrame();
        WebElement window4 = driver.findElement(By.xpath("//a[.='Open Multiple Windows']"));
        wait.until(ExpectedConditions.elementToBeClickable(window4));
        window4.click();

        //Frame-4:
        driver.switchTo().frame(3);
        WebElement text4 = driver.findElement(By.xpath("//a"));
        System.out.println("Window 4: " + text4.getText());


        Thread.sleep(4000);
        driver.quit();
    }
}
